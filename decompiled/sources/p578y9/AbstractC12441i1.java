package p578y9;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.domain.model.Nonce;
import com.sec.spac.core.domain.model.TpmEvidence;
import cz.C3590c0;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import nu.C7653c;
import nu.C7654d;
import p099dq.AbstractC4012c;
import p306m8.C7238b;
import p376pp.C8251j;
import p474u9.AbstractC10177l0;
import p483up.C10393d;
import p558xp.AbstractC12060b;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: y9.i1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12441i1 {
    /* JADX INFO: renamed from: a */
    public static C7238b m21952a(TpmEvidence tpmEvidence, Nonce nonce, byte[] userData) {
        String message;
        String str;
        AbstractC6405j.m14278f(userData, "userData");
        try {
            if (tpmEvidence.getCaCertificateDer().length != 0 && tpmEvidence.getEkCertificateDer().length != 0) {
                m21953b("EK", tpmEvidence.getCaCertificateDer(), tpmEvidence.getEkCertificateDer());
            }
            if (tpmEvidence.getCaCertificateDer().length != 0 && tpmEvidence.getAkCertificateDer().length != 0) {
                m21953b("AK", tpmEvidence.getCaCertificateDer(), tpmEvidence.getAkCertificateDer());
            }
            if (!m21954c(AbstractC12405g1.m21928c(AbstractC12405g1.m21927b(tpmEvidence)), tpmEvidence.getQuote(), AbstractC12423h1.m21942c(tpmEvidence.getSignature()))) {
                AbstractC4012c.m11454f("TpmQuoteVerifier", "TPM quote signature verification failed", null);
                return null;
            }
            C7238b c7238bM21941b = AbstractC12423h1.m21941b(tpmEvidence.getQuote());
            if (!m21956e((byte[]) c7238bM21941b.f30697b, nonce, userData)) {
                AbstractC4012c.m11454f("TpmQuoteVerifier", "TPM quote nonce (ExtraData) mismatch", null);
                return null;
            }
            if (m21955d(c7238bM21941b, tpmEvidence.getPcrs())) {
                return c7238bM21941b;
            }
            AbstractC4012c.m11454f("TpmQuoteVerifier", "TPM quote PCR digest mismatch", null);
            return null;
        } catch (C8251j e2) {
            message = e2.getMessage();
            str = "TPM quote verification failed: ";
            AbstractC2834b.m8480A(str, message, "TpmQuoteVerifier", null);
            return null;
        } catch (Exception e11) {
            message = e11.getMessage();
            str = "TPM quote verification error: ";
            AbstractC2834b.m8480A(str, message, "TpmQuoteVerifier", null);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21953b(String str, byte[] bArr, byte[] bArr2) throws C8251j, IOException, CertificateException {
        X509Certificate x509CertificateM21926a = AbstractC12405g1.m21926a(bArr);
        try {
            AbstractC12405g1.m21926a(bArr2).verify(x509CertificateM21926a.getPublicKey());
        } catch (Exception e2) {
            throw new C8251j(e2, AbstractC10177l0.m19442h(str, " certificate chain verification failed: ", e2.getMessage()));
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m21954c(PublicKey publicKey, byte[] bArr, C3590c0 c3590c0) throws NoSuchAlgorithmException, SignatureException, C8251j, InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        Signature signature;
        int iBitLength;
        int i11 = c3590c0.f19438b;
        byte[] bArr2 = (byte[]) c3590c0.f19439c;
        int i12 = c3590c0.f19437a;
        if (i11 != 4) {
            switch (i11) {
                case 11:
                    str = AttestationUtils.PUBKEY_DIGEST_ALGORITHM;
                    break;
                case 12:
                    str = "SHA-384";
                    break;
                case 13:
                    str = "SHA-512";
                    break;
                default:
                    throw new C8251j(null, AbstractC2834b.m8492i("unsupported TPM sig hash 0x", Integer.toHexString(i11)));
            }
        } else {
            str = "SHA-1";
        }
        String str2 = str;
        if (i12 == 20) {
            Signature signature2 = Signature.getInstance(AbstractC12172v.m21691l(str2, "-", "", false).concat("withRSA"));
            signature2.initVerify(publicKey);
            signature2.update(bArr);
            return signature2.verify(bArr2);
        }
        if (i12 != 22) {
            throw new C8251j(null, AbstractC2834b.m8492i("unsupported TPM sig alg 0x", Integer.toHexString(i12)));
        }
        int digestLength = MessageDigest.getInstance(str2).getDigestLength();
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        c7654dM15775e.add(Integer.valueOf(digestLength));
        RSAPublicKey rSAPublicKey = publicKey instanceof RSAPublicKey ? (RSAPublicKey) publicKey : null;
        if (rSAPublicKey != null && (iBitLength = (((rSAPublicKey.getModulus().bitLength() + 6) / 8) - digestLength) - 2) >= 0 && iBitLength != digestLength) {
            c7654dM15775e.add(Integer.valueOf(iBitLength));
        }
        C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
        if (c7654dM15773c == null || !c7654dM15773c.isEmpty()) {
            ListIterator listIterator = c7654dM15773c.listIterator(0);
            do {
                C7653c c7653c = (C7653c) listIterator;
                if (c7653c.hasNext()) {
                    int iIntValue = ((Number) c7653c.next()).intValue();
                    signature = Signature.getInstance("RSASSA-PSS", AbstractC12060b.f45906a);
                    signature.setParameter(new PSSParameterSpec(str2, "MGF1", new MGF1ParameterSpec(str2), iIntValue, 1));
                    signature.initVerify(publicKey);
                    signature.update(bArr);
                }
            } while (!signature.verify(bArr2));
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21955d(C7238b c7238b, byte[] bArr) throws C8251j {
        String str;
        ArrayList arrayList = (ArrayList) c7238b.f30698c;
        int i11 = ((C10393d) AbstractC7332o.m15720H(arrayList)).f41619a;
        if (i11 == 4) {
            str = "SHA-1";
        } else if (i11 == 11) {
            str = AttestationUtils.PUBKEY_DIGEST_ALGORITHM;
        } else {
            if (i11 != 12) {
                throw new C8251j(null, AbstractC2834b.m8492i("unsupported PCR bank hash 0x", Integer.toHexString(((C10393d) AbstractC7332o.m15720H(arrayList)).f41619a)));
            }
            str = "SHA-384";
        }
        return Arrays.equals(MessageDigest.getInstance(str).digest(bArr), (byte[]) c7238b.f30699d);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m21956e(byte[] bArr, Nonce nonce, byte[] bArr2) throws NoSuchAlgorithmException {
        boolean z9 = nonce != null;
        boolean z11 = bArr2.length == 0;
        if (!z9 && z11) {
            return bArr.length == 0;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        if (nonce != null) {
            messageDigest.update(nonce.getValue());
            messageDigest.update(nonce.getIat());
        }
        if (!z11) {
            messageDigest.update(bArr2);
        }
        return Arrays.equals(bArr, messageDigest.digest());
    }
}
