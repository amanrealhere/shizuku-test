package j20;

import ac.C0222h;
import b50.AbstractC1062b;
import java.math.BigInteger;
import n20.C7462a;
import n20.C7463b;
import p142f8.C4652l;
import p143f9.C4679l;
import p271kx.C6455o;
import p545x9.AbstractC11949y7;
import q20.InterfaceC8495a;
import tm.C9809a;

/* JADX INFO: renamed from: j20.a0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5996a0 implements InterfaceC5995a {

    /* JADX INFO: renamed from: b */
    public static final int[] f26862b = {13, 41, 121, 337, 897, 2305};

    /* JADX INFO: renamed from: c */
    public static final byte[] f26863c = new byte[0];

    /* JADX INFO: renamed from: d */
    public static final int[] f26864d = new int[0];

    /* JADX INFO: renamed from: e */
    public static final AbstractC6013p[] f26865e = new AbstractC6013p[0];

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26866a;

    public /* synthetic */ AbstractC5996a0(int i11) {
        this.f26866a = i11;
    }

    /* JADX INFO: renamed from: C */
    public static C6023z m13709C(AbstractC6013p abstractC6013p, int i11) {
        AbstractC6005h abstractC6005h = abstractC6013p.f26911a;
        return (C6023z) abstractC6005h.m13769q(abstractC6013p, "bc_wnaf", new C0222h(i11, abstractC6013p, abstractC6005h));
    }

    /* JADX INFO: renamed from: D */
    public static AbstractC6013p m13710D(AbstractC6013p abstractC6013p, BigInteger bigInteger) {
        BigInteger bigIntegerAbs = bigInteger.abs();
        AbstractC6013p abstractC6013pMo13762m = abstractC6013p.f26911a.mo13762m();
        int iBitLength = bigIntegerAbs.bitLength();
        if (iBitLength > 0) {
            if (bigIntegerAbs.testBit(0)) {
                abstractC6013pMo13762m = abstractC6013p;
            }
            for (int i11 = 1; i11 < iBitLength; i11++) {
                abstractC6013p = abstractC6013p.mo13793y();
                if (bigIntegerAbs.testBit(i11)) {
                    abstractC6013pMo13762m = abstractC6013pMo13762m.mo13783a(abstractC6013p);
                }
            }
        }
        return bigInteger.signum() < 0 ? abstractC6013pMo13762m.mo13787o() : abstractC6013pMo13762m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public static AbstractC6013p m13711J(AbstractC6013p abstractC6013p, BigInteger bigInteger, AbstractC6013p abstractC6013p2, BigInteger bigInteger2) {
        AbstractC6013p abstractC6013pM13719p;
        AbstractC6013p abstractC6013pMo13783a;
        AbstractC6013p abstractC6013pM13743w;
        int i11;
        int[] iArr = f26862b;
        AbstractC6005h abstractC6005h = abstractC6013p.f26911a;
        if (!abstractC6005h.m13766i(abstractC6013p2.f26911a)) {
            throw new IllegalArgumentException("Point must be on the same curve");
        }
        AbstractC6013p abstractC6013pMo13764n = abstractC6005h.mo13764n(abstractC6013p2);
        if ((abstractC6005h instanceof AbstractC5999c) && ((AbstractC5999c) abstractC6005h).mo13751u()) {
            AbstractC6013p abstractC6013pMo13783a2 = abstractC6013p.m13815n(bigInteger).mo13783a(abstractC6013pMo13764n.m13815n(bigInteger2));
            m13718o(abstractC6013pMo13783a2);
            return abstractC6013pMo13783a2;
        }
        C7463b c7463b = abstractC6005h.f26896g;
        int i12 = 8;
        boolean z9 = true;
        boolean z11 = false;
        if (!(c7463b instanceof C7463b)) {
            Object[] objArr = bigInteger.signum() < 0;
            Object[] objArr2 = bigInteger2.signum() < 0;
            BigInteger bigIntegerAbs = bigInteger.abs();
            BigInteger bigIntegerAbs2 = bigInteger2.abs();
            int iM13717n = m13717n(bigIntegerAbs.bitLength(), 8, iArr);
            int iM13717n2 = m13717n(bigIntegerAbs2.bitLength(), 8, iArr);
            C6023z c6023zM13709C = m13709C(abstractC6013p, iM13717n);
            AbstractC6005h abstractC6005h2 = abstractC6013p.f26911a;
            C6023z c6023zM13709C2 = m13709C(abstractC6013pMo13764n, iM13717n2);
            int iM13715i = m13715i(abstractC6005h2);
            if (objArr == true || objArr2 == true || bigInteger.bitLength() > iM13715i || bigInteger2.bitLength() > iM13715i || c6023zM13709C.f26935a > 0 || c6023zM13709C2.f26935a > 0) {
                abstractC6013pM13719p = m13719p(objArr != false ? c6023zM13709C.f26938d : c6023zM13709C.f26937c, objArr != false ? c6023zM13709C.f26937c : c6023zM13709C.f26938d, m13714h(Math.min(8, c6023zM13709C.f26940f), bigIntegerAbs), objArr2 != false ? c6023zM13709C2.f26938d : c6023zM13709C2.f26937c, objArr2 != false ? c6023zM13709C2.f26937c : c6023zM13709C2.f26938d, m13714h(Math.min(8, c6023zM13709C2.f26940f), bigIntegerAbs2));
            } else {
                int iM13715i2 = m13715i(abstractC6005h2);
                if (bigInteger.bitLength() > iM13715i2 || bigInteger2.bitLength() > iM13715i2) {
                    throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
                }
                AbstractC6005h abstractC6005h3 = abstractC6013p.f26911a;
                C6015r c6015r = (C6015r) abstractC6005h3.m13769q(abstractC6013p, "bc_fixed_point", new C4679l(22, (Object) abstractC6005h3, (Object) abstractC6013p, false));
                AbstractC6005h abstractC6005h4 = abstractC6013pMo13764n.f26911a;
                C6015r c6015r2 = (C6015r) abstractC6005h4.m13769q(abstractC6013pMo13764n, "bc_fixed_point", new C4679l(22, (Object) abstractC6005h4, (Object) abstractC6013pMo13764n, false));
                AbstractC5996a0 abstractC5996a0 = c6015r.f26918b;
                AbstractC5996a0 abstractC5996a1 = c6015r2.f26918b;
                int i13 = c6015r.f26919c;
                if (i13 != c6015r2.f26919c) {
                    C6014q c6014q = new C6014q(0);
                    abstractC6013pMo13783a = c6014q.m13743w(abstractC6013p, bigInteger);
                    abstractC6013pM13743w = c6014q.m13743w(abstractC6013pMo13764n, bigInteger2);
                } else {
                    int i14 = ((iM13715i2 + i13) - 1) / i13;
                    AbstractC6013p abstractC6013pMo13762m = abstractC6005h2.mo13762m();
                    int i15 = i13 * i14;
                    int[] iArrM21347l = AbstractC11949y7.m21347l(i15, bigInteger);
                    int[] iArrM21347l2 = AbstractC11949y7.m21347l(i15, bigInteger2);
                    int i16 = i15 - 1;
                    for (int i17 = 0; i17 < i14; i17++) {
                        int i18 = 0;
                        int i19 = 0;
                        for (int i21 = i16 - i17; i21 >= 0; i21 -= i14) {
                            int i22 = i21 >>> 5;
                            int i23 = i21 & 31;
                            int i24 = iArrM21347l[i22] >>> i23;
                            i18 = ((i18 ^ (i24 >>> 1)) << 1) ^ i24;
                            int i25 = iArrM21347l2[i22] >>> i23;
                            i19 = ((i19 ^ (i25 >>> 1)) << 1) ^ i25;
                        }
                        abstractC6013pMo13762m = abstractC6013pMo13762m.mo13794z(abstractC5996a0.mo13742v(i18).mo13783a(abstractC5996a1.mo13742v(i19)));
                    }
                    abstractC6013pMo13783a = abstractC6013pMo13762m.mo13783a(c6015r.f26917a);
                    abstractC6013pM13743w = c6015r2.f26917a;
                }
                abstractC6013pM13719p = abstractC6013pMo13783a.mo13783a(abstractC6013pM13743w);
            }
            m13718o(abstractC6013pM13719p);
            return abstractC6013pM13719p;
        }
        AbstractC6013p[] abstractC6013pArr = {abstractC6013p, abstractC6013pMo13764n};
        BigInteger[] bigIntegerArr = {bigInteger, bigInteger2};
        BigInteger bigInteger3 = abstractC6013pArr[0].f26911a.f26893d;
        char c11 = 4;
        BigInteger[] bigIntegerArr2 = new BigInteger[4];
        int i26 = 0;
        int i27 = 0;
        while (true) {
            if (i26 >= 2) {
                break;
            }
            BigInteger[] bigIntegerArrM15996a = c7463b.m15996a(bigIntegerArr[i26].mod(bigInteger3));
            int i28 = i27 + 1;
            bigIntegerArr2[i27] = bigIntegerArrM15996a[0];
            i27 += 2;
            bigIntegerArr2[i28] = bigIntegerArrM15996a[1];
            i26++;
        }
        boolean[] zArr = new boolean[4];
        C6023z[] c6023zArr = new C6023z[4];
        byte[][] bArr = new byte[4][];
        C9809a c9809a = c7463b.f31233b;
        int i29 = 0;
        for (i11 = 2; i29 < i11; i11 = 2) {
            int i31 = i29 << 1;
            int i32 = i31 + 1;
            BigInteger bigInteger4 = bigIntegerArr2[i31];
            zArr[i31] = bigInteger4.signum() < 0 ? z9 : z11;
            boolean z12 = z9;
            BigInteger bigIntegerAbs3 = bigInteger4.abs();
            BigInteger bigInteger5 = bigIntegerArr2[i32];
            zArr[i32] = bigInteger5.signum() < 0 ? z12 : z11;
            boolean z13 = z11;
            BigInteger bigIntegerAbs4 = bigInteger5.abs();
            int iM13717n3 = m13717n(Math.max(bigIntegerAbs3.bitLength(), bigIntegerAbs4.bitLength()), i12, iArr);
            AbstractC6013p abstractC6013p3 = abstractC6013pArr[i29];
            C6023z c6023zM13709C3 = m13709C(abstractC6013p3, iM13717n3);
            AbstractC6013p[] abstractC6013pArr2 = abstractC6013pArr;
            boolean[] zArr2 = zArr;
            AbstractC6013p abstractC6013p4 = ((C7462a) abstractC6013p3.f26911a.m13769q(abstractC6013p3, "bc_endo", new C6455o(11, c7463b, abstractC6013p3))).f31231b;
            C6023z[] c6023zArr2 = c6023zArr;
            C6023z c6023z = (C6023z) abstractC6013p4.f26911a.m13769q(abstractC6013p4, "bc_wnaf", new C4679l(23, (Object) c6023zM13709C3, (Object) c9809a, false));
            int iMin = Math.min(8, c6023zM13709C3.f26940f);
            int iMin2 = Math.min(8, c6023z.f26940f);
            c6023zArr2[i31] = c6023zM13709C3;
            c6023zArr2[i32] = c6023z;
            bArr[i31] = m13714h(iMin, bigIntegerAbs3);
            bArr[i32] = m13714h(iMin2, bigIntegerAbs4);
            i29++;
            z9 = z12;
            zArr = zArr2;
            z11 = z13;
            abstractC6013pArr = abstractC6013pArr2;
            c6023zArr = c6023zArr2;
            c11 = 4;
            i12 = 8;
        }
        boolean[] zArr3 = zArr;
        C6023z[] c6023zArr3 = c6023zArr;
        boolean z14 = z9;
        boolean z15 = z11;
        int i33 = z15 ? 1 : 0;
        int iMax = i33;
        for (char c12 = c11; i33 < c12; c12 = 4) {
            iMax = Math.max(iMax, bArr[i33].length);
            i33++;
        }
        AbstractC6013p abstractC6013pMo13762m2 = c6023zArr3[z15 ? 1 : 0].f26937c[z15 ? 1 : 0].f26911a.mo13762m();
        int i34 = iMax - 1;
        AbstractC6013p abstractC6013pMo13805x = abstractC6013pMo13762m2;
        int i35 = z15 ? 1 : 0;
        while (i34 >= 0) {
            AbstractC6013p abstractC6013pMo13783a3 = abstractC6013pMo13762m2;
            for (int i36 = z15 ? 1 : 0; i36 < 4; i36++) {
                byte[] bArr2 = bArr[i36];
                byte b9 = i34 < bArr2.length ? bArr2[i34] : z15 ? 1 : 0;
                if (b9 != 0) {
                    int iAbs = Math.abs((int) b9);
                    C6023z c6023z2 = c6023zArr3[i36];
                    abstractC6013pMo13783a3 = abstractC6013pMo13783a3.mo13783a(((b9 < 0 ? z14 : z15 ? 1 : 0) == zArr3[i36] ? c6023z2.f26937c : c6023z2.f26938d)[iAbs >>> 1]);
                }
            }
            if (abstractC6013pMo13783a3 == abstractC6013pMo13762m2) {
                i35 = (i35 == true ? 1 : 0) + 1;
            } else {
                if (i35 > 0) {
                    abstractC6013pMo13805x = abstractC6013pMo13805x.mo13805x(i35 == true ? 1 : 0);
                    i35 = z15 ? 1 : 0;
                }
                abstractC6013pMo13805x = abstractC6013pMo13805x.mo13794z(abstractC6013pMo13783a3);
            }
            i34--;
        }
        if (i35 > 0) {
            abstractC6013pMo13805x = abstractC6013pMo13805x.mo13805x(i35 == true ? 1 : 0);
        }
        m13718o(abstractC6013pMo13805x);
        return abstractC6013pMo13805x;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC6013p m13712d(AbstractC6005h abstractC6005h, AbstractC6013p abstractC6013p) {
        if (abstractC6005h.m13766i(abstractC6013p.f26911a)) {
            return abstractC6005h.m13765g(abstractC6013p.m13810h(false));
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    /* JADX INFO: renamed from: e */
    public static void m13713e(AbstractC6013p abstractC6013p) {
        AbstractC6005h abstractC6005h = abstractC6013p.f26911a;
        if (abstractC6005h == null) {
            return;
        }
        BigInteger bigInteger = abstractC6005h.f26893d;
        abstractC6005h.m13769q(abstractC6013p, "bc_wnaf", new C4652l(Math.min(16, m13717n(bigInteger == null ? abstractC6005h.mo13761l() + 1 : bigInteger.bitLength(), 16, f26862b) + 3), 2));
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m13714h(int i11, BigInteger bigInteger) {
        if (i11 == 2) {
            if (bigInteger.signum() != 0) {
                BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
                int iBitLength = bigIntegerAdd.bitLength();
                int i12 = iBitLength - 1;
                byte[] bArr = new byte[i12];
                BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
                int i13 = 1;
                while (i13 < i12) {
                    if (bigIntegerXor.testBit(i13)) {
                        bArr[i13 - 1] = (byte) (bigInteger.testBit(i13) ? -1 : 1);
                        i13++;
                    }
                    i13++;
                }
                bArr[iBitLength - 2] = 1;
                return bArr;
            }
        } else {
            if (i11 < 2 || i11 > 8) {
                throw new IllegalArgumentException("'width' must be in the range [2, 8]");
            }
            if (bigInteger.signum() != 0) {
                int iBitLength2 = bigInteger.bitLength() + 1;
                byte[] bArr2 = new byte[iBitLength2];
                int i14 = 1 << i11;
                int i15 = i14 - 1;
                int i16 = i14 >>> 1;
                int i17 = 0;
                int i18 = 0;
                boolean z9 = false;
                while (i17 <= bigInteger.bitLength()) {
                    if (bigInteger.testBit(i17) == z9) {
                        i17++;
                    } else {
                        bigInteger = bigInteger.shiftRight(i17);
                        int iIntValue = bigInteger.intValue() & i15;
                        if (z9) {
                            iIntValue++;
                        }
                        z9 = (iIntValue & i16) != 0;
                        if (z9) {
                            iIntValue -= i14;
                        }
                        if (i18 > 0) {
                            i17--;
                        }
                        int i19 = i18 + i17;
                        bArr2[i19] = (byte) iIntValue;
                        i18 = i19 + 1;
                        i17 = i11;
                    }
                }
                if (iBitLength2 <= i18) {
                    return bArr2;
                }
                byte[] bArr3 = new byte[i18];
                System.arraycopy(bArr2, 0, bArr3, 0, i18);
                return bArr3;
            }
        }
        return f26863c;
    }

    /* JADX INFO: renamed from: i */
    public static int m13715i(AbstractC6005h abstractC6005h) {
        BigInteger bigInteger = abstractC6005h.f26893d;
        return bigInteger == null ? abstractC6005h.mo13761l() + 1 : bigInteger.bitLength();
    }

    /* JADX INFO: renamed from: l */
    public static int m13716l(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return 0;
        }
        return bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    /* JADX INFO: renamed from: n */
    public static int m13717n(int i11, int i12, int[] iArr) {
        int i13 = 0;
        while (i13 < iArr.length && i11 >= iArr[i13]) {
            i13++;
        }
        return Math.max(2, Math.min(i12, i13 + 2));
    }

    /* JADX INFO: renamed from: o */
    public static void m13718o(AbstractC6013p abstractC6013p) {
        if (!abstractC6013p.m13812k(false, false)) {
            throw new IllegalStateException("Invalid result");
        }
    }

    /* JADX INFO: renamed from: p */
    public static AbstractC6013p m13719p(AbstractC6013p[] abstractC6013pArr, AbstractC6013p[] abstractC6013pArr2, byte[] bArr, AbstractC6013p[] abstractC6013pArr3, AbstractC6013p[] abstractC6013pArr4, byte[] bArr2) {
        AbstractC6013p abstractC6013pMo13783a;
        int iMax = Math.max(bArr.length, bArr2.length);
        AbstractC6013p abstractC6013pMo13762m = abstractC6013pArr[0].f26911a.mo13762m();
        int i11 = iMax - 1;
        int i12 = 0;
        AbstractC6013p abstractC6013pMo13794z = abstractC6013pMo13762m;
        while (i11 >= 0) {
            byte b9 = i11 < bArr.length ? bArr[i11] : (byte) 0;
            byte b11 = i11 < bArr2.length ? bArr2[i11] : (byte) 0;
            if ((b9 | b11) == 0) {
                i12++;
            } else {
                if (b9 != 0) {
                    abstractC6013pMo13783a = abstractC6013pMo13762m.mo13783a((b9 < 0 ? abstractC6013pArr2 : abstractC6013pArr)[Math.abs((int) b9) >>> 1]);
                } else {
                    abstractC6013pMo13783a = abstractC6013pMo13762m;
                }
                if (b11 != 0) {
                    abstractC6013pMo13783a = abstractC6013pMo13783a.mo13783a((b11 < 0 ? abstractC6013pArr4 : abstractC6013pArr3)[Math.abs((int) b11) >>> 1]);
                }
                if (i12 > 0) {
                    abstractC6013pMo13794z = abstractC6013pMo13794z.mo13805x(i12);
                    i12 = 0;
                }
                abstractC6013pMo13794z = abstractC6013pMo13794z.mo13794z(abstractC6013pMo13783a);
            }
            i11--;
        }
        return i12 > 0 ? abstractC6013pMo13794z.mo13805x(i12) : abstractC6013pMo13794z;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m13720r(InterfaceC8495a interfaceC8495a) {
        return interfaceC8495a.mo17608a() == 1;
    }

    /* JADX INFO: renamed from: A */
    public abstract AbstractC6013p mo13721A(AbstractC6013p abstractC6013p, BigInteger bigInteger);

    /* JADX INFO: renamed from: B */
    public abstract AbstractC5996a0 mo13722B();

    /* JADX INFO: renamed from: E */
    public abstract AbstractC5996a0 mo13723E();

    /* JADX INFO: renamed from: F */
    public abstract AbstractC5996a0 mo13724F();

    /* JADX INFO: renamed from: G */
    public AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return mo13724F().mo13730a(abstractC5996a0.mo13744x(abstractC5996a1));
    }

    /* JADX INFO: renamed from: H */
    public AbstractC5996a0 mo13726H(int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this = this.mo13724F();
        }
        return this;
    }

    /* JADX INFO: renamed from: I */
    public abstract AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0);

    /* JADX INFO: renamed from: K */
    public boolean mo13728K() {
        return mo13729L().testBit(0);
    }

    /* JADX INFO: renamed from: L */
    public abstract BigInteger mo13729L();

    /* JADX INFO: renamed from: a */
    public abstract AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC5996a0 mo13731b();

    /* JADX INFO: renamed from: c */
    public int mo13732c() {
        return mo13729L().bitLength();
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0);

    /* JADX INFO: renamed from: g */
    public void mo13734g(int i11, byte[] bArr) {
        AbstractC1062b.m2604b(i11, mo13735j(), mo13729L(), bArr);
    }

    /* JADX INFO: renamed from: j */
    public int mo13735j() {
        return (mo13736k() + 7) / 8;
    }

    /* JADX INFO: renamed from: k */
    public abstract int mo13736k();

    /* JADX INFO: renamed from: m */
    public abstract int mo13737m();

    /* JADX INFO: renamed from: q */
    public abstract AbstractC5996a0 mo13738q();

    /* JADX INFO: renamed from: s */
    public boolean mo13739s() {
        return mo13732c() == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo13740t() {
        return mo13729L().signum() == 0;
    }

    public String toString() {
        switch (this.f26866a) {
            case 4:
                return mo13729L().toString(16);
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract AbstractC6013p mo13741u(int i11);

    /* JADX INFO: renamed from: v */
    public abstract AbstractC6013p mo13742v(int i11);

    /* JADX INFO: renamed from: w */
    public AbstractC6013p m13743w(AbstractC6013p abstractC6013p, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || abstractC6013p.m13813l()) {
            return abstractC6013p.f26911a.mo13762m();
        }
        AbstractC6013p abstractC6013pMo13721A = mo13721A(abstractC6013p, bigInteger.abs());
        if (iSignum <= 0) {
            abstractC6013pMo13721A = abstractC6013pMo13721A.mo13787o();
        }
        m13718o(abstractC6013pMo13721A);
        return abstractC6013pMo13721A;
    }

    /* JADX INFO: renamed from: x */
    public abstract AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0);

    /* JADX INFO: renamed from: y */
    public AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13744x(abstractC5996a0).mo13727I(abstractC5996a1.mo13744x(abstractC5996a2));
    }

    /* JADX INFO: renamed from: z */
    public AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13744x(abstractC5996a0).mo13730a(abstractC5996a1.mo13744x(abstractC5996a2));
    }
}
