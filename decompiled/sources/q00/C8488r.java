package q00;

import b50.AbstractC1062b;
import c10.C1365l1;
import c10.C1368m1;
import c10.C1371n1;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;
import h00.C5250m;
import h00.InterfaceC5228b;
import i20.AbstractC5623a;
import j20.AbstractC5996a0;
import java.math.BigInteger;
import java.security.SecureRandom;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: q00.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C8488r implements InterfaceC5228b {

    /* JADX INFO: renamed from: b */
    public static final BigInteger f35991b = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a */
    public C1365l1 f35992a;

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: K */
    public final void mo2525K(C5236f c5236f) {
        this.f35992a = (C1365l1) c5236f;
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX INFO: renamed from: a */
    public final BigInteger m17604a(int i11, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3;
        int i12;
        int i13 = 0;
        for (int i14 = 0; i14 != i11 * 5; i14++) {
            SecureRandom secureRandom = this.f35992a.f24422a;
            BigInteger bigInteger4 = AbstractC1062b.f4801c;
            if (i11 < 2) {
                throw new IllegalArgumentException("bitLength < 2");
            }
            int iM19435a = 7;
            if (i11 != 2) {
                int i15 = (i11 + 7) / 8;
                int i16 = (i15 * 8) - i11;
                byte[] bArr = new byte[i15];
                while (true) {
                    secureRandom.nextBytes(bArr);
                    bArr[i13] = (byte) ((bArr[i13] & (ScoverState.TYPE_NFC_SMART_COVER >>> i16)) | (1 << (7 - i16)));
                    int i17 = i15 - 1;
                    bArr[i17] = (byte) (bArr[i17] | 1);
                    bigInteger3 = new BigInteger(1, bArr);
                    int i18 = i13;
                    while (true) {
                        if (!AbstractC1062b.m2610h(bigInteger3)) {
                            if (bigInteger3.isProbablePrime(1)) {
                                break;
                            }
                        } else {
                            bigInteger3 = bigInteger3.add(bigInteger4);
                            i18++;
                            if (i18 < 256 && bigInteger3.bitLength() == i11) {
                                i13 = 0;
                            }
                        }
                        i13 = 0;
                    }
                }
                bigInteger4 = bigInteger3;
            } else if (secureRandom.nextInt() >= 0) {
                bigInteger4 = AbstractC1062b.f4802d;
            }
            BigInteger bigIntegerMod = bigInteger4.mod(bigInteger);
            BigInteger bigInteger5 = f35991b;
            if (!bigIntegerMod.equals(bigInteger5) && bigInteger4.multiply(bigInteger4).compareTo(bigInteger2) >= 0) {
                int iBitLength = bigInteger4.bitLength();
                int i19 = this.f35992a.f5566d;
                if (iBitLength >= 1536) {
                    if (i19 <= 100) {
                        iM19435a = 3;
                    } else if (i19 <= 128) {
                        iM19435a = 4;
                    } else {
                        iM19435a = AbstractC10177l0.m19435a(i19, 127, 2, 4);
                    }
                } else if (iBitLength >= 1024) {
                    if (i19 <= 100) {
                        iM19435a = 4;
                    } else if (i19 <= 112) {
                        iM19435a = 5;
                    } else {
                        iM19435a = AbstractC10177l0.m19435a(i19, 111, 2, 5);
                    }
                } else if (iBitLength < 512) {
                    iM19435a = 40;
                    if (i19 > 80) {
                        i12 = 79;
                        iM19435a = AbstractC10177l0.m19435a(i19, i12, 2, iM19435a);
                    }
                } else if (i19 <= 80) {
                    iM19435a = 5;
                } else if (i19 > 100) {
                    i12 = 99;
                    iM19435a = AbstractC10177l0.m19435a(i19, i12, 2, iM19435a);
                }
                if (!AbstractC5623a.m13145b(bigInteger4) && AbstractC5623a.m13146c(bigInteger4, this.f35992a.f24422a, iM19435a) && bigInteger.gcd(bigInteger4.subtract(bigInteger5)).equals(bigInteger5)) {
                    return bigInteger4;
                }
            }
        }
        throw new IllegalStateException("unable to generate prime number for RSA key");
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: u */
    public final C5250m mo2526u() {
        BigInteger bigIntegerM17604a;
        BigInteger bigIntegerMultiply;
        C8488r c8488r = this;
        int i11 = c8488r.f35992a.f24423b;
        int i12 = (i11 + 1) / 2;
        int i13 = i11 - i12;
        int i14 = i11 / 2;
        int i15 = i14 - 100;
        int i16 = i11 / 3;
        if (i15 < i16) {
            i15 = i16;
        }
        int i17 = i11 >> 2;
        BigInteger bigIntegerPow = BigInteger.valueOf(2L).pow(i14);
        BigInteger bigInteger = f35991b;
        BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(i11 - 1);
        BigInteger bigIntegerShiftLeft2 = bigInteger.shiftLeft(i15);
        C5250m c5250m = null;
        boolean z9 = false;
        while (!z9) {
            BigInteger bigInteger2 = c8488r.f35992a.f5565c;
            BigInteger bigIntegerM17604a2 = c8488r.m17604a(i12, bigInteger2, bigIntegerShiftLeft);
            while (true) {
                bigIntegerM17604a = c8488r.m17604a(i13, bigInteger2, bigIntegerShiftLeft);
                BigInteger bigIntegerAbs = bigIntegerM17604a.subtract(bigIntegerM17604a2).abs();
                i13 = i13;
                if (bigIntegerAbs.bitLength() >= i15 && bigIntegerAbs.compareTo(bigIntegerShiftLeft2) > 0) {
                    bigIntegerMultiply = bigIntegerM17604a2.multiply(bigIntegerM17604a);
                    if (bigIntegerMultiply.bitLength() == i11) {
                        if (AbstractC5996a0.m13716l(bigIntegerMultiply) >= i17) {
                            break;
                        }
                        bigIntegerM17604a2 = c8488r.m17604a(i12, bigInteger2, bigIntegerShiftLeft);
                    } else {
                        bigIntegerM17604a2 = bigIntegerM17604a2.max(bigIntegerM17604a);
                    }
                } else {
                    c8488r = this;
                    bigInteger2 = bigInteger2;
                    i11 = i11;
                }
            }
            if (bigIntegerM17604a2.compareTo(bigIntegerM17604a) < 0) {
                bigIntegerM17604a = bigIntegerM17604a2;
                bigIntegerM17604a2 = bigIntegerM17604a;
            }
            BigInteger bigIntegerSubtract = bigIntegerM17604a2.subtract(bigInteger);
            BigInteger bigIntegerSubtract2 = bigIntegerM17604a.subtract(bigInteger);
            int i18 = i11;
            BigInteger bigIntegerModInverse = bigInteger2.modInverse(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2));
            if (bigIntegerModInverse.compareTo(bigIntegerPow) > 0) {
                z9 = true;
                c5250m = new C5250m(new C1368m1(false, bigIntegerMultiply, bigInteger2, true), new C1371n1(bigIntegerMultiply, bigInteger2, bigIntegerModInverse, bigIntegerM17604a2, bigIntegerM17604a, bigIntegerModInverse.remainder(bigIntegerSubtract), bigIntegerModInverse.remainder(bigIntegerSubtract2), AbstractC1062b.m2611i(bigIntegerM17604a2, bigIntegerM17604a), true));
            }
            c8488r = this;
            i13 = i13;
            i11 = i18;
        }
        return c5250m;
    }
}
