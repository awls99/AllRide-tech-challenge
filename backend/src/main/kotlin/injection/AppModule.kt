package com.allride.arthur.injection
import com.allride.arthur.domain.events.FileEventPublisher
import com.allride.arthur.infrastructure.messaging.RabbitPublisher
import com.allride.arthur.infrastructure.messaging.RabbitWorker
import org.koin.dsl.module

val appModule = module {

    single<FileEventPublisher> { RabbitPublisher() }

    single { RabbitWorker() }
}
