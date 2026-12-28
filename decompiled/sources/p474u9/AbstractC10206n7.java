package p474u9;

import com.samsung.android.security.keystore.AttestationUtils;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: renamed from: u9.n7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10206n7 {
    /* JADX INFO: renamed from: a */
    public static String m19473a(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            return String.format(Locale.US, "%064x", new BigInteger(1, messageDigest.digest()));
        } catch (NoSuchAlgorithmException e2) {
            AbstractC10217o7.m19481g("failed to hash : " + e2.getMessage());
            return null;
        }
    }
}
