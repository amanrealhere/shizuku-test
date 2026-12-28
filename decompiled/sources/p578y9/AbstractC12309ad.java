package p578y9;

import com.samsung.android.security.keystore.AttestationUtils;
import java.math.BigInteger;
import java.security.MessageDigest;
import kotlin.jvm.internal.AbstractC6405j;
import p376pp.C8243b;

/* JADX INFO: renamed from: y9.ad */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12309ad {
    /* JADX INFO: renamed from: a */
    public static byte[] m21840a(int i11, BigInteger bigInteger) {
        if (BigInteger.ONE.shiftLeft(i11 * 8).compareTo(bigInteger) < 0) {
            throw new C8243b("Integer too large", 800005, (Exception) null, 4);
        }
        byte[] bArr = new byte[i11];
        while (true) {
            i11--;
            if (bigInteger.compareTo(BigInteger.ZERO) <= 0) {
                return bArr;
            }
            bArr[i11] = bigInteger.mod(BigInteger.valueOf(256L)).byteValue();
            BigInteger bigIntegerValueOf = BigInteger.valueOf(256L);
            AbstractC6405j.m14277e(bigIntegerValueOf, "valueOf(...)");
            bigInteger = bigInteger.divide(bigIntegerValueOf);
            AbstractC6405j.m14277e(bigInteger, "divide(...)");
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m21841b(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArr);
        AbstractC6405j.m14277e(bArrDigest, "digest(...)");
        return bArrDigest;
    }
}
