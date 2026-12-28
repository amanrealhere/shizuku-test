package q00;

import b50.AbstractC1062b;
import c10.C1357j;
import j20.AbstractC5996a0;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: q00.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8476f {

    /* JADX INFO: renamed from: a */
    public static final BigInteger f35954a = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: b */
    public static final BigInteger f35955b = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: a */
    public static BigInteger m17588a(C1357j c1357j, SecureRandom secureRandom) {
        BigInteger bigIntegerM2607e;
        BigInteger bit;
        int i11 = c1357j.f5539f;
        if (i11 != 0) {
            int i12 = i11 >>> 2;
            do {
                bit = AbstractC1062b.m2606d(i11, secureRandom).setBit(i11 - 1);
            } while (AbstractC5996a0.m13716l(bit) < i12);
            return bit;
        }
        int i13 = c1357j.f5538e;
        BigInteger bigInteger = f35955b;
        BigInteger bigIntegerShiftLeft = i13 != 0 ? f35954a.shiftLeft(i13 - 1) : bigInteger;
        BigInteger bigInteger2 = c1357j.f5536c;
        if (bigInteger2 == null) {
            bigInteger2 = c1357j.f5535b;
        }
        BigInteger bigIntegerSubtract = bigInteger2.subtract(bigInteger);
        int iBitLength = bigIntegerSubtract.bitLength() >>> 2;
        do {
            bigIntegerM2607e = AbstractC1062b.m2607e(bigIntegerShiftLeft, bigIntegerSubtract, secureRandom);
        } while (AbstractC5996a0.m13716l(bigIntegerM2607e) < iBitLength);
        return bigIntegerM2607e;
    }
}
