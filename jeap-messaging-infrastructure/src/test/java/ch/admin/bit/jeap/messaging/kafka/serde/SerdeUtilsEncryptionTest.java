package ch.admin.bit.jeap.messaging.kafka.serde;

import ch.admin.bit.jeap.crypto.api.KeyId;
import ch.admin.bit.jeap.crypto.api.KeyIdCryptoService;
import ch.admin.bit.jeap.messaging.kafka.crypto.JeapKafkaAvroSerdeCryptoConfig;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericData;
import org.apache.kafka.common.header.internals.RecordHeaders;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class SerdeUtilsEncryptionTest {

    private static final KeyId KEY_ID = KeyId.of("test-key");
    private static final byte[] PAYLOAD = {1, 2, 3};
    private static final byte[] CIPHERTEXT = {9, 9, 9};

    private JeapKafkaAvroSerdeCryptoConfig cryptoConfig;
    private KeyIdCryptoService keyIdCryptoService;

    @BeforeEach
    void setUp() {
        cryptoConfig = mock(JeapKafkaAvroSerdeCryptoConfig.class);
        keyIdCryptoService = mock(KeyIdCryptoService.class);
        when(cryptoConfig.getKeyIdCryptoService(KEY_ID)).thenReturn(keyIdCryptoService);
        when(keyIdCryptoService.encrypt(PAYLOAD, KEY_ID)).thenReturn(CIPHERTEXT);
    }

    @Test
    void encryptValueEncryptsAndMarksTheRecordAsEncrypted() {
        var headers = new RecordHeaders();

        byte[] result = SerdeUtils.encryptValue(cryptoConfig, KEY_ID, headers, PAYLOAD);

        assertThat(result).isEqualTo(CIPHERTEXT);
        assertThat(headers.lastHeader(JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_NAME).value())
                .isEqualTo(JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_TRUE);
    }

    @Test
    void encryptValueWithoutHeadersFailsWithExplanationAndNeverReturnsAnUnmarkedCiphertext() {
        assertThatThrownBy(() -> SerdeUtils.encryptValue(cryptoConfig, KEY_ID, null, PAYLOAD))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("test-key")
                .hasMessageContaining("headers");
        verifyNoInteractions(keyIdCryptoService);
    }

    @Test
    void encryptPayloadIfRequiredWithoutHeadersFailsForEncryptedMessageTypes() {
        when(cryptoConfig.getKeyIdForMessageTypeName("EncryptedEvent")).thenReturn(Optional.of(KEY_ID));

        assertThatThrownBy(() -> SerdeUtils.encryptPayloadIfRequired(false, cryptoConfig, null, record("EncryptedEvent"), PAYLOAD))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void encryptPayloadIfRequiredWithoutHeadersReturnsThePayloadForPlainMessageTypesAndKeys() {
        when(cryptoConfig.getKeyIdForMessageTypeName("PlainEvent")).thenReturn(Optional.empty());

        assertThat(SerdeUtils.encryptPayloadIfRequired(false, cryptoConfig, null, record("PlainEvent"), PAYLOAD)).isEqualTo(PAYLOAD);
        assertThat(SerdeUtils.encryptPayloadIfRequired(true, cryptoConfig, null, record("EncryptedEvent"), PAYLOAD)).isEqualTo(PAYLOAD);
        assertThat(SerdeUtils.encryptPayloadIfRequired(false, null, null, record("EncryptedEvent"), PAYLOAD)).isEqualTo(PAYLOAD);
    }

    @Test
    void valueEncryptionRequiredIsDecidedByTheMessageTypeName() {
        when(cryptoConfig.getKeyIdForMessageTypeName("EncryptedEvent")).thenReturn(Optional.of(KEY_ID));
        when(cryptoConfig.getKeyIdForMessageTypeName("PlainEvent")).thenReturn(Optional.empty());

        assertThat(SerdeUtils.isValueEncryptionRequired(cryptoConfig, record("EncryptedEvent"))).isTrue();
        assertThat(SerdeUtils.isValueEncryptionRequired(cryptoConfig, record("PlainEvent"))).isFalse();
        assertThat(SerdeUtils.isValueEncryptionRequired(null, record("EncryptedEvent"))).isFalse();
        assertThat(SerdeUtils.isValueEncryptionRequired(cryptoConfig, "not a record")).isFalse();
    }

    private static GenericData.Record record(String schemaName) {
        return new GenericData.Record(Schema.createRecord(schemaName, null, "test", false, java.util.List.of()));
    }
}
