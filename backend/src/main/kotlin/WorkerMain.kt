package com.allride.arthur

import com.allride.arthur.infrastructure.messaging.RabbitWorker
import com.allride.arthur.injection.appModule
import org.koin.core.context.startKoin

fun main() {
    val koinApp = startKoin {
        printLogger()
        modules(appModule)
    }

    val koin = koinApp.koin

    val worker: RabbitWorker = koin.get()
    worker.start()

    // Keep JVM alive
    Thread.currentThread().join()
}
