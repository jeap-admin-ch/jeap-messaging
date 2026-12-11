package ch.admin.bit.jeap.messaging.kafka.serde;

import ch.admin.bit.jeap.crypto.api.KeyId;
import ch.admin.bit.jeap.messaging.kafka.crypto.JeapKafkaAvroSerdeCryptoConfig;
import ch.admin.bit.jeap.messaging.kafka.errorhandling.CreateSerializedMessageHolder;
import ch.admin.bit.jeap.messaging.kafka.properties.KafkaProperties;
import lombok.experimental.UtilityClass;
import org.apache.avro.generic.GenericContainer;
import org.apache.kafka.common.header.Headers;
import org.apache.kafka.common.serialization.Deserializer;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;

import java.util.Optional;
import java.util.function.Supplier;

@UtilityClass
public class SerdeUtils {

    public static Deserializer<Object> createKeyDeserializer(String clusterName,
                                                             Supplier<Deserializer<Object>> deserializerProvider,
                                                             KafkaProperties kafkaProperties,
                                                             KafkaAvroSerdeProperties serdeProperties) {
        if (kafkaProperties.isExposeMessageKeyToConsumer()) {
            Deserializer<Object> jeapDeserializer = deserializerProvider.get();
            jeapDeserializer.configure(serdeProperties.avroDeserializerProperties(clusterName), true);
            return SerdeUtils.deserializerWithErrorHandling(clusterName, jeapDeserializer, true, serdeProperties);
        } else {
            // Don't make message keys available to consumers by default in order to prevent misusing Avro keys as data containers
            return new EmptyKeyDeserializer();
        }
    }

    public static Deserializer<Object> deserializerWithErrorHandling(String clusterName,
                                                                     Deserializer<Object> deserializer, boolean isKey,
                                                                     KafkaAvroSerdeProperties serdeProperties) {
        ErrorHandlingDeserializer<Object> errorHandlingValueDeserializer =
                new ErrorHandlingDeserializer<>(deserializer);
        errorHandlingValueDeserializer.setFailedDeserializationFunction(new CreateSerializedMessageHolder());
        errorHandlingValueDeserializer.configure(serdeProperties.avroDeserializerProperties(clusterName), isKey);
        return errorHandlingValueDeserializer;
    }

    public static boolean isMessageEncryptedWithJeapCrypto(boolean isKey, Headers headers) {
        return !isKey &&
               headers != null &&
               headers.headers(JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_NAME).iterator().hasNext();
    }

    public static byte[] decryptIfEncrypted(boolean isKey, JeapKafkaAvroSerdeCryptoConfig cryptoConfig,
                                            String topic, byte[] originalBytes, Headers headers) {
        boolean messageEncryptedWithJeapCrypto = SerdeUtils.isMessageEncryptedWithJeapCrypto(isKey, headers);
        if (messageEncryptedWithJeapCrypto) {
            return decryptWithJeapCrypto(cryptoConfig, topic, originalBytes);
        } else {
            return originalBytes;
        }
    }

    public static byte[] decryptWithJeapCrypto(JeapKafkaAvroSerdeCryptoConfig cryptoConfig, String topic, byte[] originalBytes) {
        if (cryptoConfig != null) {
            return cryptoConfig.getKeyIdCryptoServiceForDecryption(originalBytes).decrypt(originalBytes);
        } else {
            throw new IllegalStateException("The headers of a message on topic '" + topic + "' indicate that the received " +
                                            " message is encrypted but no key id crypto service has been configured for decrypting the message.");
        }
    }

    public static byte[] encryptPayloadIfRequired(boolean isKey, JeapKafkaAvroSerdeCryptoConfig cryptoConfig,
                                                  Headers headers, Object record, byte[] payload) {
        if (!isKey && (cryptoConfig != null)) {
            String messageTypeName = requireMessageTypeName(record);
            Optional<KeyId> keyIdOptional = getValueEncryptionKeyId(cryptoConfig, messageTypeName);
            if (keyIdOptional.isPresent()) {
                return encryptValue(cryptoConfig, keyIdOptional.get(), headers, payload);
            }
        }

        return payload;
    }

    /**
     * The single place deciding whether a message value of the given type is encrypted. Both the serializers and the
     * producer metrics rely on it, so that the metrics report exactly what is encrypted.
     *
     * @param messageTypeName the Avro schema name of the message value
     * @return the id of the key to encrypt the value with, or empty if values of this type are sent unencrypted
     */
    public static Optional<KeyId> getValueEncryptionKeyId(JeapKafkaAvroSerdeCryptoConfig cryptoConfig, String messageTypeName) {
        if (cryptoConfig == null) {
            return Optional.empty();
        }
        return cryptoConfig.getKeyIdForMessageTypeName(messageTypeName);
    }

    /**
     * @return true if the given message value will be encrypted by the serializer
     */
    public static boolean isValueEncryptionRequired(JeapKafkaAvroSerdeCryptoConfig cryptoConfig, Object value) {
        return value instanceof GenericContainer gc &&
               getValueEncryptionKeyId(cryptoConfig, gc.getSchema().getName()).isPresent();
    }

    /**
     * Encrypts a serialized message value and marks the record as encrypted with a header.
     */
    public static byte[] encryptValue(JeapKafkaAvroSerdeCryptoConfig cryptoConfig, KeyId keyId, Headers headers, byte[] payload) {
        if (headers == null) {
            // The encryption marker is a record header. A value must never be encrypted without it, because consumers only decrypt marked records.
            throw new IllegalStateException("The value must be encrypted with key id '" + keyId.id() + "', but no record headers are available " +
                                            "to mark the record as encrypted. Serialize the value with headers: serialize(topic, headers, record).");
        }
        byte[] encryptedPayload = cryptoConfig.getKeyIdCryptoService(keyId).encrypt(payload, keyId);
        headers.add(
                JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_NAME,
                JeapKafkaAvroSerdeCryptoConfig.ENCRYPTED_VALUE_HEADER_TRUE);
        return encryptedPayload;
    }

    private static String requireMessageTypeName(Object record) {
        if (record instanceof GenericContainer gc) {
            return gc.getSchema().getName();
        }
        throw new IllegalStateException("The record object is not an instance of GenericContainer - unable to determine Avro schema name.");
    }
}
