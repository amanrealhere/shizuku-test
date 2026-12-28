package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import java.util.Random;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11877s7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C7116p extends AbstractC6007j {

    /* JADX INFO: renamed from: s */
    public static final BigInteger f30349s = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));

    /* JADX INFO: renamed from: f */
    public final int[] f30350f;

    public C7116p(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f30349s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        int[] iArrM21237i = AbstractC11877s7.m21237i(bigInteger);
        if (iArrM21237i[6] == -1) {
            int[] iArr = AbstractC7088b.f30284s;
            if (AbstractC11877s7.m21239k(iArrM21237i, iArr)) {
                long j11 = (((long) iArrM21237i[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArrM21237i[0] = (int) j11;
                long j12 = ((((long) iArrM21237i[1]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j11 >> 32);
                iArrM21237i[1] = (int) j12;
                long j13 = ((((long) iArrM21237i[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j12 >> 32);
                iArrM21237i[2] = (int) j13;
                long j14 = ((((long) iArrM21237i[3]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j13 >> 32);
                iArrM21237i[3] = (int) j14;
                long j15 = ((((long) iArrM21237i[4]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j14 >> 32);
                iArrM21237i[4] = (int) j15;
                long j16 = ((((long) iArrM21237i[5]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j15 >> 32);
                iArrM21237i[5] = (int) j16;
                iArrM21237i[6] = (int) (((((long) iArrM21237i[6]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j16 >> 32));
            }
        }
        this.f30350f = iArrM21237i;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[7];
        AbstractC7088b.m15453v0(this.f30350f, iArr);
        return new C7116p(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int i11;
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = AbstractC7088b.f30284s;
        int[] iArr4 = this.f30350f;
        if (AbstractC11877s7.m21241m(iArr4) || AbstractC11877s7.m21240l(iArr4)) {
            return this;
        }
        int[] iArr5 = new int[7];
        AbstractC7088b.m15453v0(iArr4, iArr5);
        Random random = new Random();
        int[] iArr6 = new int[7];
        int i12 = iArr3[6];
        int i13 = i12 | (i12 >>> 1);
        int i14 = i13 | (i13 >>> 2);
        int i15 = i14 | (i14 >>> 4);
        int i16 = i15 | (i15 >>> 8);
        int i17 = (i16 >>> 16) | i16;
        do {
            i11 = 0;
            for (int i18 = 0; i18 != 7; i18++) {
                iArr6[i18] = random.nextInt();
            }
            iArr6[6] = iArr6[6] & i17;
        } while (AbstractC11949y7.m21350o(7, iArr6, iArr3));
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = new int[7];
        AbstractC11877s7.m21234f(iArr4, iArr8);
        for (int i19 = 0; i19 < 7; i19++) {
            AbstractC11877s7.m21234f(iArr8, iArr9);
            int i21 = 1 << i19;
            int[] iArr10 = new int[14];
            do {
                AbstractC11877s7.m21244p(iArr8, iArr10);
                AbstractC7088b.m15350K0(iArr10, iArr8);
                i21--;
            } while (i21 > 0);
            AbstractC7088b.m15432o0(iArr8, iArr9, iArr8);
        }
        int[] iArr11 = new int[14];
        AbstractC11877s7.m21244p(iArr8, iArr11);
        AbstractC7088b.m15350K0(iArr11, iArr8);
        int i22 = 95;
        while (true) {
            i22--;
            if (i22 <= 0) {
                break;
            }
            AbstractC11877s7.m21244p(iArr8, iArr11);
            AbstractC7088b.m15350K0(iArr11, iArr8);
        }
        if (!AbstractC11877s7.m21240l(iArr8)) {
            return null;
        }
        loop5: while (true) {
            int[] iArr12 = new int[7];
            AbstractC11877s7.m21234f(iArr6, iArr12);
            int[] iArr13 = new int[7];
            iArr13[i11] = 1;
            int[] iArr14 = new int[7];
            AbstractC11877s7.m21234f(iArr5, iArr14);
            int[] iArr15 = new int[7];
            int[] iArr16 = new int[7];
            for (int i23 = i11; i23 < 7; i23++) {
                AbstractC11877s7.m21234f(iArr12, iArr15);
                AbstractC11877s7.m21234f(iArr13, iArr16);
                int i24 = 1 << i23;
                while (true) {
                    i24--;
                    if (i24 >= 0) {
                        AbstractC7088b.m15432o0(iArr13, iArr12, iArr13);
                        AbstractC7088b.m15372R1(iArr13, iArr13);
                        AbstractC7088b.m15427m1(iArr12, iArr7);
                        AbstractC7088b.m15395c(iArr14, iArr7, iArr12);
                        AbstractC7088b.m15432o0(iArr14, iArr7, iArr14);
                        AbstractC7088b.m15386Y0(AbstractC11949y7.m21360y(7, iArr14), iArr14);
                    }
                }
                AbstractC7088b.m15432o0(iArr13, iArr16, iArr7);
                AbstractC7088b.m15432o0(iArr7, iArr5, iArr7);
                AbstractC7088b.m15432o0(iArr12, iArr15, iArr14);
                AbstractC7088b.m15395c(iArr14, iArr7, iArr14);
                AbstractC7088b.m15432o0(iArr12, iArr16, iArr7);
                AbstractC11877s7.m21234f(iArr14, iArr12);
                AbstractC7088b.m15432o0(iArr13, iArr15, iArr13);
                AbstractC7088b.m15395c(iArr13, iArr7, iArr13);
                AbstractC7088b.m15427m1(iArr13, iArr14);
                AbstractC7088b.m15432o0(iArr14, iArr5, iArr14);
            }
            iArr = new int[7];
            iArr2 = new int[7];
            for (int i25 = 1; i25 < 96; i25++) {
                AbstractC11877s7.m21234f(iArr12, iArr);
                AbstractC11877s7.m21234f(iArr13, iArr2);
                AbstractC7088b.m15432o0(iArr13, iArr12, iArr13);
                AbstractC7088b.m15372R1(iArr13, iArr13);
                AbstractC7088b.m15427m1(iArr12, iArr7);
                AbstractC7088b.m15395c(iArr14, iArr7, iArr12);
                AbstractC7088b.m15432o0(iArr14, iArr7, iArr14);
                AbstractC7088b.m15386Y0(AbstractC11949y7.m21360y(7, iArr14), iArr14);
                if (AbstractC11877s7.m21241m(iArr12)) {
                    break loop5;
                }
            }
            if (AbstractC11949y7.m21351p(7, iArr6, iArr6) != 0 || (iArr6[6] == -1 && AbstractC11877s7.m21239k(iArr6, iArr3))) {
                AbstractC7088b.m15437q(iArr6);
            }
            i11 = 0;
        }
        AbstractC11829o7.m21133b(iArr3, iArr2, iArr7);
        AbstractC7088b.m15432o0(iArr7, iArr, iArr7);
        AbstractC7088b.m15427m1(iArr7, iArr6);
        if (AbstractC11877s7.m21236h(iArr4, iArr6)) {
            return new C7116p(iArr7);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[7];
        AbstractC7088b.m15427m1(this.f30350f, iArr);
        return new C7116p(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[7];
        AbstractC7088b.m15357M1(this.f30350f, ((C7116p) abstractC5996a0).f30350f, iArr);
        return new C7116p(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11877s7.m21238j(this.f30350f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11877s7.m21247s(this.f30350f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[7];
        AbstractC7088b.m15395c(this.f30350f, ((C7116p) abstractC5996a0).f30350f, iArr);
        return new C7116p(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[7];
        if (AbstractC11949y7.m21351p(7, this.f30350f, iArr) != 0 || (iArr[6] == -1 && AbstractC11877s7.m21239k(iArr, AbstractC7088b.f30284s))) {
            AbstractC7088b.m15437q(iArr);
        }
        return new C7116p(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7116p) {
            return AbstractC11877s7.m21236h(this.f30350f, ((C7116p) obj).f30350f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[7];
        AbstractC11829o7.m21133b(AbstractC7088b.f30284s, ((C7116p) abstractC5996a0).f30350f, iArr);
        AbstractC7088b.m15432o0(iArr, this.f30350f, iArr);
        return new C7116p(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: g */
    public final void mo13734g(int i11, byte[] bArr) {
        for (int i12 = 6; i12 >= 0; i12--) {
            AbstractC1064d.m2615C(this.f30350f[i12], ((6 - i12) << 2) + i11, bArr);
        }
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(7, this.f30350f) ^ f30349s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: j */
    public final int mo13735j() {
        return 28;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 224;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[7];
        AbstractC11829o7.m21133b(AbstractC7088b.f30284s, this.f30350f, iArr);
        return new C7116p(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11877s7.m21240l(this.f30350f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11877s7.m21241m(this.f30350f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[7];
        AbstractC7088b.m15432o0(this.f30350f, ((C7116p) abstractC5996a0).f30350f, iArr);
        return new C7116p(iArr);
    }

    public C7116p(int[] iArr) {
        super(4);
        this.f30350f = iArr;
    }
}
