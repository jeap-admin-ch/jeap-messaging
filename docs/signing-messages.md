# Signing messages

Since 8.21.0 jEAP Messaging can sign messages on send and verify signatures on receive, so that
consumers can establish which service actually published a message.

For the steps to turn this on — getting a key/certificate, configuring publisher and subscriber, and
rolling it out without breaking existing consumers — see
[Enabling message signing](how-tos/enable-message-signing.md).

## Flow

```mermaid
sequenceDiagram
    participant Secrets as Platform secrets
    participant Pub as Publisher
    participant Topic as Kafka topic
    participant Sub as Subscriber
    participant Certs as Cert config provider

    Note over Pub: at startup
    Secrets->>Pub: private key + certificate
    Note over Sub: at startup
    Certs->>Sub: trusted certificate chains

    Pub->>Pub: sign value (and key)
    Pub->>Pub: declared publisher == certificate? (fail fast)
    Pub->>Topic: record + headers<br/>jeap-sign, jeap-sign-key, jeap-cert (serial no.)
    Topic->>Sub: record + signature headers
    Sub->>Sub: find certificate by serial number
    Sub->>Sub: verify signature(s)
    Sub->>Sub: declared publisher == certificate publisher?
```

At startup the library loads the private key and certificate from the platform's secrets management.

On send it signs the value (and the key, if present) and ensures the publisher declared in the
message exactly matches the publisher in the certificate (fail fast). The signature(s) and a
reference to the certificate (its serial number) travel as Kafka record headers: `jeap-sign`,
`jeap-sign-key` and `jeap-cert`.

On receive the library loads the required certificates from the platform config provider, verifies
the signature, determines the effective publisher from the certificate, and verifies that the
declared publisher matches the certificate.

## Publisher configuration

Properties under `jeap.messaging.authentication.publisher.`:

| Name                    | Mandatory                                  | Default | Description                                             |
|-------------------------|--------------------------------------------|---------|---------------------------------------------------------|
| `signature-key`         | Required if `signature-certificate` is set | —       | The private key PEM                                     |
| `signature-certificate` | Required if `signature-key` is set         | —       | The service certificate PEM; contains the serial number |

## Subscriber configuration

Properties under `jeap.messaging.authentication.subscriber.`:

| Name                                    | Mandatory | Default | Description                                                                                                                                                                     |
|-----------------------------------------|-----------|---------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `require-signature`                     | No        | `false` | Strict mode: every message except whitelisted ones must be signed and have its signature verified. When `false`, the signature is **not** cryptographically verified even if the `jeap-sign`/`jeap-sign-key`/`jeap-cert` headers are present — only their consistent presence/absence is checked |
| `accept-unsigned-messagetype-whitelist` | No        | —       | List of message types allowed without a signature                                                                                                                               |
| `allowed-publishers`                    | No        | —       | Map of message type to list of services allowed to publish it                                                                                                                   |
| `certificate-chains`                    | No        | —       | Map of service to a map of chain name to certificate chain (leaf, optional intermediates and root, in any order) used to verify signatures; the chain name is arbitrary and lets a service have more than one chain active at once, e.g. during certificate rotation |
| `privileged-producer-common-names`      | No        | —       | List of producer-certificate CNs whose signature is verified but NOT matched against the message's declared publisher (for mirroring migrations, e.g. OnPrem to AWS MSK)        |
| `allow-non-jeap-messages`               | No        | `false` | If `true`, non-jEAP messages are allowed and bypass signature checking                                                                                                          |

## Metrics

| Metric                                                | Type    | Description                                             |
|-------------------------------------------------------|---------|---------------------------------------------------------|
| `jeap_messaging_signature_certificate_days_remaining` | Gauge   | Days the publisher certificate is still valid           |
| `jeap_messaging_signature_required_state`             | Gauge   | `1` if the subscriber set `require-signature`, else `0` |
| `jeap_messaging_signature_validation_outcome`         | Counter | Status `OK`/`NOK`, per app and message type             |

In addition, `jeap_messaging_total` gained a `signed` (`0`/`1`) dimension. Its `encrypted` dimension is described
in [Encrypting messages](encrypting-messages.md#check-that-messages-are-encrypted).

## Rotating the publisher certificate

Rotate the publisher certificate in this order: first add the new certificate chain to the subscribers, then switch
the publisher to the new key and certificate, and remove the old chain from the subscribers last. Subscribers must
keep the old chain for as long as a message signed with the old certificate can still be received. Do this
before the old certificate expires, because a subscriber rejects a message if the certificate that signed it has
expired at the time of reception. The steps are described in
[Enabling message signing](how-tos/enable-message-signing.md).

Publishers that store messages before they send them have to take the time a message can wait into account. The
[transactional outbox](https://github.com/jeap-admin-ch/jeap-messaging-outbox) signs messages of encrypted message
types when they are put into the outbox, and messages of all other types when they are sent. Keep the old chain
on the subscribers at least as long as the outbox can hold on to a message (backlog, resend, retention of unsent messages).

## Failure cases

| Case                                               | Consequence                                                          |
|----------------------------------------------------|----------------------------------------------------------------------|
| Publisher private key and certificate do not match | Service cannot start                                                 |
| Strict mode, unsigned, not whitelisted             | Message not consumed, sent to the Error Handling Service (permanent) |
| Signed but matching certificate not configured     | Sent to EHS (temporary, fixable via config)                          |
| Signed but certificate expired                     | Sent to EHS (permanent)                                              |
| Signed but certificate chain invalid               | Sent to EHS (temporary)                                              |
| Certificate CN does not match the sender service   | Sent to EHS (permanent)                                              |
| Signature invalid                                  | Sent to EHS (permanent)                                              |

## Related

- [jeap-messaging](../README.md)
- [Enabling message signing](how-tos/enable-message-signing.md)
- [Error handling](error-handling.md)
- [Configuration reference](configuration.md)
- [Consuming messages](consuming-messages.md)
