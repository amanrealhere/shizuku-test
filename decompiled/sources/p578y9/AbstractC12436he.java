package p578y9;

import cc.C1623e;
import com.samsung.android.security.keystore.AttestationUtils;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p523wb.C11435b;

/* JADX INFO: renamed from: y9.he */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12436he {
    /* JADX INFO: renamed from: a */
    public static String m21949a(byte[] bArr) {
        try {
            return C1623e.f6571f.m3475f().m3473c(MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArr));
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("Failed to compute SHA-256 hash.", e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m21950b(byte[] bArr, byte[] bArr2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
            return mac.doFinal(bArr2);
        } catch (InvalidKeyException e2) {
            throw new C11435b("Invalid key used when calculating the AWS V4 Signature", e2);
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException("HmacSHA256 must be supported by the JVM.", e11);
        }
    }
}
