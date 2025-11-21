package com.allride.arthur.infrastructure.messaging

import com.rabbitmq.client.ConnectionFactory
import kotlinx.serialization.*
import kotlinx.serialization.json.*
import org.apache.commons.csv.CSVFormat
import java.io.File

@Serializable
data class FileUploadedEvent(val path: String)

class RabbitWorker(
    private val host: String = "localhost",
    private val queueName: String = "file_uploaded"
) {

    private val factory = ConnectionFactory().apply { this.host = host }

    fun start() {
        val connection = factory.newConnection()
        val channel = connection.createChannel()

        channel.queueDeclare(queueName, false, false, false, null)
        println("Worker listening to queue: $queueName")

        val deliverCallback = com.rabbitmq.client.DeliverCallback { _, delivery ->
            val messageBody = String(delivery.body)
            println("Received message: $messageBody")

            try {
                val event = Json.decodeFromString<FileUploadedEvent>(messageBody)
                processFile(event.path)
            } catch (e: Exception) {
                println("Failed to process message: ${e.message}")
            }
        }

        channel.basicConsume(queueName, true, deliverCallback) { _ ->
            println("Worker cancelled")
        }
    }

    private fun processFile(path: String) {
        println("Processing CSV at $path")

        val file = File(path)
        if (!file.exists()) {
            println("File not found: $path")
            return
        }

        val csvParser = CSVFormat.Builder.create()
            .setHeader().setSkipHeaderRecord(true)
            .build()
            .parse(file.bufferedReader())

        for (record in csvParser) {
            try {
                val user = mapOf(
                    "name" to record["name"],
                    "email" to record["email"],
                    "age" to record["age"]
                )
                println("Parsed user: $user")
            } catch (e: Exception) {
                println("Invalid CSV row: $record — ${e.message}")
            }
        }

        println("Finished processing file.")
    }
}
