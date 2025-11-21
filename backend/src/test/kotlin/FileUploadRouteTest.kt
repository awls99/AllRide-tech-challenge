import com.allride.arthur.domain.events.FileEventPublisher
import com.allride.arthur.injection.appModule
import com.allride.arthur.module
import io.ktor.client.request.*
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.forms.formData
import io.ktor.http.*
import io.ktor.server.application.install
import io.ktor.server.testing.*
import org.koin.dsl.module
import org.koin.ktor.plugin.Koin
import org.koin.test.KoinTest
import kotlin.test.*

class FileUploadRouteTest : KoinTest {

    @Test
    fun `happy path upload triggers event publish`() = testApplication {

        val fakePublisher = FakePublisher()

        application {
            install(Koin) {
                modules(
                    appModule,

                    module {
                        single<FileEventPublisher>() { fakePublisher }
                    }
                )
            }

            module()
        }

        val csvContent = """
            name,email,age
            John Doe,john@example.com,42
        """.trimIndent()

        val response = client.post("/files/upload") {
            setBody(
                MultiPartFormDataContent(
                    formData {
                        append(
                            key = "file",
                            value = csvContent,
                            headers = Headers.build {
                                append(HttpHeaders.ContentType, "text/csv")
                                append(
                                    HttpHeaders.ContentDisposition,
                                    "filename=\"users.csv\""
                                )
                            }
                        )
                    }
                )
            )
        }

        assertEquals(HttpStatusCode.Accepted, response.status)
        assertEquals(1, fakePublisher.publishedMessages.size)

        val message = fakePublisher.publishedMessages.first()
        assertTrue(message.contains("path"))
        assertTrue(message.contains("users.csv"))
    }

    @Test
    fun `No file is sent, no event is published`() = testApplication {

        val fakePublisher = FakePublisher()

        application {
            install(Koin) {
                modules(
                    appModule,

                    module {
                        single<FileEventPublisher>() { fakePublisher }
                    }
                )
            }

            module()
        }


        val response = client.post("/files/upload") {
            setBody(
                MultiPartFormDataContent(
                    formData {
                        append(
                            key = "file",
                            value = "",
                            headers = Headers.build {
                                append(HttpHeaders.ContentType, "text/csv")
                                append(
                                    HttpHeaders.ContentDisposition,
                                    ""
                                )
                            }
                        )
                    }
                )
            )
        }

        assertEquals(HttpStatusCode.BadRequest, response.status)
        assertEquals(0, fakePublisher.publishedMessages.size)
    }
}
