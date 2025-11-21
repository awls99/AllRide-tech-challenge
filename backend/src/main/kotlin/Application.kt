package com.allride.arthur

import com.allride.arthur.infrastructure.messaging.RabbitWorker
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureHTTP()
    configureRouting()
    val worker = RabbitWorker()
    worker.start()
}
