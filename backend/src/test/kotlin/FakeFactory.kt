import com.rabbitmq.client.AMQP
import com.rabbitmq.client.BlockedCallback
import com.rabbitmq.client.BlockedListener
import com.rabbitmq.client.BuiltinExchangeType
import com.rabbitmq.client.CancelCallback
import com.rabbitmq.client.Channel
import com.rabbitmq.client.Command
import com.rabbitmq.client.ConfirmCallback
import com.rabbitmq.client.ConfirmListener
import com.rabbitmq.client.Connection
import com.rabbitmq.client.ConnectionFactory
import com.rabbitmq.client.Consumer
import com.rabbitmq.client.ConsumerShutdownSignalCallback
import com.rabbitmq.client.DeliverCallback
import com.rabbitmq.client.ExceptionHandler
import com.rabbitmq.client.GetResponse
import com.rabbitmq.client.Method
import com.rabbitmq.client.ReturnCallback
import com.rabbitmq.client.ReturnListener
import com.rabbitmq.client.ShutdownListener
import com.rabbitmq.client.ShutdownSignalException
import com.rabbitmq.client.UnblockedCallback
import java.net.InetAddress
import java.util.concurrent.CompletableFuture

class FakeConnectionFactory : ConnectionFactory() {

    val published = mutableListOf<Pair<String, ByteArray>>() // routingKey + body

    override fun newConnection(): Connection {
        return FakeConnection(published)
    }
}

class FakeConnection(private val published: MutableList<Pair<String, ByteArray>>) : Connection {
    override fun getAddress(): InetAddress? {
        TODO("Not yet implemented")
    }

    override fun getPort(): Int {
        TODO("Not yet implemented")
    }

    override fun getChannelMax(): Int {
        TODO("Not yet implemented")
    }

    override fun getFrameMax(): Int {
        TODO("Not yet implemented")
    }

    override fun getHeartbeat(): Int {
        TODO("Not yet implemented")
    }

    override fun getClientProperties(): Map<String?, Any?>? {
        TODO("Not yet implemented")
    }

    override fun getClientProvidedName(): String? {
        TODO("Not yet implemented")
    }

    override fun getServerProperties(): Map<String?, Any?>? {
        TODO("Not yet implemented")
    }

    override fun createChannel(): Channel {
        return FakeChannel(published)
    }

    override fun createChannel(channelNumber: Int): Channel? {
        TODO("Not yet implemented")
    }

    override fun close() {
        TODO("Not yet implemented")
    }

    override fun close(closeCode: Int, closeMessage: String?) {
        TODO("Not yet implemented")
    }

    override fun close(timeout: Int) {
        TODO("Not yet implemented")
    }

    override fun close(closeCode: Int, closeMessage: String?, timeout: Int) {
        TODO("Not yet implemented")
    }

    override fun abort() {
        TODO("Not yet implemented")
    }

    override fun abort(closeCode: Int, closeMessage: String?) {
        TODO("Not yet implemented")
    }

    override fun abort(timeout: Int) {
        TODO("Not yet implemented")
    }

    override fun abort(closeCode: Int, closeMessage: String?, timeout: Int) {
        TODO("Not yet implemented")
    }

    override fun addBlockedListener(listener: BlockedListener?) {
        TODO("Not yet implemented")
    }

    override fun addBlockedListener(
        blockedCallback: BlockedCallback?,
        unblockedCallback: UnblockedCallback?
    ): BlockedListener? {
        TODO("Not yet implemented")
    }

    override fun removeBlockedListener(listener: BlockedListener?): Boolean {
        TODO("Not yet implemented")
    }

    override fun clearBlockedListeners() {
        TODO("Not yet implemented")
    }

    override fun getExceptionHandler(): ExceptionHandler? {
        TODO("Not yet implemented")
    }

    override fun getId(): String? {
        TODO("Not yet implemented")
    }

    override fun setId(id: String?) {
        TODO("Not yet implemented")
    }

    override fun addShutdownListener(listener: ShutdownListener?) {
        TODO("Not yet implemented")
    }

    override fun removeShutdownListener(listener: ShutdownListener?) {
        TODO("Not yet implemented")
    }

    override fun getCloseReason(): ShutdownSignalException? {
        TODO("Not yet implemented")
    }

    override fun notifyListeners() {
        TODO("Not yet implemented")
    }

    override fun isOpen(): Boolean {
        TODO("Not yet implemented")
    }
}

class FakeChannel(
    private val published: MutableList<Pair<String, ByteArray>>
) : Channel {
    override fun basicPublish(exchange: String?, routingKey: String?, props: AMQP.BasicProperties?, body: ByteArray?) {
        published.add(routingKey!! to body!!)
    }

    override fun basicPublish(
        exchange: String?,
        routingKey: String?,
        mandatory: Boolean,
        props: AMQP.BasicProperties?,
        body: ByteArray?
    ) {
        published.add(routingKey!! to body!!)
    }

    override fun basicPublish(
        exchange: String?,
        routingKey: String?,
        mandatory: Boolean,
        immediate: Boolean,
        props: AMQP.BasicProperties?,
        body: ByteArray?
    ) {
        published.add(routingKey!! to body!!)
    }

    override fun exchangeDeclare(
        exchange: String?,
        type: String?
    ): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclare(
        exchange: String?,
        type: BuiltinExchangeType?
    ): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclare(
        exchange: String?,
        type: String?,
        durable: Boolean
    ): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclare(
        exchange: String?,
        type: BuiltinExchangeType?,
        durable: Boolean
    ): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclare(
        exchange: String?,
        type: String?,
        durable: Boolean,
        autoDelete: Boolean,
        arguments: Map<String?, Any?>?
    ): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclare(
        exchange: String?,
        type: BuiltinExchangeType?,
        durable: Boolean,
        autoDelete: Boolean,
        arguments: Map<String?, Any?>?
    ): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclare(
        exchange: String?,
        type: String?,
        durable: Boolean,
        autoDelete: Boolean,
        internal: Boolean,
        arguments: Map<String?, Any?>?
    ): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclare(
        exchange: String?,
        type: BuiltinExchangeType?,
        durable: Boolean,
        autoDelete: Boolean,
        internal: Boolean,
        arguments: Map<String?, Any?>?
    ): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclareNoWait(
        exchange: String?,
        type: String?,
        durable: Boolean,
        autoDelete: Boolean,
        internal: Boolean,
        arguments: Map<String?, Any?>?
    ) {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclareNoWait(
        exchange: String?,
        type: BuiltinExchangeType?,
        durable: Boolean,
        autoDelete: Boolean,
        internal: Boolean,
        arguments: Map<String?, Any?>?
    ) {
        TODO("Not yet implemented")
    }

    override fun exchangeDeclarePassive(name: String?): AMQP.Exchange.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDelete(
        exchange: String?,
        ifUnused: Boolean
    ): AMQP.Exchange.DeleteOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeDeleteNoWait(exchange: String?, ifUnused: Boolean) {
        TODO("Not yet implemented")
    }

    override fun exchangeDelete(exchange: String?): AMQP.Exchange.DeleteOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeBind(
        destination: String?,
        source: String?,
        routingKey: String?
    ): AMQP.Exchange.BindOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeBind(
        destination: String?,
        source: String?,
        routingKey: String?,
        arguments: Map<String?, Any?>?
    ): AMQP.Exchange.BindOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeBindNoWait(
        destination: String?,
        source: String?,
        routingKey: String?,
        arguments: Map<String?, Any?>?
    ) {
        TODO("Not yet implemented")
    }

    override fun exchangeUnbind(
        destination: String?,
        source: String?,
        routingKey: String?
    ): AMQP.Exchange.UnbindOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeUnbind(
        destination: String?,
        source: String?,
        routingKey: String?,
        arguments: Map<String?, Any?>?
    ): AMQP.Exchange.UnbindOk? {
        TODO("Not yet implemented")
    }

    override fun exchangeUnbindNoWait(
        destination: String?,
        source: String?,
        routingKey: String?,
        arguments: Map<String?, Any?>?
    ) {
        TODO("Not yet implemented")
    }

    override fun queueDeclare(): AMQP.Queue.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun queueDeclare(
        queue: String?,
        durable: Boolean,
        exclusive: Boolean,
        autoDelete: Boolean,
        arguments: Map<String?, Any?>?
    ): AMQP.Queue.DeclareOk? {
        return null
    }

    override fun queueDeclareNoWait(
        queue: String?,
        durable: Boolean,
        exclusive: Boolean,
        autoDelete: Boolean,
        arguments: Map<String?, Any?>?
    ) {
        TODO("Not yet implemented")
    }

    override fun queueDeclarePassive(queue: String?): AMQP.Queue.DeclareOk? {
        TODO("Not yet implemented")
    }

    override fun queueDelete(queue: String?): AMQP.Queue.DeleteOk? {
        TODO("Not yet implemented")
    }

    override fun queueDelete(
        queue: String?,
        ifUnused: Boolean,
        ifEmpty: Boolean
    ): AMQP.Queue.DeleteOk? {
        TODO("Not yet implemented")
    }

    override fun queueDeleteNoWait(queue: String?, ifUnused: Boolean, ifEmpty: Boolean) {
        TODO("Not yet implemented")
    }

    override fun queueBind(
        queue: String?,
        exchange: String?,
        routingKey: String?
    ): AMQP.Queue.BindOk? {
        TODO("Not yet implemented")
    }

    override fun queueBind(
        queue: String?,
        exchange: String?,
        routingKey: String?,
        arguments: Map<String?, Any?>?
    ): AMQP.Queue.BindOk? {
        TODO("Not yet implemented")
    }

    override fun queueBindNoWait(
        queue: String?,
        exchange: String?,
        routingKey: String?,
        arguments: Map<String?, Any?>?
    ) {
        TODO("Not yet implemented")
    }

    override fun queueUnbind(
        queue: String?,
        exchange: String?,
        routingKey: String?
    ): AMQP.Queue.UnbindOk? {
        TODO("Not yet implemented")
    }

    override fun queueUnbind(
        queue: String?,
        exchange: String?,
        routingKey: String?,
        arguments: Map<String?, Any?>?
    ): AMQP.Queue.UnbindOk? {
        TODO("Not yet implemented")
    }

    override fun queuePurge(queue: String?): AMQP.Queue.PurgeOk? {
        TODO("Not yet implemented")
    }

    override fun basicGet(queue: String?, autoAck: Boolean): GetResponse? {
        TODO("Not yet implemented")
    }

    override fun basicAck(deliveryTag: Long, multiple: Boolean) {
        TODO("Not yet implemented")
    }

    override fun basicNack(deliveryTag: Long, multiple: Boolean, requeue: Boolean) {
        TODO("Not yet implemented")
    }

    override fun basicReject(deliveryTag: Long, requeue: Boolean) {
        TODO("Not yet implemented")
    }

    override fun basicConsume(queue: String?, callback: Consumer?): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        deliverCallback: DeliverCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        callback: Consumer?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?
    ): String? {
        return """{"path": "file.csv"}"""
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        deliverCallback: DeliverCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        arguments: Map<String?, Any?>?,
        callback: Consumer?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        arguments: Map<String?, Any?>?,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        arguments: Map<String?, Any?>?,
        deliverCallback: DeliverCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        arguments: Map<String?, Any?>?,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        consumerTag: String?,
        callback: Consumer?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        consumerTag: String?,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        consumerTag: String?,
        deliverCallback: DeliverCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        consumerTag: String?,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        consumerTag: String?,
        noLocal: Boolean,
        exclusive: Boolean,
        arguments: Map<String?, Any?>?,
        callback: Consumer?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        consumerTag: String?,
        noLocal: Boolean,
        exclusive: Boolean,
        arguments: Map<String?, Any?>?,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        consumerTag: String?,
        noLocal: Boolean,
        exclusive: Boolean,
        arguments: Map<String?, Any?>?,
        deliverCallback: DeliverCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicConsume(
        queue: String?,
        autoAck: Boolean,
        consumerTag: String?,
        noLocal: Boolean,
        exclusive: Boolean,
        arguments: Map<String?, Any?>?,
        deliverCallback: DeliverCallback?,
        cancelCallback: CancelCallback?,
        shutdownSignalCallback: ConsumerShutdownSignalCallback?
    ): String? {
        TODO("Not yet implemented")
    }

    override fun basicCancel(consumerTag: String?) {
        TODO("Not yet implemented")
    }

    override fun basicRecover(): AMQP.Basic.RecoverOk? {
        TODO("Not yet implemented")
    }

    override fun basicRecover(requeue: Boolean): AMQP.Basic.RecoverOk? {
        TODO("Not yet implemented")
    }

    override fun txSelect(): AMQP.Tx.SelectOk? {
        TODO("Not yet implemented")
    }

    override fun txCommit(): AMQP.Tx.CommitOk? {
        TODO("Not yet implemented")
    }

    override fun txRollback(): AMQP.Tx.RollbackOk? {
        TODO("Not yet implemented")
    }

    override fun confirmSelect(): AMQP.Confirm.SelectOk? {
        TODO("Not yet implemented")
    }

    override fun getNextPublishSeqNo(): Long {
        TODO("Not yet implemented")
    }

    override fun waitForConfirms(): Boolean {
        TODO("Not yet implemented")
    }

    override fun waitForConfirms(timeout: Long): Boolean {
        TODO("Not yet implemented")
    }

    override fun waitForConfirmsOrDie() {
        TODO("Not yet implemented")
    }

    override fun waitForConfirmsOrDie(timeout: Long) {
        TODO("Not yet implemented")
    }

    override fun asyncRpc(method: Method?) {
        TODO("Not yet implemented")
    }

    override fun rpc(method: Method?): Command? {
        TODO("Not yet implemented")
    }

    override fun messageCount(queue: String?): Long {
        TODO("Not yet implemented")
    }

    override fun consumerCount(queue: String?): Long {
        TODO("Not yet implemented")
    }

    override fun asyncCompletableRpc(method: Method?): CompletableFuture<Command?>? {
        TODO("Not yet implemented")
    }

    override fun getChannelNumber(): Int {
        TODO("Not yet implemented")
    }

    override fun getConnection(): Connection? {
        TODO("Not yet implemented")
    }

    override fun close() {}
    override fun close(closeCode: Int, closeMessage: String?) {
        TODO("Not yet implemented")
    }

    override fun abort() {
        TODO("Not yet implemented")
    }

    override fun abort(closeCode: Int, closeMessage: String?) {
        TODO("Not yet implemented")
    }

    override fun addReturnListener(listener: ReturnListener?) {
        TODO("Not yet implemented")
    }

    override fun addReturnListener(returnCallback: ReturnCallback?): ReturnListener? {
        TODO("Not yet implemented")
    }

    override fun removeReturnListener(listener: ReturnListener?): Boolean {
        TODO("Not yet implemented")
    }

    override fun clearReturnListeners() {
        TODO("Not yet implemented")
    }

    override fun addConfirmListener(listener: ConfirmListener?) {
        TODO("Not yet implemented")
    }

    override fun addConfirmListener(
        ackCallback: ConfirmCallback?,
        nackCallback: ConfirmCallback?
    ): ConfirmListener? {
        TODO("Not yet implemented")
    }

    override fun removeConfirmListener(listener: ConfirmListener?): Boolean {
        TODO("Not yet implemented")
    }

    override fun clearConfirmListeners() {
        TODO("Not yet implemented")
    }

    override fun getDefaultConsumer(): Consumer? {
        TODO("Not yet implemented")
    }

    override fun setDefaultConsumer(consumer: Consumer?) {
        TODO("Not yet implemented")
    }

    override fun basicQos(prefetchSize: Int, prefetchCount: Int, global: Boolean) {
        TODO("Not yet implemented")
    }

    override fun basicQos(prefetchCount: Int, global: Boolean) {
        TODO("Not yet implemented")
    }

    override fun basicQos(prefetchCount: Int) {
        TODO("Not yet implemented")
    }

    override fun addShutdownListener(listener: ShutdownListener?) {
        TODO("Not yet implemented")
    }

    override fun removeShutdownListener(listener: ShutdownListener?) {
        TODO("Not yet implemented")
    }

    override fun getCloseReason(): ShutdownSignalException? {
        TODO("Not yet implemented")
    }

    override fun notifyListeners() {
        TODO("Not yet implemented")
    }

    override fun isOpen(): Boolean {
        TODO("Not yet implemented")
    }
}
