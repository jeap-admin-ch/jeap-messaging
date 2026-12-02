package ch.admin.bit.jeap.messaging.kafka.metrics;

import ch.admin.bit.jeap.crypto.api.CryptoServiceProvider;
import ch.admin.bit.jeap.crypto.api.KeyId;
import ch.admin.bit.jeap.messaging.kafka.crypto.JeapKafkaAvroSerdeCryptoConfig;
import org.apache.avro.Schema;
import org.apache.avro.SchemaBuilder;
import org.apache.avro.generic.GenericContainer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.header.internals.RecordHeaders;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class MetricsInterceptorEncryptionTagTest {

    private static final String TOPIC = "topic";
    private static final String ENCRYPTED_TYPE = "EncryptedTestEvent";
    private static final String PLAIN_TYPE = "PlainTestEvent";

    private final KafkaMessagingMetrics metrics = mock(KafkaMessagingMetrics.class);
    private final JeapKafkaAvroSerdeCryptoConfig cryptoConfig = new JeapKafkaAvroSerdeCryptoConfig(
            mock(CryptoServiceProvider.class), Map.of(ENCRYPTED_TYPE, KeyId.of("testKey")));

    @Test
    void producer_typeWithEncryptionKey_countedAsEncrypted() {
        ProducerMetricsInterceptor interceptor = producerInterceptor(cryptoConfig);

        interceptor.onSend(new ProducerRecord<>(TOPIC, record(ENCRYPTED_TYPE)));

        verifySend(true);
    }

    @Test
    void producer_typeWithoutEncryptionKey_countedAsNotEncrypted() {
        ProducerMetricsInterceptor interceptor = producerInterceptor(cryptoConfig);

        interceptor.onSend(new ProducerRecord<>(TOPIC, record(PLAIN_TYPE)));

        verifySend(false);
    }

    @Test
    void producer_noCryptoConfig_countedAsNotEncrypted() {
        ProducerMetricsInterceptor interceptor = producerInterceptor(null);

        interceptor.onSend(new ProducerRecord<>(TOPIC, record(ENCRYPTED_TYPE)));

        verifySend(false);
    }

    @Test
    void producer_valueNotAnAvroRecord_countedAsNotEncrypted() {
        ProducerMetricsInterceptor interceptor = producerInterceptor(cryptoConfig);

        interceptor.onSend(new ProducerRecord<>(TOPIC, "not an avro record"));

        verifySend(false);
    }

    @Test
    void consumer_encryptionHeaderPresent_countedAsEncrypted() {
        RecordHeaders headers = new RecordHeaders();
        headers.add(JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_NAME, JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_TRUE);

        consumerInterceptor().onConsume(records(headers));

        verifyConsume(true);
    }

    @Test
    void consumer_encryptionHeaderAbsent_countedAsNotEncrypted() {
        consumerInterceptor().onConsume(records(new RecordHeaders()));

        verifyConsume(false);
    }

    private ProducerMetricsInterceptor producerInterceptor(JeapKafkaAvroSerdeCryptoConfig config) {
        Map<String, Object> configs = new HashMap<>();
        configs.put(ProducerMetricsInterceptor.METER_REGISTRY, metrics);
        configs.put(ProducerMetricsInterceptor.APPLICATION_NAME, "app");
        configs.put(ProducerMetricsInterceptor.SIGNATURE_ENABLED, false);
        if (config != null) {
            configs.put(ProducerMetricsInterceptor.CRYPTO_CONFIG, config);
        }
        ProducerMetricsInterceptor interceptor = new ProducerMetricsInterceptor();
        interceptor.configure(configs);
        return interceptor;
    }

    private ConsumerMetricsInterceptor consumerInterceptor() {
        ConsumerMetricsInterceptor interceptor = new ConsumerMetricsInterceptor();
        interceptor.configure(Map.of(
                ConsumerMetricsInterceptor.METER_REGISTRY, metrics,
                ConsumerMetricsInterceptor.APPLICATION_NAME, "app"));
        return interceptor;
    }

    private static ConsumerRecords<Object, Object> records(RecordHeaders headers) {
        ConsumerRecord<Object, Object> consumerRecord = new ConsumerRecord<>(TOPIC, 0, 0L, 0L, null, 0, 0,
                null, record(PLAIN_TYPE), headers, Optional.empty());
        return new ConsumerRecords<>(Map.of(new TopicPartition(TOPIC, 0), List.of(consumerRecord)), Map.of());
    }

    private static GenericContainer record(String schemaName) {
        Schema schema = SchemaBuilder.record(schemaName).fields().endRecord();
        return () -> schema;
    }

    private void verifySend(boolean encrypted) {
        verify(metrics).incrementSend(any(), eq("app"), eq(TOPIC), any(), any(), any(), eq(encrypted));
    }

    private void verifyConsume(boolean encrypted) {
        verify(metrics).incrementConsume(any(), eq("app"), eq(TOPIC), any(), any(), anyBoolean(), eq(encrypted));
    }
}
