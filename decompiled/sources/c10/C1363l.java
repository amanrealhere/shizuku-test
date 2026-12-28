package c10;

import b50.AbstractC1068h;
import java.math.BigInteger;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: c10.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C1363l extends AbstractC1354i {

    /* JADX INFO: renamed from: d */
    public static final BigInteger f5561d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e */
    public static final BigInteger f5562e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c */
    public final BigInteger f5563c;

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00aa, code lost:
    
        if (1 == (p545x9.AbstractC11949y7.m21355t(r1, r15) ? 1 - (r4 & 2) : 0)) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ce, code lost:
    
        if (c10.C1363l.f5561d.equals(r14.modPow(r15, r1)) != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00da, code lost:
    
        throw new java.lang.IllegalArgumentException("Y value does not appear to be in correct group");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1363l(BigInteger bigInteger, C1357j c1357j) {
        super(false, c1357j);
        if (bigInteger == null) {
            throw new NullPointerException("y value cannot be null");
        }
        BigInteger bigInteger2 = c1357j.f5535b;
        if (bigInteger2.bitLength() > AbstractC1068h.m2667a(16384, "org.bouncycastle.dh.max_size")) {
            throw new IllegalArgumentException("DH modulus out of range");
        }
        BigInteger bigInteger3 = f5562e;
        if (bigInteger.compareTo(bigInteger3) < 0 || bigInteger.compareTo(bigInteger2.subtract(bigInteger3)) > 0) {
            throw new IllegalArgumentException("invalid DH public key");
        }
        BigInteger bigInteger4 = c1357j.f5536c;
        if (bigInteger4 != null) {
            if (bigInteger2.testBit(0) && bigInteger2.bitLength() - 1 == bigInteger4.bitLength() && bigInteger2.shiftRight(1).equals(bigInteger4)) {
                int iBitLength = bigInteger2.bitLength();
                int[] iArrM21347l = AbstractC11949y7.m21347l(iBitLength, bigInteger);
                int[] iArrM21347l2 = AbstractC11949y7.m21347l(iBitLength, bigInteger2);
                int length = iArrM21347l2.length;
                int i11 = 0;
                while (true) {
                    int i12 = iArrM21347l[0];
                    byte b9 = -1;
                    if (i12 == 0) {
                        int i13 = 0;
                        int i14 = length;
                        while (true) {
                            i14--;
                            if (i14 >= 0) {
                                int i15 = iArrM21347l[i14];
                                iArrM21347l[i14] = i13;
                                i13 = i15;
                            }
                        }
                    } else {
                        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i12);
                        if (iNumberOfTrailingZeros > 0) {
                            int i16 = 0;
                            int i17 = length;
                            while (true) {
                                i17--;
                                if (i17 < 0) {
                                    break;
                                }
                                int i18 = iArrM21347l[i17];
                                iArrM21347l[i17] = (i16 << (-iNumberOfTrailingZeros)) | (i18 >>> iNumberOfTrailingZeros);
                                i16 = i18;
                            }
                            int i19 = iArrM21347l2[0];
                            i11 ^= (iNumberOfTrailingZeros << 1) & (i19 ^ (i19 >>> 1));
                        }
                        int i21 = length - 1;
                        while (true) {
                            if (i21 >= 0) {
                                int i22 = iArrM21347l[i21] - Integer.MIN_VALUE;
                                int i23 = iArrM21347l2[i21] - Integer.MIN_VALUE;
                                if (i22 < i23) {
                                    break;
                                }
                                if (i22 > i23) {
                                    b9 = 1;
                                    break;
                                }
                                i21--;
                            } else {
                                b9 = 0;
                                break;
                            }
                        }
                        if (b9 == 0) {
                            break;
                        }
                        if (b9 < 0) {
                            i11 ^= iArrM21347l[0] & iArrM21347l2[0];
                            int[] iArr = iArrM21347l;
                            iArrM21347l = iArrM21347l2;
                            iArrM21347l2 = iArr;
                        }
                        while (true) {
                            int i24 = length - 1;
                            if (iArrM21347l[i24] != 0) {
                                break;
                            } else {
                                length = i24;
                            }
                        }
                        AbstractC11949y7.m21331A(length, iArrM21347l, iArrM21347l2, iArrM21347l);
                    }
                }
            }
        }
        this.f5563c = bigInteger;
    }

    @Override // c10.AbstractC1354i
    public final boolean equals(Object obj) {
        return (obj instanceof C1363l) && ((C1363l) obj).f5563c.equals(this.f5563c) && super.equals(obj);
    }

    @Override // c10.AbstractC1354i
    public final int hashCode() {
        return super.hashCode() ^ this.f5563c.hashCode();
    }
}
