package ch.admin.bit.jeap.kafka.serde.confluent;

import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

import java.time.Duration;

/**
 * A single {@link KafkaConsumer#poll(Duration)} with a short timeout can return no records although the
 * topic has some: a freshly started embedded broker may still be loading {@code __consumer_offsets}, and the
 * consumer then spends the whole timeout re-joining its group (NOT_COORDINATOR). Polling repeatedly until
 * records arrive makes the tests independent of how fast the broker becomes ready.
 */
final class KafkaTestPolling {

    private static final Duration TIMEOUT = Duration.ofSeconds(30);
    private static final Duration POLL_INTERVAL = Duration.ofMillis(500);

    private KafkaTestPolling() {
    }

    /**
     * Polls until at least one record is returned or the timeout has passed. Exceptions thrown by the
     * poll, e.g. a deserialization failure, are propagated to the caller.
     */
    static <K, V> ConsumerRecords<K, V> pollUntilRecords(KafkaConsumer<K, V> consumer) {
        long deadline = System.nanoTime() + TIMEOUT.toNanos();
        ConsumerRecords<K, V> records;
        do {
            records = consumer.poll(POLL_INTERVAL);
        } while (records.isEmpty() && System.nanoTime() < deadline);
        return records;
    }
}
