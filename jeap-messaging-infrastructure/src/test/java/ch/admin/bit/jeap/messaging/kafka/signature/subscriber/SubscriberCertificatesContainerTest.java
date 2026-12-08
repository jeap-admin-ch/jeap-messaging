package ch.admin.bit.jeap.messaging.kafka.signature.subscriber;

import ch.admin.bit.jeap.messaging.kafka.signature.SigningTestHelper;
import ch.admin.bit.jeap.messaging.kafka.signature.common.SignatureCertificate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class SubscriberCertificatesContainerTest {

    private static final String EXAMPLE_SERVICE = "jme-example-service";
    // got this from the certificate jme-example-service.crt
    private static final byte[] EXAMPLE_SERVICE_SERIAL_NUMBER = HexFormat.ofDelimiter(" ").parseHex("29 03 FA B4 46 47 D5 8C 49 C5 92 2A D6 75 41 2D 08 A2 D3 32");

    @Test
    void getCertificateWithSerialNumber() {
        CertificateServiceEntry certificateServiceEntry1 = new CertificateServiceEntry("jme-example-service", List.of("jme-example-service.crt", "intermediateCA.crt", "rootCA.crt"));
        CertificateServiceEntry certificateServiceEntry2 = new CertificateServiceEntry("jme-messaging-receiverpublisher-service",
                new CertificateChainEntry("chain1", List.of("jme-messaging-receiverpublisher-service.crt", "intermediateCA.crt", "rootCA.crt")),
                new CertificateChainEntry("chain2", List.of("jme-messaging-receiverpublisher-service2.crt", "intermediateCA.crt", "rootCA.crt"))
        );
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(certificateServiceEntry1, certificateServiceEntry2);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        String serialNumber1 = "29 03 FA B4 46 47 D5 8C 49 C5 92 2A D6 75 41 2D 08 A2 D3 32"; // got this from the certificate
        String serialNumber2 = "5C 7C F3 17 F5 E4 CF 00 12 08 50 B6 0A 94 C0 59 4D C9 64 E3"; // got this from the certificate
        String serialNumber3 = "1D 2C 98 E6 CA 78 5C C3 A3 92 2D E7 7F 98 9D 9D 4E A6 96 4D"; // got this from the certificate
        assertNotNull(subscriberCertificatesContainer.getCertificateWithSerialNumber(HexFormat.ofDelimiter(" ").parseHex(serialNumber1)));
        assertNotNull(subscriberCertificatesContainer.getCertificateWithSerialNumber(HexFormat.ofDelimiter(" ").parseHex(serialNumber2)));
        assertNotNull(subscriberCertificatesContainer.getCertificateWithSerialNumber(HexFormat.ofDelimiter(" ").parseHex(serialNumber3)));
        assertNull(subscriberCertificatesContainer.getCertificateWithSerialNumber(HexFormat.ofDelimiter(" ").parseHex("06 BB")));
    }

    @ParameterizedTest
    @MethodSource("chainOrders")
    void getCertificateWithSerialNumber_returnsLeafWithValidChain_whenAnyOrder(List<String> certificateChainFiles) {
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(EXAMPLE_SERVICE, certificateChainFiles);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        SignatureCertificateWithChainValidity result = subscriberCertificatesContainer.getCertificateWithSerialNumber(EXAMPLE_SERVICE_SERIAL_NUMBER);

        assertNotNull(result);
        assertTrue(result.isChainValid());
        assertArrayEquals(EXAMPLE_SERVICE_SERIAL_NUMBER, result.certificate().getSerialNumber());
        // The intermediate and the root certificate are no leaf certificates and not found by their serial number
        assertNull(subscriberCertificatesContainer.getCertificateWithSerialNumber(serialNumberOf("intermediateCA.crt")));
        assertNull(subscriberCertificatesContainer.getCertificateWithSerialNumber(serialNumberOf("rootCA.crt")));
    }

    static Stream<List<String>> chainOrders() {
        return Stream.of(
                List.of("jme-example-service.crt", "intermediateCA.crt", "rootCA.crt"),
                List.of("rootCA.crt", "intermediateCA.crt", "jme-example-service.crt"),
                List.of("intermediateCA.crt", "jme-example-service.crt", "rootCA.crt"),
                List.of("rootCA.crt", "jme-example-service.crt", "intermediateCA.crt"));
    }

    @Test
    void getCertificateWithSerialNumber_returnsLeafOfValidChain_whenEntryContainsSeveralCertificates() {
        // One entry holds the intermediate and the root certificate as a PEM bundle
        String bundle = readCertificate("intermediateCA.crt") + "\n" + readCertificate("rootCA.crt");
        SignatureSubscriberProperties signatureSubscriberProperties = prepareRawProperties(EXAMPLE_SERVICE,
                List.of(readCertificate("jme-example-service.crt"), bundle));
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(EXAMPLE_SERVICE));
        SignatureCertificateWithChainValidity result = subscriberCertificatesContainer.getCertificateWithSerialNumber(EXAMPLE_SERVICE_SERIAL_NUMBER);
        assertNotNull(result);
        assertTrue(result.isChainValid());
    }

    @Test
    void getCertificateWithSerialNumber_chainNotValid_whenBundleLacksRoot() {
        SignatureSubscriberProperties signatureSubscriberProperties = prepareRawProperties(EXAMPLE_SERVICE,
                List.of(readCertificate("jme-example-service.crt") + "\n" + readCertificate("intermediateCA.crt")));
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        SignatureCertificateWithChainValidity result = subscriberCertificatesContainer.getCertificateWithSerialNumber(EXAMPLE_SERVICE_SERIAL_NUMBER);
        assertNotNull(result);
        assertFalse(result.isChainValid());
    }

    @Test
    void certificateChainsValid_valid_whenRightOrderAndValid() {
        List<String> certificateChainFiles = List.of("jme-example-service.crt", "intermediateCA.crt", "rootCA.crt");
        final String serviceName = "jme-example-service";
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(serviceName, certificateChainFiles);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(serviceName));
    }

    @Test
    void certificateChainsValid_valid_whenRightOrderAndValidSeveralServices() {
        CertificateServiceEntry certificateServiceEntry1 = new CertificateServiceEntry("jme-example-service", List.of("jme-example-service.crt", "intermediateCA.crt", "rootCA.crt"));
        CertificateServiceEntry certificateServiceEntry2 = new CertificateServiceEntry("jme-messaging-receiverpublisher-service", List.of("jme-messaging-receiverpublisher-service.crt", "intermediateCA.crt", "rootCA.crt"));
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(certificateServiceEntry1, certificateServiceEntry2);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry1.serviceName()));
        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry2.serviceName()));
    }

    @Test
    void certificateChainsValid_valid_whenRightOrderAndValidSeveralChains() {
        CertificateServiceEntry certificateServiceEntry = new CertificateServiceEntry("jme-messaging-receiverpublisher-service",
                new CertificateChainEntry("chain1", List.of("jme-messaging-receiverpublisher-service.crt", "intermediateCA.crt", "rootCA.crt")),
                new CertificateChainEntry("chain2", List.of("jme-messaging-receiverpublisher-service2.crt", "intermediateCA.crt", "rootCA.crt"))
        );
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(certificateServiceEntry);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry.serviceName()));
    }


    @Test
    void certificateChainsValid_valid_whenAnyOrderAndValid() {
        List<String> certificateChainFiles = List.of("rootCA.crt", "intermediateCA.crt", "jme-example-service.crt");
        final String serviceName = "jme-example-service";
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(serviceName, certificateChainFiles);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(serviceName));
    }

    @Test
    void certificateChainsValid_valid_whenAnyOrderAndValidSeveralServices() {
        CertificateServiceEntry certificateServiceEntry1 = new CertificateServiceEntry("jme-example-service", List.of("jme-example-service.crt", "intermediateCA.crt", "rootCA.crt"));
        CertificateServiceEntry certificateServiceEntry2 = new CertificateServiceEntry("jme-messaging-receiverpublisher-service", List.of("rootCA.crt", "intermediateCA.crt", "jme-messaging-receiverpublisher-service.crt"));
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(certificateServiceEntry1, certificateServiceEntry2);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry1.serviceName()));
        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry2.serviceName()));
    }

    @Test
    void certificateChainsValid_valid_whenAnyOrderAndValidSeveralChains() {
        CertificateServiceEntry certificateServiceEntry = new CertificateServiceEntry("jme-messaging-receiverpublisher-service",
                new CertificateChainEntry("chain1", List.of("jme-messaging-receiverpublisher-service.crt", "intermediateCA.crt", "rootCA.crt")),
                new CertificateChainEntry("chain2", List.of("rootCA.crt", "intermediateCA.crt", "jme-messaging-receiverpublisher-service2.crt"))
        );
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(certificateServiceEntry);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry.serviceName()));
    }

    @Test
    void certificateChainsValid_notValid_whenNotFullChain() {
        List<String> certificateChainFiles = List.of("jme-example-service.crt", "intermediateCA.crt");
        final String serviceName = "jme-example-service";
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(serviceName, certificateChainFiles);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertFalse(subscriberCertificatesContainer.areCertificateChainsValid(serviceName));
    }

    @Test
    void certificateChainsValid_notValid_whenNotFullChainSeveralServices() {
        CertificateServiceEntry certificateServiceEntry1 = new CertificateServiceEntry("jme-example-service", List.of("jme-example-service.crt", "intermediateCA.crt", "rootCA.crt"));
        CertificateServiceEntry certificateServiceEntry2 = new CertificateServiceEntry("jme-messaging-receiverpublisher-service", List.of("jme-messaging-receiverpublisher-service.crt", "intermediateCA.crt"));
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(certificateServiceEntry1, certificateServiceEntry2);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertTrue(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry1.serviceName()));
        assertFalse(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry2.serviceName()));
    }

    @Test
    void certificateChainsValid_notValid_whenNotFullChainSeveralChains() {
        CertificateServiceEntry certificateServiceEntry = new CertificateServiceEntry("jme-messaging-receiverpublisher-service",
                new CertificateChainEntry("chain1", List.of("jme-messaging-receiverpublisher-service.crt", "intermediateCA.crt", "rootCA.crt")),
                new CertificateChainEntry("chain2", List.of("jme-messaging-receiverpublisher-service2.crt", "intermediateCA.crt"))
        );
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(certificateServiceEntry);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertFalse(subscriberCertificatesContainer.areCertificateChainsValid(certificateServiceEntry.serviceName()));
    }

    @Test
    void initWithEmptyProps() {
        SignatureSubscriberProperties signatureSubscriberProperties = new SignatureSubscriberProperties(false, null, null, null, null, false);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);

        assertDoesNotThrow(() -> subscriberCertificatesContainer.init());
    }

    @Test
    void certificateChainsValid_notValid_whenCertificateExpired() {
        List<String> certificateChainFiles = List.of("jme-test-expired-service.crt", "intermediateCA.crt", "rootCA.crt");
        final String serviceName = "jme-test-expired-service";
        SignatureSubscriberProperties signatureSubscriberProperties = prepareProperties(serviceName, certificateChainFiles);
        SubscriberCertificatesContainer subscriberCertificatesContainer = new SubscriberCertificatesContainer(signatureSubscriberProperties);
        subscriberCertificatesContainer.init();

        assertFalse(subscriberCertificatesContainer.areCertificateChainsValid(serviceName));
    }

    private static SignatureSubscriberProperties prepareProperties(String serviceName, List<String> certificateChainFiles) {
        return prepareProperties(new CertificateServiceEntry(serviceName, new CertificateChainEntry("chain", certificateChainFiles)));
    }

    /** The entries of the chain as configured, each of them the PEM content of one or several certificates. */
    private static SignatureSubscriberProperties prepareRawProperties(String serviceName, List<String> certificateChainEntries) {
        Map<String, Map<String, List<String>>> certificateChains = Map.of(serviceName, Map.of("chain", certificateChainEntries));
        return new SignatureSubscriberProperties(false, null, null, null, certificateChains, false);
    }

    private static String readCertificate(String certificateFile) {
        return new String(SigningTestHelper.readBytesFromFile("classpath:signing/unittest/" + certificateFile), StandardCharsets.UTF_8);
    }

    private static byte[] serialNumberOf(String certificateFile) {
        return SignatureCertificate.fromBytes(readCertificate(certificateFile).getBytes(StandardCharsets.UTF_8)).getSerialNumber();
    }

    private static SignatureSubscriberProperties prepareProperties(CertificateServiceEntry... certificateEntries) {
        Map<String, Map<String, List<String>>> certificateChains = new HashMap<>();
        for (CertificateServiceEntry certificateServiceEntry : certificateEntries) {
            Map<String, List<String>> certificateChainsByName = new HashMap<>();
            for (CertificateChainEntry certificateChainEntry : certificateServiceEntry.certificateChainEntries()) {
                List<String> certificateChainStrings = certificateChainEntry.certificateChainFiles().stream()
                        .map(certificateChainFile -> "classpath:signing/unittest/" + certificateChainFile)
                        .map(SigningTestHelper::readBytesFromFile)
                        .map(bytes -> new String(bytes, StandardCharsets.UTF_8))
                        .collect(Collectors.toList());
                certificateChainsByName.put(certificateChainEntry.chainName(), certificateChainStrings);
            }
            certificateChains.put(certificateServiceEntry.serviceName(), certificateChainsByName);

        }
        return new SignatureSubscriberProperties(false, null, null, null, certificateChains, false);
    }

    private record CertificateServiceEntry(String serviceName, CertificateChainEntry... certificateChainEntries) {
        public CertificateServiceEntry(String theServiceName, List<String> certificateChainFiles) {
            this(theServiceName, new CertificateChainEntry("chain", certificateChainFiles));
        }

    }

    private record CertificateChainEntry(String chainName, List<String> certificateChainFiles) {
    }
}
