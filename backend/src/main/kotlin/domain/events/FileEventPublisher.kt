package com.allride.arthur.domain.events

interface FileEventPublisher {
    fun publish(message: String)
}