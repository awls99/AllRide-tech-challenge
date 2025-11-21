import com.allride.arthur.infrastructure.messaging.RabbitPublisher

class FakePublisher : RabbitPublisher() {
    val publishedMessages = mutableListOf<String>()

    override fun publish(message: String) {
        publishedMessages.add(message)
    }
}
