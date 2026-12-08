package ch.admin.bit.jeap.messaging.kafka.signature.common;

import lombok.RequiredArgsConstructor;

import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;

@RequiredArgsConstructor
public class SignatureCertificate {

    private final X509Certificate certificate;
    private final LocalDateTime validFrom;
    private final LocalDateTime validTo;

    public String getSubjectDistinguishedName() {
        return certificate.getSubjectX500Principal().getName();
    }

    public byte[] getSerialNumber() {
        return certificate.getSerialNumber().toByteArray();
    }
    public PublicKey getPublicKey() {
        return certificate.getPublicKey();
    }

    public X509Certificate certificate() {
        return certificate;
    }

    public boolean isExpired() {
        LocalDateTime now = LocalDateTime.now();
        return now.isAfter(validTo);
    }

    public boolean isNotYetValid() {
        LocalDateTime now = LocalDateTime.now();
        return now.isBefore(validFrom);
    }

    public long getValidityRemainingDays() {
        LocalDateTime now = LocalDateTime.now();
        return ChronoUnit.DAYS.between(now, validTo);
    }

    public static SignatureCertificate fromBytes(byte[] certificateBytes) {
        return of(CertificateHelper.generateCertificate(certificateBytes));
    }

    /**
     * All certificates of the given bytes, in the order they are given, e.g. a PEM bundle of an intermediate and a
     * root certificate.
     */
    public static List<SignatureCertificate> allFromBytes(byte[] certificateBytes) {
        return CertificateHelper.generateCertificates(certificateBytes).stream()
                .map(SignatureCertificate::of)
                .toList();
    }

    private static SignatureCertificate of(X509Certificate certificate) {
        return new SignatureCertificate(certificate, convertToLocalDate(certificate.getNotBefore()), convertToLocalDate(certificate.getNotAfter()));
    }

    private static LocalDateTime convertToLocalDate(Date dateToConvert) {
        return dateToConvert.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }

    @Override
    public String toString() {
        return certificate.toString();
    }
}
