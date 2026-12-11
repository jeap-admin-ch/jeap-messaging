# Encrypting messages

Since 4.9.0 jEAP Messaging can encrypt messages using the jEAP-Crypto library.
`jeap-messaging-infrastructure-kafka` automatically configures encryption in the Kafka
serializer/deserializer if a `KeyIdCryptoService` Spring bean is available — for example provided by
the `jeap-crypto-vault-starter` together with the `jeap-spring-boot-vault-starter`. The wrapping keys
declared in the jEAP Vault crypto configuration are then used to encrypt and decrypt messages.

jEAP Messaging is KMS-agnostic: anything jeap-crypto supports works.

## Declare the wrapping key

The wrapping keys are declared in the jEAP Vault crypto configuration under `jeap.crypto.vault`,
each under a key id (here `messagingKey`):

```yaml
jeap:
  crypto:
    vault:
      default-secret-engine-path: transit
      keys:
        messagingKey:
          key-name: messaging-key
```

## Encrypt a message type

To send a message type encrypted, reference the wrapping key by its key id in the **producer**
contract via the `encryptionKeyId` field on `@JeapMessageProducerContract`:

```java
@JeapMessageProducerContract(value = SomeEvent.TypeRef.class, encryptionKeyId = "messagingKey")
```

Only one message contract per event can exist per encryption key, so projects sometimes adjust
`topic`/`appName` per Maven profile.

## Disable encryption in tests

`jeap.messaging.kafka.messageTypeEncryptionDisabled=true` lets tests run without a jEAP-Crypto
instance. It is forbidden on the acceptance and production environments (see
[Configuration reference](configuration.md)).

```yaml
jeap:
  messaging:
    kafka:
      messageTypeEncryptionDisabled: true
```

## Encryption requires record headers

The value is encrypted by `serialize(topic, headers, record)` of the jEAP serializers. They sign the plain value,
encrypt it and mark the record with the `jeap_encrypted_value` header. Without headers the record cannot be marked,
so the AWS Glue serializer refuses to encrypt: calling `serialize(topic, record)` for a message type with an
`encryptionKeyId` fails with an `IllegalStateException`. The Confluent serializer does not encrypt on the variant without
headers and returns the value in plain text, so never use it for message types with an `encryptionKeyId`. Code that serializes messages itself, for example to
store them before sending, must use the variant with headers and keep the headers with the message.
The transactional outbox does this for encrypted message types.

## Check that messages are encrypted

Every message whose value was encrypted carries the Kafka record header `jeap_encrypted_value` (value `0x01`).
Messages without this header were sent in plaintext. Only message values are encrypted, never keys.

The `jeap_messaging_total` counter has an `encrypted` tag (`1` = encrypted, `0` = plaintext) next to `signed`:

- `type="producer"`: whether the published message will be encrypted, decided from the same producer contracts the
  serializer uses. With `messageTypeEncryptionDisabled=true` all messages count as `encrypted="0"`.
- `type="consumer"`: whether the received message carried the `jeap_encrypted_value` header. Messages decrypted
  with the legacy NiFi-compatible mechanism carry no such header and count as `encrypted="0"`.

To find message types that are published unencrypted:

```promql
sum by (application, message, topic) (increase(jeap_messaging_total{type="producer", encrypted="0"}[1d]))
```

## Related

- [jeap-messaging](../README.md)
- [Message contracts](message-contracts.md)
- [Signing messages](signing-messages.md)
- [Configuration reference](configuration.md)
