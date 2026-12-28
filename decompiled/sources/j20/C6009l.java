package j20;

import b50.AbstractC1062b;
import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: renamed from: j20.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C6009l extends AbstractC6007j {

    /* JADX INFO: renamed from: H */
    public final BigInteger f26902H;

    /* JADX INFO: renamed from: f */
    public final BigInteger f26903f;

    /* JADX INFO: renamed from: s */
    public final BigInteger f26904s;

    public C6009l(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(4);
        this.f26903f = bigInteger;
        this.f26904s = bigInteger2;
        this.f26902H = bigInteger3;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        BigInteger bigInteger = this.f26902H;
        if (bigInteger.signum() == 0) {
            return this;
        }
        BigInteger bigInteger2 = this.f26904s;
        BigInteger bigInteger3 = this.f26903f;
        return new C6009l(bigInteger3, bigInteger2, bigInteger3.subtract(bigInteger));
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        BigInteger bigInteger;
        int i11;
        BigInteger bigInteger2;
        if (mo13740t() || mo13739s()) {
            return this;
        }
        BigInteger bigInteger3 = this.f26903f;
        int i12 = 0;
        if (!bigInteger3.testBit(0)) {
            throw new RuntimeException("not done yet");
        }
        int i13 = 1;
        boolean zTestBit = bigInteger3.testBit(1);
        AbstractC5996a0 abstractC5996a0 = null;
        BigInteger bigInteger4 = this.f26904s;
        BigInteger bigInteger5 = this.f26902H;
        BigInteger bigInteger6 = InterfaceC5995a.f26860y0;
        if (zTestBit) {
            C6009l c6009l = new C6009l(bigInteger3, bigInteger4, bigInteger5.modPow(bigInteger3.shiftRight(2).add(bigInteger6), bigInteger3));
            if (c6009l.mo13724F().equals(this)) {
                return c6009l;
            }
            return null;
        }
        boolean zTestBit2 = bigInteger3.testBit(2);
        BigInteger bigIntegerM13775N = InterfaceC5995a.f26861z0;
        if (zTestBit2) {
            BigInteger bigIntegerModPow = bigInteger5.modPow(bigInteger3.shiftRight(3), bigInteger3);
            BigInteger bigIntegerM13774M = m13774M(bigIntegerModPow, bigInteger5);
            if (m13774M(bigIntegerM13774M, bigIntegerModPow).equals(bigInteger6)) {
                C6009l c6009l2 = new C6009l(bigInteger3, bigInteger4, bigIntegerM13774M);
                if (c6009l2.mo13724F().equals(this)) {
                    return c6009l2;
                }
                return null;
            }
            C6009l c6009l3 = new C6009l(bigInteger3, bigInteger4, m13775N(bigIntegerM13774M.multiply(bigIntegerM13775N.modPow(bigInteger3.shiftRight(2), bigInteger3))));
            if (c6009l3.mo13724F().equals(this)) {
                return c6009l3;
            }
            return null;
        }
        BigInteger bigIntegerShiftRight = bigInteger3.shiftRight(1);
        if (!bigInteger5.modPow(bigIntegerShiftRight, bigInteger3).equals(bigInteger6)) {
            return null;
        }
        BigInteger bigIntegerShiftLeft = bigInteger5.shiftLeft(1);
        if (bigIntegerShiftLeft.compareTo(bigInteger3) >= 0) {
            bigIntegerShiftLeft = bigIntegerShiftLeft.subtract(bigInteger3);
        }
        BigInteger bigIntegerShiftLeft2 = bigIntegerShiftLeft.shiftLeft(1);
        if (bigIntegerShiftLeft2.compareTo(bigInteger3) >= 0) {
            bigIntegerShiftLeft2 = bigIntegerShiftLeft2.subtract(bigInteger3);
        }
        BigInteger bigIntegerAdd = bigIntegerShiftRight.add(bigInteger6);
        BigInteger bigIntegerSubtract = bigInteger3.subtract(bigInteger6);
        Random random = new Random();
        while (true) {
            BigInteger bigInteger7 = new BigInteger(bigInteger3.bitLength(), random);
            if (bigInteger7.compareTo(bigInteger3) >= 0 || !m13775N(bigInteger7.multiply(bigInteger7).subtract(bigIntegerShiftLeft2)).modPow(bigIntegerShiftRight, bigInteger3).equals(bigIntegerSubtract)) {
                bigInteger = bigIntegerShiftRight;
                i11 = i12;
                i12 = i11;
                bigIntegerShiftRight = bigInteger;
            } else {
                int iBitLength = bigIntegerAdd.bitLength();
                AbstractC5996a0 abstractC5996a1 = abstractC5996a0;
                int lowestSetBit = bigIntegerAdd.getLowestSetBit();
                int i14 = iBitLength - i13;
                int i15 = i12;
                bigInteger = bigIntegerShiftRight;
                BigInteger bigIntegerM13774M2 = bigInteger6;
                BigInteger bigIntegerM13774M3 = bigIntegerM13774M2;
                BigInteger bigInteger8 = bigIntegerM13774M3;
                BigInteger bigInteger9 = bigIntegerM13775N;
                Random random2 = random;
                BigInteger bigIntegerM13775N2 = bigInteger7;
                while (true) {
                    bigInteger2 = bigIntegerSubtract;
                    int i16 = lowestSetBit + 1;
                    bigIntegerM13774M2 = m13774M(bigIntegerM13774M2, bigIntegerM13774M3);
                    if (i14 < i16) {
                        break;
                    }
                    if (bigIntegerAdd.testBit(i14)) {
                        bigIntegerM13774M3 = m13774M(bigIntegerM13774M2, bigInteger5);
                        BigInteger bigIntegerM13774M4 = m13774M(bigInteger8, bigIntegerM13775N2);
                        bigIntegerM13775N = m13775N(bigIntegerM13775N2.multiply(bigIntegerM13775N).subtract(bigInteger7.multiply(bigIntegerM13774M2)));
                        bigIntegerM13775N2 = m13775N(bigIntegerM13775N2.multiply(bigIntegerM13775N2).subtract(bigIntegerM13774M3.shiftLeft(1)));
                        bigInteger8 = bigIntegerM13774M4;
                    } else {
                        BigInteger bigIntegerM13775N3 = m13775N(bigInteger8.multiply(bigIntegerM13775N).subtract(bigIntegerM13774M2));
                        BigInteger bigIntegerM13775N4 = m13775N(bigIntegerM13775N2.multiply(bigIntegerM13775N).subtract(bigInteger7.multiply(bigIntegerM13774M2)));
                        bigIntegerM13775N = m13775N(bigIntegerM13775N.multiply(bigIntegerM13775N).subtract(bigIntegerM13774M2.shiftLeft(1)));
                        bigIntegerM13775N2 = bigIntegerM13775N4;
                        bigInteger8 = bigIntegerM13775N3;
                        bigIntegerM13774M3 = bigIntegerM13774M2;
                    }
                    i14--;
                    bigIntegerSubtract = bigInteger2;
                }
                BigInteger bigIntegerM13774M5 = m13774M(bigIntegerM13774M2, bigInteger5);
                BigInteger bigIntegerM13775N5 = m13775N(bigInteger8.multiply(bigIntegerM13775N).subtract(bigIntegerM13774M2));
                BigInteger bigIntegerM13775N6 = m13775N(bigIntegerM13775N2.multiply(bigIntegerM13775N).subtract(bigInteger7.multiply(bigIntegerM13774M2)));
                BigInteger bigIntegerM13775N7 = m13775N(bigIntegerM13774M2.multiply(bigIntegerM13774M5));
                for (int i17 = 1; i17 <= lowestSetBit; i17++) {
                    bigIntegerM13775N5 = m13774M(bigIntegerM13775N5, bigIntegerM13775N6);
                    bigIntegerM13775N6 = m13775N(bigIntegerM13775N6.multiply(bigIntegerM13775N6).subtract(bigIntegerM13775N7.shiftLeft(1)));
                    bigIntegerM13775N7 = m13775N(bigIntegerM13775N7.multiply(bigIntegerM13775N7));
                }
                BigInteger[] bigIntegerArr = {bigIntegerM13775N5, bigIntegerM13775N6};
                BigInteger bigInteger10 = bigIntegerArr[i15];
                BigInteger bigIntegerSubtract2 = bigIntegerArr[1];
                if (m13774M(bigIntegerSubtract2, bigIntegerSubtract2).equals(bigIntegerShiftLeft2)) {
                    if (bigIntegerSubtract2.testBit(i15)) {
                        bigIntegerSubtract2 = bigInteger3.subtract(bigIntegerSubtract2);
                    }
                    return new C6009l(bigInteger3, bigInteger4, bigIntegerSubtract2.shiftRight(1));
                }
                i11 = i15;
                if (bigInteger10.equals(bigInteger6)) {
                    i12 = i11;
                    i13 = 1;
                    abstractC5996a0 = abstractC5996a1;
                    bigIntegerShiftRight = bigInteger;
                    bigIntegerM13775N = bigInteger9;
                    random = random2;
                    bigIntegerSubtract = bigInteger2;
                } else {
                    if (!bigInteger10.equals(bigInteger2)) {
                        return abstractC5996a1;
                    }
                    i13 = 1;
                    abstractC5996a0 = abstractC5996a1;
                    bigIntegerM13775N = bigInteger9;
                    random = random2;
                    bigIntegerSubtract = bigInteger2;
                    i12 = i11;
                    bigIntegerShiftRight = bigInteger;
                }
            }
        }
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        BigInteger bigInteger = this.f26902H;
        return new C6009l(this.f26903f, this.f26904s, m13774M(bigInteger, bigInteger));
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        BigInteger bigIntegerMo13729L = abstractC5996a0.mo13729L();
        BigInteger bigIntegerMo13729L2 = abstractC5996a1.mo13729L();
        BigInteger bigInteger = this.f26902H;
        return new C6009l(this.f26903f, this.f26904s, m13775N(bigInteger.multiply(bigInteger).add(bigIntegerMo13729L.multiply(bigIntegerMo13729L2))));
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        BigInteger bigIntegerSubtract = this.f26902H.subtract(abstractC5996a0.mo13729L());
        int iSignum = bigIntegerSubtract.signum();
        BigInteger bigInteger = this.f26903f;
        if (iSignum < 0) {
            bigIntegerSubtract = bigIntegerSubtract.add(bigInteger);
        }
        return new C6009l(bigInteger, this.f26904s, bigIntegerSubtract);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return this.f26902H;
    }

    /* JADX INFO: renamed from: M */
    public final BigInteger m13774M(BigInteger bigInteger, BigInteger bigInteger2) {
        return m13775N(bigInteger.multiply(bigInteger2));
    }

    /* JADX INFO: renamed from: N */
    public final BigInteger m13775N(BigInteger bigInteger) {
        BigInteger bigInteger2 = this.f26903f;
        BigInteger bigInteger3 = this.f26904s;
        if (bigInteger3 == null) {
            return bigInteger.mod(bigInteger2);
        }
        boolean z9 = bigInteger.signum() < 0;
        if (z9) {
            bigInteger = bigInteger.abs();
        }
        int iBitLength = bigInteger2.bitLength();
        boolean zEquals = bigInteger3.equals(InterfaceC5995a.f26860y0);
        while (bigInteger.bitLength() > iBitLength + 1) {
            BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
            if (!zEquals) {
                bigIntegerShiftRight = bigIntegerShiftRight.multiply(bigInteger3);
            }
            bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
        }
        while (bigInteger.compareTo(bigInteger2) >= 0) {
            bigInteger = bigInteger.subtract(bigInteger2);
        }
        return (!z9 || bigInteger.signum() == 0) ? bigInteger : bigInteger2.subtract(bigInteger);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        BigInteger bigIntegerAdd = this.f26902H.add(abstractC5996a0.mo13729L());
        BigInteger bigInteger = this.f26903f;
        if (bigIntegerAdd.compareTo(bigInteger) >= 0) {
            bigIntegerAdd = bigIntegerAdd.subtract(bigInteger);
        }
        return new C6009l(bigInteger, this.f26904s, bigIntegerAdd);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        BigInteger bigIntegerAdd = this.f26902H.add(InterfaceC5995a.f26860y0);
        BigInteger bigInteger = this.f26903f;
        if (bigIntegerAdd.compareTo(bigInteger) == 0) {
            bigIntegerAdd = InterfaceC5995a.f26859x0;
        }
        return new C6009l(bigInteger, this.f26904s, bigIntegerAdd);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6009l)) {
            return false;
        }
        C6009l c6009l = (C6009l) obj;
        return this.f26903f.equals(c6009l.f26903f) && this.f26902H.equals(c6009l.f26902H);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        BigInteger bigIntegerMo13729L = abstractC5996a0.mo13729L();
        BigInteger bigInteger = this.f26903f;
        return new C6009l(bigInteger, this.f26904s, m13774M(this.f26902H, AbstractC1062b.m2611i(bigInteger, bigIntegerMo13729L)));
    }

    public final int hashCode() {
        return this.f26902H.hashCode() ^ this.f26903f.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return this.f26903f.bitLength();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        BigInteger bigInteger = this.f26902H;
        BigInteger bigInteger2 = this.f26903f;
        return new C6009l(bigInteger2, this.f26904s, AbstractC1062b.m2611i(bigInteger2, bigInteger));
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        return new C6009l(this.f26903f, this.f26904s, m13774M(this.f26902H, abstractC5996a0.mo13729L()));
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return new C6009l(this.f26903f, this.f26904s, m13775N(this.f26902H.multiply(abstractC5996a0.mo13729L()).subtract(abstractC5996a1.mo13729L().multiply(abstractC5996a2.mo13729L()))));
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return new C6009l(this.f26903f, this.f26904s, m13775N(this.f26902H.multiply(abstractC5996a0.mo13729L()).add(abstractC5996a1.mo13729L().multiply(abstractC5996a2.mo13729L()))));
    }
}
