package p484uq;

import c10.C1383r1;
import c50.AbstractC1559c;
import com.google.gson.JsonElement;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.domain.model.TransparencyProof;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.Base64;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p099dq.AbstractC4012c;
import p376pp.C8245d;
import p554xk.C12033a;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12458j1;
import p578y9.AbstractC12634sf;
import p610zc.C13113q;

/* JADX INFO: renamed from: uq.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10399e {

    /* JADX INFO: renamed from: a */
    public static final C10399e f41633a = new C10399e();

    /* JADX INFO: renamed from: b */
    public static boolean m19638b(TransparencyProof transparencyProof) {
        long epochSecond;
        try {
            C13113q c13113qM3825q = AbstractC12634sf.m22163c(transparencyProof.getCanonicalizedLogPayload()).m3825q();
            JsonElement jsonElementM22587A = c13113qM3825q.m22587A("expiresAt");
            if (jsonElementM22587A == null) {
                jsonElementM22587A = c13113qM3825q.m22587A("expires_at");
            }
            if (jsonElementM22587A != null) {
                try {
                    epochSecond = jsonElementM22587A.mo3827s();
                } catch (Exception unused) {
                    String strMo3828t = jsonElementM22587A.mo3828t();
                    if (strMo3828t == null) {
                        strMo3828t = "";
                    }
                    try {
                        epochSecond = Instant.parse(strMo3828t).getEpochSecond();
                    } catch (Exception unused2) {
                        AbstractC4012c.m11454f("TransparencyLogVerifier", "Failed to parse expiresAt: ".concat(strMo3828t), null);
                        epochSecond = 0;
                    }
                }
            } else {
                epochSecond = 0;
            }
            if (epochSecond == 0) {
                AbstractC4012c.m11454f("TransparencyLogVerifier", "expiresAt missing or invalid in log payload", null);
                throw new C8245d("Failed to verify log payload expiry", 880101, 0);
            }
            long epochSecond2 = Instant.now().getEpochSecond();
            boolean z9 = epochSecond2 < 60 + epochSecond;
            if (!z9) {
                AbstractC4012c.m11454f("TransparencyLogVerifier", "Transparency log payload expired: expiresAt=" + epochSecond + ", now=" + epochSecond2, null);
            }
            return z9;
        } catch (Exception e2) {
            AbstractC4012c.m11452d("TransparencyLogVerifier", "Failed to verify log payload expiry: " + e2.getMessage(), null);
            throw new C8245d("Failed to verify log payload expiry", 880101, 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19639c(Instant instant) {
        if (instant == null) {
            return true;
        }
        Instant instantNow = Instant.now();
        boolean zIsBefore = instantNow.isBefore(instant.minusSeconds(60L));
        boolean z9 = !zIsBefore;
        if (zIsBefore) {
            AbstractC4012c.m11454f("TransparencyLogVerifier", "Rekor key not yet valid: validFrom=" + instant + ", now=" + instantNow, null);
        }
        return z9;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m19640d(byte[] bArr, TransparencyProof transparencyProof) {
        byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArr);
        AbstractC6405j.m14275c(bArrDigest);
        String strM15670D = AbstractC7329l.m15670D(bArrDigest, "", new C12033a(2), 30);
        if (strM15670D.length() == 0) {
            AbstractC4012c.m11454f("TransparencyLogVerifier", "expectedArtifactHashHex is empty", null);
            return false;
        }
        try {
            byte[] bArrM21981b = AbstractC12458j1.m21981b(transparencyProof.getCanonicalizedLogPayload());
            if (bArrM21981b == null) {
                throw new C8245d("Error in verifyCanonicalizedLogPayload", 880100, 0);
            }
            byte[] bArrDigest2 = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArrM21981b);
            C1383r1 c1383r1 = AbstractC1559c.f6369a;
            String strM3440e = AbstractC1559c.m3440e(0, bArrDigest2.length, bArrDigest2);
            String string = AbstractC12165o.m21669X(strM15670D).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string.toLowerCase(locale);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            String lowerCase2 = strM3440e.toLowerCase(locale);
            AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
            if (lowerCase2.equals(lowerCase)) {
                AbstractC4012c.m11453e("TransparencyLogVerifier", "Canonicalized log payload integrity verified.");
                return true;
            }
            AbstractC4012c.m11454f("TransparencyLogVerifier", "Artifact manifest hash mismatch: got " + lowerCase2 + " want " + lowerCase, null);
            throw new C8245d("Error in verifyCanonicalizedLogPayload", 880100, 0);
        } catch (Exception e2) {
            AbstractC4012c.m11452d("TransparencyLogVerifier", "Error in verifyCanonicalizedLogPayload: " + e2.getMessage(), e2);
            throw new C8245d("Error in verifyCanonicalizedLogPayload", 880100, 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m19641e(String str, byte[] bArr) throws IOException {
        Charset charset = AbstractC12151a.f46090a;
        byte[] bytes = str.getBytes(charset);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        byte[] bytes2 = "DSSEv1 ".getBytes(charset);
        AbstractC6405j.m14277e(bytes2, "getBytes(...)");
        byte[] bytes3 = (bytes.length + " ").getBytes(charset);
        AbstractC6405j.m14277e(bytes3, "getBytes(...)");
        byte[] bytes4 = (bArr.length + " ").getBytes(charset);
        AbstractC6405j.m14277e(bytes4, "getBytes(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bytes2);
        byteArrayOutputStream.write(bytes3);
        byteArrayOutputStream.write(bytes);
        byte[] bytes5 = " ".getBytes(charset);
        AbstractC6405j.m14277e(bytes5, "getBytes(...)");
        byteArrayOutputStream.write(bytes5);
        byteArrayOutputStream.write(bytes4);
        byteArrayOutputStream.write(bArr);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: renamed from: f */
    public static void m19642f(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        if (!upperCase.equals("PKIX_ECDSA_P256_SHA_256") && !upperCase.equals("ECDSA_P256_SHA256")) {
            throw new C8245d("Unsupported DSSE public key algorithm: ".concat(str), 880104, 0);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m19643g(String canonicalizedLogPayload, String str) {
        AbstractC6405j.m14278f(canonicalizedLogPayload, "canonicalizedLogPayload");
        try {
            byte[] bytes = canonicalizedLogPayload.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bytes);
            C1383r1 c1383r1 = AbstractC1559c.f6369a;
            String strM3440e = AbstractC1559c.m3440e(0, bArrDigest.length, bArrDigest);
            byte[] bArrDecode = Base64.getDecoder().decode(str);
            String string = AbstractC12165o.m21669X(AbstractC1559c.m3440e(0, bArrDecode.length, bArrDecode)).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string.toLowerCase(locale);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            String lowerCase2 = strM3440e.toLowerCase(locale);
            AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
            if (lowerCase2.equals(lowerCase)) {
                return;
            }
            AbstractC4012c.m11454f("TransparencyLogVerifier", "Log payload hash mismatch: got " + lowerCase2 + " want " + lowerCase, null);
            throw new C8245d("Error in verifyLogPayloadHash", 880100, 0);
        } catch (Exception e2) {
            AbstractC4012c.m11452d("TransparencyLogVerifier", "Failed to verify log payload hash: " + e2.getMessage(), e2);
            throw new C8245d("Failed to verify log payload hash", 880100, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m19644h(C10399e c10399e, Instant instant) {
        if (instant == null) {
            return;
        }
        Instant instantNow = Instant.now();
        if (instantNow.isBefore(instant.minusSeconds(60L))) {
            AbstractC4012c.m11454f("TransparencyLogVerifier", "DSSE key not yet valid: validFrom=" + instant + ", now=" + instantNow, null);
            throw new C8245d("DSSE verification key is not yet valid", 880104, 0);
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m19645i(String rekorVkBase64, String expectedTlogKeyId) {
        AbstractC6405j.m14278f(rekorVkBase64, "rekorVkBase64");
        AbstractC6405j.m14278f(expectedTlogKeyId, "expectedTlogKeyId");
        try {
            byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(Base64.getDecoder().decode(rekorVkBase64));
            C1383r1 c1383r1 = AbstractC1559c.f6369a;
            String strM3440e = AbstractC1559c.m3440e(0, bArrDigest.length, bArrDigest);
            boolean zEquals = strM3440e.equals(expectedTlogKeyId);
            if (zEquals) {
                return zEquals;
            }
            AbstractC4012c.m11454f("TransparencyLogVerifier", "Tlog key ID mismatch: computed=" + strM3440e + ", expected=" + expectedTlogKeyId, null);
            return zEquals;
        } catch (Exception e2) {
            AbstractC4012c.m11452d("TransparencyLogVerifier", "Failed to verify tlog key ID", e2);
            throw new C8245d("Failed to verify tlog key ID", 880102, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m19646a(String dssePublicKeyBase64, String dssePublicKeyAlgo, Instant instant, String str, String canonicalizedLogPayload, String str2) {
        AbstractC6405j.m14278f(dssePublicKeyBase64, "dssePublicKeyBase64");
        AbstractC6405j.m14278f(dssePublicKeyAlgo, "dssePublicKeyAlgo");
        AbstractC6405j.m14278f(canonicalizedLogPayload, "canonicalizedLogPayload");
        try {
            m19644h(this, instant);
            m19642f(dssePublicKeyAlgo);
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(dssePublicKeyBase64)));
            byte[] bArrDecode = Base64.getDecoder().decode(str);
            byte[] bytes = canonicalizedLogPayload.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            byte[] bArrM19641e = m19641e(str2, bytes);
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(bArrM19641e);
            if (signature.verify(bArrDecode)) {
                AbstractC4012c.m11453e("TransparencyLogVerifier", "DSSE signature verified successfully over PAE.");
            } else {
                AbstractC4012c.m11454f("TransparencyLogVerifier", "DSSE signature verification failed: signature does not match PAE", null);
                throw new C8245d("DSSE signature verification failed", 880104, 0);
            }
        } catch (C8245d e2) {
            throw e2;
        } catch (Exception e11) {
            AbstractC4012c.m11452d("TransparencyLogVerifier", "Failed to verify DSSE signature: " + e11.getMessage(), e11);
            throw new C8245d("Failed to verify DSSE signature", 880104, 0);
        }
    }
}
