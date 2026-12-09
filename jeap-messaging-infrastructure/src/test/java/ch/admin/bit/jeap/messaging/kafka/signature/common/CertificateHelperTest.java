package ch.admin.bit.jeap.messaging.kafka.signature.common;

import ch.admin.bit.jeap.messaging.kafka.signature.SigningTestHelper;
import ch.admin.bit.jeap.messaging.kafka.signature.exceptions.CertificateException;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.security.cert.CertPathValidatorException;
import java.security.cert.X509Certificate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CertificateHelperTest {

    @Test
    void getCommonName() {
        assertEquals("Test-CN", CertificateHelper.getCommonName("CN=Test-CN,OU=Test,O=Test,L=Test,ST=Test,C=CH"));
    }

    @Test
    void getCommonName_returnNull_whenNoCN() {
        assertNull(CertificateHelper.getCommonName("OU=Test,O=Test,L=Test,ST=Test,C=CH"));
    }

    @Test
    void getCommonName_fail_whenNotValid() {
        assertThrows(CertificateException.class, () -> CertificateHelper.getCommonName("Some dummy text"));
    }

    @Test
    void generateCertificate_fail_whenDummy() {
        assertThrows(CertificateException.class, () -> CertificateHelper.generateCertificate("Some dummy text".getBytes()));
    }

    @Test
    void generateCertificates_readsAllCertificatesOfBundle() {
        byte[] bundle = (pem("intermediateCA.crt") + "\n" + pem("rootCA.crt")).getBytes(StandardCharsets.UTF_8);

        List<X509Certificate> certificates = CertificateHelper.generateCertificates(bundle);

        assertEquals(List.of(cert("intermediateCA.crt"), cert("rootCA.crt")), certificates);
    }

    @Test
    void generateCertificates_fail_whenNoCertificate() {
        byte[] dummyText = "Some dummy text".getBytes();
        byte[] empty = new byte[0];

        assertThrows(CertificateException.class, () -> CertificateHelper.generateCertificates(dummyText));
        assertThrows(CertificateException.class, () -> CertificateHelper.generateCertificates(empty));
    }

    @Test
    void orderChain_leafFirstRootLast_whenAnyOrder() throws Exception {
        X509Certificate leaf = cert("jme-example-service.crt");
        X509Certificate intermediate = cert("intermediateCA.crt");
        X509Certificate root = cert("rootCA.crt");
        List<X509Certificate> expected = List.of(leaf, intermediate, root);

        assertEquals(expected, CertificateHelper.orderChain(List.of(leaf, intermediate, root)));
        assertEquals(expected, CertificateHelper.orderChain(List.of(root, intermediate, leaf)));
        // leaf in the middle
        assertEquals(expected, CertificateHelper.orderChain(List.of(intermediate, leaf, root)));
        assertEquals(expected, CertificateHelper.orderChain(List.of(root, leaf, intermediate)));
    }

    @Test
    void orderChain_singleSelfSignedCertificate() throws Exception {
        X509Certificate root = cert("rootCA.crt");

        assertEquals(List.of(root), CertificateHelper.orderChain(List.of(root)));
    }

    @Test
    void orderChain_fail_whenEmpty() {
        CertPathValidatorException exception = assertThrows(CertPathValidatorException.class, () -> CertificateHelper.orderChain(List.of()));
        assertTrue(exception.getMessage().contains("Empty"));
    }

    @Test
    void orderChain_fail_whenRootMissing() {
        List<X509Certificate> certificates = List.of(cert("jme-example-service.crt"), cert("intermediateCA.crt"));

        CertPathValidatorException exception = assertThrows(CertPathValidatorException.class, () -> CertificateHelper.orderChain(certificates));
        assertTrue(exception.getMessage().contains("not found in chain"));
    }

    @Test
    void orderChain_fail_whenForeignAdditionalCertificate() {
        // A second leaf issued by the same intermediate does not belong to the chain of the first one
        List<X509Certificate> certificates = List.of(cert("jme-example-service.crt"), cert("jme-messaging-receiverpublisher-service.crt"),
                cert("intermediateCA.crt"), cert("rootCA.crt"));

        CertPathValidatorException exception = assertThrows(CertPathValidatorException.class, () -> CertificateHelper.orderChain(certificates));
        assertTrue(exception.getMessage().contains("single chain"));
    }

    @Test
    void orderChain_fail_whenDuplicateCertificate() {
        X509Certificate leaf = cert("jme-example-service.crt");
        List<X509Certificate> certificates = List.of(leaf, cert("jme-example-service.crt"), cert("intermediateCA.crt"), cert("rootCA.crt"));

        assertThrows(CertPathValidatorException.class, () -> CertificateHelper.orderChain(certificates));
        // Also for the very same instance twice
        assertThrows(CertPathValidatorException.class, () -> CertificateHelper.orderChain(List.of(leaf, leaf, cert("intermediateCA.crt"), cert("rootCA.crt"))));
    }

    @Test
    void validateCertificateChain_fail_whenForeignAdditionalCertificate() {
        List<X509Certificate> certificates = List.of(cert("jme-example-service.crt"), cert("jme-messaging-receiverpublisher-service.crt"),
                cert("intermediateCA.crt"), cert("rootCA.crt"));

        assertThrows(CertificateException.class, () -> CertificateHelper.validateCertificateChain(certificates));
    }

    private static String pem(String certificateFile) {
        return new String(SigningTestHelper.readBytesFromFile("classpath:signing/unittest/" + certificateFile), StandardCharsets.UTF_8);
    }

    private static X509Certificate cert(String certificateFile) {
        return CertificateHelper.generateCertificate(pem(certificateFile).getBytes(StandardCharsets.UTF_8));
    }
}
