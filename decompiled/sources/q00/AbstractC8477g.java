package q00;

import b50.AbstractC1062b;
import com.samsung.android.sdk.cover.ScoverState;
import j20.AbstractC5996a0;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: q00.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8477g {

    /* JADX INFO: renamed from: a */
    public static final BigInteger f35956a = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: b */
    public static final BigInteger f35957b;

    static {
        BigInteger.valueOf(12L);
        f35957b = BigInteger.valueOf(24L);
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger[] m17589a(int i11, int i12, SecureRandom secureRandom) {
        if (i11 < 64) {
            throw new IllegalArgumentException("size < 64");
        }
        int i13 = i11 >>> 2;
        int i14 = (i11 + 7) / 8;
        int i15 = (i14 * 8) - i11;
        byte[] bArr = new byte[i14];
        while (true) {
            secureRandom.nextBytes(bArr);
            int i16 = 0;
            bArr[0] = (byte) ((bArr[0] & (ScoverState.TYPE_NFC_SMART_COVER >>> i15)) | (128 >>> i15));
            int i17 = i14 - 1;
            bArr[i17] = (byte) (bArr[i17] | 7);
            BigInteger bigInteger = new BigInteger(1, bArr);
            BigInteger bigIntegerMod = bigInteger.mod(BigInteger.valueOf(3L));
            BigInteger bigInteger2 = AbstractC1062b.f4799a;
            int iIntValueExact = bigIntegerMod.intValueExact();
            if (iIntValueExact != 2) {
                bigInteger = bigInteger.add(BigInteger.valueOf((2 - iIntValueExact) * (-8)));
            }
            while (true) {
                i16++;
                if (i16 > 256 || bigInteger.bitLength() != i11) {
                    break;
                }
                BigInteger bigIntegerMod2 = bigInteger.mod(BigInteger.valueOf(1078282205));
                BigInteger bigInteger3 = AbstractC1062b.f4799a;
                int iIntValueExact2 = bigIntegerMod2.intValueExact();
                if (iIntValueExact2 % 5 >= 2 && iIntValueExact2 % 7 >= 2 && iIntValueExact2 % 11 >= 2 && iIntValueExact2 % 13 >= 2 && iIntValueExact2 % 17 >= 2 && iIntValueExact2 % 19 >= 2 && iIntValueExact2 % 23 >= 2 && iIntValueExact2 % 29 >= 2) {
                    int iIntValueExact3 = bigInteger.mod(BigInteger.valueOf(95041567)).intValueExact();
                    if (iIntValueExact3 % 31 >= 2 && iIntValueExact3 % 37 >= 2 && iIntValueExact3 % 41 >= 2 && iIntValueExact3 % 43 >= 2 && iIntValueExact3 % 47 >= 2) {
                        int iIntValueExact4 = bigInteger.mod(BigInteger.valueOf(907383479)).intValueExact();
                        if (iIntValueExact4 % 53 >= 2 && iIntValueExact4 % 59 >= 2 && iIntValueExact4 % 61 >= 2 && iIntValueExact4 % 67 >= 2 && iIntValueExact4 % 71 >= 2 && !AbstractC1062b.m2610h(bigInteger)) {
                            BigInteger bigIntegerShiftRight = bigInteger.shiftRight(1);
                            if (!AbstractC1062b.m2610h(bigIntegerShiftRight)) {
                                BigInteger bigInteger4 = f35956a;
                                if (!bigInteger4.modPow(bigInteger, bigInteger).equals(bigInteger4) || !bigIntegerShiftRight.isProbablePrime(i12) || AbstractC5996a0.m13716l(bigInteger) < i13) {
                                    break;
                                }
                                return new BigInteger[]{bigInteger, bigIntegerShiftRight};
                            }
                        }
                    }
                }
                bigInteger = bigInteger.add(f35957b);
            }
        }
    }
}
