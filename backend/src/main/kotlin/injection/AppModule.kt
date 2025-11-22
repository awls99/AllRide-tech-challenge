package com.allride.arthur.injection
import com.allride.arthur.domain.events.FileEventPublisher
import com.allride.arthur.infrastructure.messaging.RabbitPublisher
import com.allride.arthur.infrastructure.messaging.RabbitWorker
import com.rabbitmq.client.ConnectionFactory
import org.koin.dsl.module

val appModule = module {

    single<ConnectionFactory> {
        ConnectionFactory().apply {
            host = "localhost"
        }
    }

    single<FileEventPublisher> {
        RabbitPublisher(get())
    }

    single<RabbitWorker> {
        RabbitWorker(get())
    }
}

