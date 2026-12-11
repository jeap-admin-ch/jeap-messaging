package ch.admin.bit.jeap.messaging.kafka.serde.glue;

import ch.admin.bit.jeap.crypto.api.CryptoServiceProvider;
import ch.admin.bit.jeap.crypto.api.KeyId;
import ch.admin.bit.jeap.crypto.api.KeyIdCryptoService;
import ch.admin.bit.jeap.messaging.avro.AvroMessage;
import ch.admin.bit.jeap.messaging.contract.v2.Contract;
import ch.admin.bit.jeap.messaging.kafka.contract.ContractsProvider;
import ch.admin.bit.jeap.messaging.kafka.crypto.JeapKafkaAvroSerdeCryptoConfig;
import org.apache.kafka.common.header.internals.RecordHeaders;
import org.apache.kafka.common.serialization.Serializer;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The AWS Glue serializer encrypts the values of message types with an encryption key id in the producer contract, but only if
 * it can mark the record as encrypted in a header.
 */
@TestPropertySource(properties = "jeap.messaging.kafka.message-type-encryption-disabled=false")
@Import(JeapGlueEncryptionIT.EncryptionConfig.class)
class JeapGlueEncryptionIT extends AbstractGlueSerdeTestBase {

    private static final byte[] CIPHERTEXT_PREFIX = {'E', 'N', 'C', ':'};

    @TestConfiguration
    static class EncryptionConfig {
        @Bean
        ContractsProvider contractsProvider() {
            return () -> List.of(Contract.builder().role("producer").messageTypeName("TestEvent").encryptionKeyId("test-key").build());
        }

        @Bean
        KeyIdCryptoService keyIdCryptoService() {
            return new PrefixKeyIdCryptoService();
        }

        @Bean
        CryptoServiceProvider cryptoServiceProvider(KeyIdCryptoService keyIdCryptoService) {
            return new CryptoServiceProvider(List.of(keyIdCryptoService));
        }
    }

    static class PrefixKeyIdCryptoService implements KeyIdCryptoService {
        @Override
        public byte[] encrypt(byte[] plaintext, KeyId keyId) {
            byte[] result = Arrays.copyOf(CIPHERTEXT_PREFIX, CIPHERTEXT_PREFIX.length + plaintext.length);
            System.arraycopy(plaintext, 0, result, CIPHERTEXT_PREFIX.length, plaintext.length);
            return result;
        }

        @Override
        public byte[] decrypt(byte[] ciphertext) {
            return Arrays.copyOfRange(ciphertext, CIPHERTEXT_PREFIX.length, ciphertext.length);
        }

        @Override
        public Set<KeyId> configuredKeyIds() {
            return Set.of(KeyId.of("test-key"));
        }

        @Override
        public boolean canDecrypt(byte[] ciphertext) {
            return ciphertext.length >= CIPHERTEXT_PREFIX.length &&
                   Arrays.equals(CIPHERTEXT_PREFIX, Arrays.copyOf(ciphertext, CIPHERTEXT_PREFIX.length));
        }
    }

    @Test
    void serializeWithHeadersEncryptsTheValueAndMarksTheRecord() {
        stubSchema();
        Serializer<Object> serializer = kafkaAvroSerdeProvider.getValueSerializer();
        var headers = new RecordHeaders();

        byte[] value = serializer.serialize("test-topic", headers, createTestEvent());

        assertThat(value).startsWith(CIPHERTEXT_PREFIX);
        assertThat(headers.headers(JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_NAME)).hasSize(1);
        assertThat(headers.lastHeader(JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_NAME).value())
                .isEqualTo(JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_TRUE);
    }

    @Test
    void serializeWithoutHeadersFailsWithAnExplanationInsteadOfAnNpeAndNeverReturnsAnUnmarkedValue() {
        stubSchema();
        Serializer<Object> serializer = kafkaAvroSerdeProvider.getValueSerializer();
        AvroMessage event = createTestEvent();

        assertThatThrownBy(() -> serializer.serialize("test-topic", event))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("test-key")
                .hasMessageContaining("headers");
    }

    private static void stubSchema() {
        UUID versionId = UUID.randomUUID();
        stubGetSchemaByDefinitionResponse(versionId, "test-topic-ch.admin.bit.jeap.messaging.test.glue.avro.TestEvent");
        stubGetSchemaVersionResponse(versionId, TEST_EVENT_AVRO_SCHEMA);
    }
}
