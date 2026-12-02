package ch.admin.bit.jeap.messaging.kafka.metrics;

public interface KafkaMessagingMetrics {

    void incrementSend(String boostrapServers, String applicationName, String topic, String messageType, String messageTypeVersion, Boolean signatureEnabled, boolean encrypted);

    void incrementConsume(String boostrapServers, String applicationName, String topic, String messageType, String messageTypeVersion, boolean signed, boolean encrypted);
}
