package com.allride.arthur.routing.files

import com.allride.arthur.domain.events.FileEventPublisher
import io.ktor.http.HttpStatusCode
import io.ktor.server.routing.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.http.content.*
import io.ktor.utils.io.jvm.javaio.copyTo
import org.koin.ktor.ext.inject
import java.io.File

fun Route.fileUploadRoutes() {

    val publisher by inject<FileEventPublisher>()

    post("/files/upload") {
        val multipart = call.receiveMultipart()
        var savedFilePath: String? = null

        multipart.forEachPart { part ->
            when (part) {
                is PartData.FileItem -> {
                    val originalFilename = part.originalFileName ?: "uploaded.csv"
                    val targetFile = File("/tmp/$originalFilename")
                    part.provider().copyTo(out=targetFile.outputStream())
                    savedFilePath = targetFile.absolutePath
                }
                else -> Unit
            }
            part.dispose()
        }

        if (savedFilePath == null) {
            call.respondText("No file uploaded", status = HttpStatusCode.BadRequest)
        } else {
            publisher.publish("""{"path": "$savedFilePath"}""")
            call.respond(HttpStatusCode.Accepted)
        }
    }
}