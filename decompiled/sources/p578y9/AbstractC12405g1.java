package p578y9;

import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.TpmEvidence;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p376pp.C8251j;

/* JADX INFO: renamed from: y9.g1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12405g1 {
    /* JADX INFO: renamed from: a */
    public static X509Certificate m21926a(byte[] der) throws IOException, CertificateException {
        AbstractC6405j.m14278f(der, "der");
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(der);
        try {
            Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
            AbstractC6405j.m14276d(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) certificateGenerateCertificate;
            byteArrayInputStream.close();
            return x509Certificate;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(byteArrayInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m21927b(TpmEvidence tpmEvidence) throws C8251j {
        if (tpmEvidence == null) {
            return new byte[0];
        }
        if (tpmEvidence.getAkCertificateDer().length == 0) {
            return tpmEvidence.getAkPublicKey();
        }
        byte[] encoded = m21926a(tpmEvidence.getAkCertificateDer()).getPublicKey().getEncoded();
        if (tpmEvidence.getAkPublicKey().length != 0 && !Arrays.equals(tpmEvidence.getAkPublicKey(), encoded)) {
            throw new C8251j(null, "ak_public_key does not match ak_certificate_der: possible key substitution");
        }
        AbstractC6405j.m14275c(encoded);
        return encoded;
    }

    /* JADX INFO: renamed from: c */
    public static PublicKey m21928c(byte[] spkiDer) throws C8251j {
        AbstractC6405j.m14278f(spkiDer, "spkiDer");
        if (spkiDer.length == 0) {
            throw new C8251j(null, "AK public key is missing");
        }
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(spkiDer));
        } catch (Exception e2) {
            throw new C8251j(e2, AbstractC2834b.m8492i("parse AK RSA public key: ", e2.getMessage()));
        }
    }
}
