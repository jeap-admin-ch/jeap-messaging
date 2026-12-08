package ch.admin.bit.jeap.messaging.kafka.signature.common;

import ch.admin.bit.jeap.messaging.kafka.signature.exceptions.CertificateException;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import javax.naming.InvalidNameException;
import javax.naming.ldap.LdapName;
import javax.naming.ldap.Rdn;
import java.io.ByteArrayInputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.*;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Set;

@Slf4j
@UtilityClass
public class CertificateHelper {

    private static final String CERTIFICATE_FACTORY_INSTANCE_NAME = "X.509";
    private static final String CERT_PATH_VALIDATOR_ALGORITHM = "PKIX";
    private static final String COMMON_NAME = "CN";

    public static String getCommonName(String distinguishedName) {
        try {
            LdapName ldapName = new LdapName(distinguishedName);
            for (Rdn rdn : ldapName.getRdns()) {
                if (rdn.getType().equalsIgnoreCase(COMMON_NAME)) {
                    return (String) rdn.getValue();
                }
            }
            return null;
        } catch (InvalidNameException e) {
            log.error("Could not parse CN from distinguishedName", e);
            throw CertificateException.parsingCertificateFailed(e);
        }
    }

    public static String serialNumberHexString(byte[] serialNumber){
        return HexFormat.ofDelimiter(" ").formatHex(serialNumber);
    }

    static X509Certificate generateCertificate(byte[] certificateBytes) {
        try {
            CertificateFactory certificateFactory = getCertificateFactory();
            return (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(certificateBytes));
        } catch (java.security.cert.CertificateException exception) {
            throw CertificateException.creatingCertificateFailed(exception);
        }
    }

    /**
     * Reads all certificates of the given bytes, e.g. a PEM bundle with several certificates.
     *
     * @throws CertificateException if the bytes cannot be parsed or contain no certificate
     */
    static List<X509Certificate> generateCertificates(byte[] certificateBytes) {
        try {
            List<X509Certificate> certificates = getCertificateFactory()
                    .generateCertificates(new ByteArrayInputStream(certificateBytes)).stream()
                    .map(X509Certificate.class::cast)
                    .toList();
            if (certificates.isEmpty()) {
                throw CertificateException.creatingCertificateFailed(new java.security.cert.CertificateException("No certificate found"));
            }
            return certificates;
        } catch (java.security.cert.CertificateException exception) {
            throw CertificateException.creatingCertificateFailed(exception);
        }
    }

    /**
     * Validates the certificate chain. The certificates may be given in any order, the chain is ordered by
     * following the issuer/subject relationships (leaf first, root last).
     *
     * @param certificates the certificates of the chain, including the (self-signed) root
     */
    public static void validateCertificateChain(List<X509Certificate> certificates) {
        try {
            List<X509Certificate> ordered = orderChain(certificates);
            CertPathValidator validator = CertPathValidator.getInstance(CERT_PATH_VALIDATOR_ALGORITHM);
            CertificateFactory certFactory = getCertificateFactory();

            // Build CertPath (Certificate chain)
            CertPath certPath = certFactory.generateCertPath(ordered);

            // Create Trust Anchor (Root CA) - last certificate of the ordered chain is the root
            TrustAnchor trustAnchor = new TrustAnchor(ordered.getLast(), null);
            PKIXParameters params = new PKIXParameters(Set.of(trustAnchor));

            params.setRevocationEnabled(false); // Set to true if using a CRL or OCSP
            validator.validate(certPath, params);
        } catch (NoSuchAlgorithmException | java.security.cert.CertificateException |
                 InvalidAlgorithmParameterException | CertPathValidatorException exception) {
            throw CertificateException.validatingCertificateChainFailed(exception);
        }
    }

    /**
     * Orders the certificates of a chain independent of their input order: leaf first, root last.
     *
     * @throws CertPathValidatorException if the certificates do not form a single linear chain
     */
    public static List<X509Certificate> orderChain(List<X509Certificate> certificates) throws CertPathValidatorException {
        if (certificates.isEmpty()) {
            throw new CertPathValidatorException("Empty certificate chain");
        }
        // The leaf is the only certificate that did not issue another certificate of the chain
        List<X509Certificate> leafs = certificates.stream()
                .filter(candidate -> certificates.stream()
                        .noneMatch(other -> other != candidate && !isSelfIssued(other) && other.getIssuerX500Principal().equals(candidate.getSubjectX500Principal())))
                .toList();
        if (leafs.size() != 1) {
            throw new CertPathValidatorException("Certificates do not form a single chain, found " + leafs.size() + " leaf candidates");
        }
        List<X509Certificate> ordered = new ArrayList<>();
        X509Certificate current = leafs.getFirst();
        ordered.add(current);
        while (!isSelfIssued(current)) {
            X509Certificate child = current;
            X509Certificate issuer = certificates.stream()
                    .filter(c -> !ordered.contains(c) && c.getSubjectX500Principal().equals(child.getIssuerX500Principal()))
                    .findFirst()
                    .orElseThrow(() -> new CertPathValidatorException("Issuer of certificate " + child.getSubjectX500Principal() + " not found in chain"));
            ordered.add(issuer);
            current = issuer;
        }
        if (ordered.size() != certificates.size()) {
            throw new CertPathValidatorException("Certificate chain contains certificates that are not part of the chain");
        }
        return ordered;
    }

    private static boolean isSelfIssued(X509Certificate certificate) {
        return certificate.getSubjectX500Principal().equals(certificate.getIssuerX500Principal());
    }

    private static CertificateFactory getCertificateFactory() throws java.security.cert.CertificateException {
        return CertificateFactory.getInstance(CERTIFICATE_FACTORY_INSTANCE_NAME);
    }
}
