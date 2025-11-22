package com.allride.arthur.infrastructure.messaging

import com.allride.arthur.domain.events.FileEventPublisher
import com.rabbitmq.client.ConnectionFactory

open class RabbitPublisher(
    private val factory: ConnectionFactory,
    private val queueName: String = "file_uploaded"
) : FileEventPublisher {
    
    private val connection by lazy { factory.newConnection() }
    private val channel by lazy {
        connection.createChannel().apply {
            queueDeclare(queueName, false, false, false, null)
        }
    }

    override fun publish(message: String) {
        channel.basicPublish("", queueName, null, message.toByteArray())
        println("Published message → $message")
    }
}
