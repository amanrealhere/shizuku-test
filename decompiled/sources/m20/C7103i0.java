package m20;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6006i;
import java.math.BigInteger;
import p545x9.AbstractC11817n7;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7103i0 extends AbstractC6006i {

    /* JADX INFO: renamed from: f */
    public final long[] f30322f;

    public C7103i0(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f30322f = AbstractC11949y7.m21348m(193, bigInteger);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        return this;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        long[] jArr = this.f30322f;
        long jM21122e = AbstractC11817n7.m21122e(jArr[0]);
        long jM21122e2 = AbstractC11817n7.m21122e(jArr[1]);
        long j11 = (jM21122e & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e2 << 32);
        long j12 = (jM21122e >>> 32) | (jM21122e2 & (-4294967296L));
        long jM21122e3 = AbstractC11817n7.m21122e(jArr[2]);
        long j13 = jM21122e3 >>> 32;
        return new C7103i0(new long[]{j11 ^ (j12 << 8), ((((jM21122e3 & SeslTokenColorPrimitives.basic_token_gray_white) ^ (jArr[3] << 32)) ^ (j13 << 8)) ^ (j12 >>> 56)) ^ (j12 << 33), (j12 >>> 31) ^ (j13 << 33), jM21122e3 >>> 63});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        AbstractC7088b.m15381W(this.f30322f, jArr2);
        AbstractC7088b.m15347J0(jArr2, jArr);
        return new C7103i0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        long[] jArr = ((C7103i0) abstractC5996a0).f30322f;
        long[] jArr2 = ((C7103i0) abstractC5996a1).f30322f;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        AbstractC7088b.m15381W(this.f30322f, jArr4);
        AbstractC7088b.m15422l(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC7088b.m15331E(jArr, jArr2, jArr5);
        AbstractC7088b.m15422l(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        AbstractC7088b.m15347J0(jArr3, jArr6);
        return new C7103i0(jArr6);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: H */
    public final AbstractC5996a0 mo13726H(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        AbstractC7088b.m15324B1(i11, this.f30322f, jArr);
        return new C7103i0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return (this.f30322f[0] & 1) != 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11889t7.m21287y(this.f30322f);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: M */
    public final AbstractC5996a0 mo13771M() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f30322f;
        AbstractC11889t7.m21269g(jArr3, jArr);
        for (int i11 = 1; i11 < 193; i11 += 2) {
            AbstractC7088b.m15381W(jArr, jArr2);
            AbstractC7088b.m15347J0(jArr2, jArr);
            AbstractC7088b.m15381W(jArr, jArr2);
            AbstractC7088b.m15347J0(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new C7103i0(jArr);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: N */
    public final boolean mo13772N() {
        return true;
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: O */
    public final int mo13773O() {
        return ((int) this.f30322f[0]) & 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = ((C7103i0) abstractC5996a0).f30322f;
        long[] jArr2 = this.f30322f;
        return new C7103i0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        long[] jArr = this.f30322f;
        return new C7103i0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7103i0) {
            return AbstractC11889t7.m21272j(this.f30322f, ((C7103i0) obj).f30322f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        return mo13744x(abstractC5996a0.mo13738q());
    }

    public final int hashCode() {
        return AbstractC1064d.m2665z(this.f30322f, 4) ^ 1930015;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 193;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f30322f;
        if (AbstractC11889t7.m21279q(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[8];
        AbstractC7088b.m15381W(jArr2, jArr5);
        AbstractC7088b.m15347J0(jArr5, jArr3);
        AbstractC7088b.m15324B1(1, jArr3, jArr4);
        AbstractC7088b.m15429n0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15324B1(1, jArr4, jArr4);
        AbstractC7088b.m15429n0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15324B1(3, jArr3, jArr4);
        AbstractC7088b.m15429n0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15324B1(6, jArr3, jArr4);
        AbstractC7088b.m15429n0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15324B1(12, jArr3, jArr4);
        AbstractC7088b.m15429n0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15324B1(24, jArr3, jArr4);
        AbstractC7088b.m15429n0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15324B1(48, jArr3, jArr4);
        AbstractC7088b.m15429n0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15324B1(96, jArr3, jArr4);
        AbstractC7088b.m15429n0(jArr3, jArr4, jArr);
        return new C7103i0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11889t7.m21277o(this.f30322f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11889t7.m21279q(this.f30322f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = new long[4];
        AbstractC7088b.m15429n0(this.f30322f, ((C7103i0) abstractC5996a0).f30322f, jArr);
        return new C7103i0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13746z(abstractC5996a0, abstractC5996a1, abstractC5996a2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        long[] jArr = ((C7103i0) abstractC5996a0).f30322f;
        long[] jArr2 = ((C7103i0) abstractC5996a1).f30322f;
        long[] jArr3 = ((C7103i0) abstractC5996a2).f30322f;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        AbstractC7088b.m15331E(this.f30322f, jArr, jArr5);
        AbstractC7088b.m15422l(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC7088b.m15331E(jArr2, jArr3, jArr6);
        AbstractC7088b.m15422l(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        AbstractC7088b.m15347J0(jArr4, jArr7);
        return new C7103i0(jArr7);
    }

    public C7103i0(long[] jArr) {
        super(4);
        this.f30322f = jArr;
    }
}
