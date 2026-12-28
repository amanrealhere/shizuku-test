package m20;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6006i;
import java.math.BigInteger;
import p545x9.AbstractC11817n7;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7109l0 extends AbstractC6006i {

    /* JADX INFO: renamed from: f */
    public final long[] f30334f;

    public C7109l0(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            throw new IllegalArgumentException("x value invalid for SecT233FieldElement");
        }
        this.f30334f = AbstractC11949y7.m21348m(233, bigInteger);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        return this;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f30334f;
        long jM21122e = AbstractC11817n7.m21122e(jArr2[0]);
        long jM21122e2 = AbstractC11817n7.m21122e(jArr2[1]);
        long j11 = (jM21122e & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e2 << 32);
        long j12 = (jM21122e >>> 32) | (jM21122e2 & (-4294967296L));
        long jM21122e3 = AbstractC11817n7.m21122e(jArr2[2]);
        int i11 = 3;
        long jM21122e4 = AbstractC11817n7.m21122e(jArr2[3]);
        long j13 = (SeslTokenColorPrimitives.basic_token_gray_white & jM21122e3) | (jM21122e4 << 32);
        long j14 = (jM21122e3 >>> 32) | (jM21122e4 & (-4294967296L));
        long j15 = j14 >>> 27;
        long j16 = j14 ^ ((j12 >>> 27) | (j14 << 37));
        long j17 = j12 ^ (j12 << 37);
        long[] jArr3 = new long[8];
        int[] iArr = {32, 117, 191};
        int i12 = 0;
        while (i12 < i11) {
            int i13 = iArr[i12];
            int i14 = i13 >>> 6;
            int i15 = i13 & 63;
            jArr3[i14] = jArr3[i14] ^ (j17 << i15);
            int i16 = i14 + 1;
            int i17 = i11;
            int i18 = -i15;
            jArr3[i16] = jArr3[i16] ^ ((j16 << i15) | (j17 >>> i18));
            int i19 = i14 + 2;
            jArr3[i19] = jArr3[i19] ^ ((j15 << i15) | (j16 >>> i18));
            int i21 = i14 + 3;
            jArr3[i21] = jArr3[i21] ^ (j15 >>> i18);
            i12++;
            i11 = i17;
        }
        AbstractC7088b.m15353L0(jArr3, jArr);
        jArr[0] = jArr[0] ^ j11;
        jArr[1] = jArr[1] ^ j13;
        return new C7109l0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        long[] jArr = new long[4];
        AbstractC7088b.m15412h1(this.f30334f, jArr);
        return new C7109l0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        long[] jArr = ((C7109l0) abstractC5996a0).f30334f;
        long[] jArr2 = ((C7109l0) abstractC5996a1).f30334f;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        AbstractC11817n7.m21120c(4, this.f30334f, jArr4);
        AbstractC7088b.m15425m(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC7088b.m15334F(jArr, jArr2, jArr5);
        AbstractC7088b.m15425m(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        AbstractC7088b.m15353L0(jArr3, jArr6);
        return new C7109l0(jArr6);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: H */
    public final AbstractC5996a0 mo13726H(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        AbstractC7088b.m15327C1(i11, this.f30334f, jArr);
        return new C7109l0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return (this.f30334f[0] & 1) != 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11889t7.m21287y(this.f30334f);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: M */
    public final AbstractC5996a0 mo13771M() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f30334f;
        AbstractC11889t7.m21269g(jArr3, jArr);
        for (int i11 = 1; i11 < 233; i11 += 2) {
            AbstractC11817n7.m21120c(4, jArr, jArr2);
            AbstractC7088b.m15353L0(jArr2, jArr);
            AbstractC11817n7.m21120c(4, jArr, jArr2);
            AbstractC7088b.m15353L0(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new C7109l0(jArr);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: N */
    public final boolean mo13772N() {
        return true;
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: O */
    public final int mo13773O() {
        long[] jArr = this.f30334f;
        return ((int) (jArr[0] ^ (jArr[2] >>> 31))) & 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = ((C7109l0) abstractC5996a0).f30334f;
        long[] jArr2 = this.f30334f;
        return new C7109l0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        long[] jArr = this.f30334f;
        return new C7109l0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7109l0) {
            return AbstractC11889t7.m21272j(this.f30334f, ((C7109l0) obj).f30334f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        return mo13744x(abstractC5996a0.mo13738q());
    }

    public final int hashCode() {
        return AbstractC1064d.m2665z(this.f30334f, 4) ^ 2330074;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 233;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f30334f;
        if (AbstractC11889t7.m21279q(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        AbstractC7088b.m15412h1(jArr2, jArr3);
        AbstractC7088b.m15435p0(jArr3, jArr2, jArr3);
        AbstractC7088b.m15412h1(jArr3, jArr3);
        AbstractC7088b.m15435p0(jArr3, jArr2, jArr3);
        AbstractC7088b.m15327C1(3, jArr3, jArr4);
        AbstractC7088b.m15435p0(jArr4, jArr3, jArr4);
        AbstractC7088b.m15412h1(jArr4, jArr4);
        AbstractC7088b.m15435p0(jArr4, jArr2, jArr4);
        AbstractC7088b.m15327C1(7, jArr4, jArr3);
        AbstractC7088b.m15435p0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15327C1(14, jArr3, jArr4);
        AbstractC7088b.m15435p0(jArr4, jArr3, jArr4);
        AbstractC7088b.m15412h1(jArr4, jArr4);
        AbstractC7088b.m15435p0(jArr4, jArr2, jArr4);
        AbstractC7088b.m15327C1(29, jArr4, jArr3);
        AbstractC7088b.m15435p0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15327C1(58, jArr3, jArr4);
        AbstractC7088b.m15435p0(jArr4, jArr3, jArr4);
        AbstractC7088b.m15327C1(116, jArr4, jArr3);
        AbstractC7088b.m15435p0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15412h1(jArr3, jArr);
        return new C7109l0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11889t7.m21277o(this.f30334f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11889t7.m21279q(this.f30334f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = new long[4];
        AbstractC7088b.m15435p0(this.f30334f, ((C7109l0) abstractC5996a0).f30334f, jArr);
        return new C7109l0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13746z(abstractC5996a0, abstractC5996a1, abstractC5996a2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        long[] jArr = ((C7109l0) abstractC5996a0).f30334f;
        long[] jArr2 = ((C7109l0) abstractC5996a1).f30334f;
        long[] jArr3 = ((C7109l0) abstractC5996a2).f30334f;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        AbstractC7088b.m15334F(this.f30334f, jArr, jArr5);
        AbstractC7088b.m15425m(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC7088b.m15334F(jArr2, jArr3, jArr6);
        AbstractC7088b.m15425m(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        AbstractC7088b.m15353L0(jArr4, jArr7);
        return new C7109l0(jArr7);
    }

    public C7109l0(long[] jArr) {
        super(4);
        this.f30334f = jArr;
    }
}
