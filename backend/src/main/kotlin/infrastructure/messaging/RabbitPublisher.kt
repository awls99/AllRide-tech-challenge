package com.allride.arthur.infrastructure.messaging

import com.rabbitmq.client.ConnectionFactory

class RabbitPublisher(
    private val host: String = "localhost",
    private val queueName: String = "file_uploaded"
) {
    private val factory = ConnectionFactory().apply {
        this.host = host
    }

    private val connection by lazy { factory.newConnection() }
    private val channel by lazy {
        connection.createChannel().apply {
            queueDeclare(queueName, false, false, false, null)
        }
    }

    fun publish(message: String) {
        channel.basicPublish("", queueName, null, message.toByteArray())
        println("Published message → $message")
    }
}
