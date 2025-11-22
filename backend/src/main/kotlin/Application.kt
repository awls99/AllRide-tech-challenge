package com.allride.arthur

import com.allride.arthur.infrastructure.messaging.RabbitWorker
import com.allride.arthur.injection.configureDI
import com.allride.arthur.routing.configureRouting
import io.ktor.server.application.*
import org.koin.ktor.ext.get

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.main() {
    configureDI()
    module()
}

fun Application.module() {
    configureHTTP()
    configureRouting()
    get<RabbitWorker>().start()
}
