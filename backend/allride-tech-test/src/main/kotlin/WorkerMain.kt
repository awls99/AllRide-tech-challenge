package com.allride.arthur

import com.allride.arthur.infrastructure.messaging.RabbitWorker

fun main() {
    val worker = RabbitWorker()
    worker.start()

    // keep JVM alive
    while (true) Thread.sleep(1000)
}
