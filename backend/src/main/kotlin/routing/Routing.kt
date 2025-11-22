package com.allride.arthur.routing

import com.allride.arthur.routing.files.fileUploadRoutes
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        fileUploadRoutes()
    }
}
