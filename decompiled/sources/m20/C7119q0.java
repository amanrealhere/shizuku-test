package m20;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6006i;
import java.math.BigInteger;
import p545x9.AbstractC11817n7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7119q0 extends AbstractC6006i {

    /* JADX INFO: renamed from: f */
    public final long[] f30356f;

    public C7119q0(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f30356f = AbstractC11949y7.m21348m(283, bigInteger);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        return this;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        long[] jArr = new long[5];
        long[] jArr2 = this.f30356f;
        long jM21122e = AbstractC11817n7.m21122e(jArr2[0]);
        long jM21122e2 = AbstractC11817n7.m21122e(jArr2[1]);
        long j11 = (jM21122e & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e2 << 32);
        long jM21122e3 = AbstractC11817n7.m21122e(jArr2[2]);
        long jM21122e4 = AbstractC11817n7.m21122e(jArr2[3]);
        long j12 = (jM21122e3 & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e4 << 32);
        long jM21122e5 = AbstractC11817n7.m21122e(jArr2[4]);
        long j13 = SeslTokenColorPrimitives.basic_token_gray_white & jM21122e5;
        AbstractC7088b.m15408g0(new long[]{(jM21122e >>> 32) | (jM21122e2 & (-4294967296L)), (jM21122e3 >>> 32) | (jM21122e4 & (-4294967296L)), jM21122e5 >>> 32, 0, 0}, AbstractC7088b.f30264G, jArr);
        jArr[0] = jArr[0] ^ j11;
        jArr[1] = jArr[1] ^ j12;
        jArr[2] = jArr[2] ^ j13;
        return new C7119q0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        long[] jArr = new long[5];
        AbstractC7088b.m15400d1(this.f30356f, jArr);
        return new C7119q0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        long[] jArr = ((C7119q0) abstractC5996a0).f30356f;
        long[] jArr2 = ((C7119q0) abstractC5996a1).f30356f;
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        AbstractC7088b.m15377U(this.f30356f, jArr4);
        AbstractC7088b.m15413i(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[10];
        AbstractC7088b.m15322B(jArr, jArr2, jArr5);
        AbstractC7088b.m15413i(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[5];
        AbstractC7088b.m15329D0(jArr3, jArr6);
        return new C7119q0(jArr6);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: H */
    public final AbstractC5996a0 mo13726H(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArr = new long[5];
        AbstractC7088b.m15454v1(i11, this.f30356f, jArr);
        return new C7119q0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return (this.f30356f[0] & 1) != 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        byte[] bArr = new byte[40];
        for (int i11 = 0; i11 < 5; i11++) {
            long j11 = this.f30356f[i11];
            if (j11 != 0) {
                AbstractC1064d.m2629Q(j11, (4 - i11) << 3, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: M */
    public final AbstractC5996a0 mo13771M() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f30356f;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4]};
        for (int i11 = 1; i11 < 283; i11 += 2) {
            AbstractC7088b.m15377U(jArr3, jArr);
            AbstractC7088b.m15329D0(jArr, jArr3);
            AbstractC7088b.m15377U(jArr3, jArr);
            AbstractC7088b.m15329D0(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
            jArr3[3] = jArr3[3] ^ jArr2[3];
            jArr3[4] = jArr3[4] ^ jArr2[4];
        }
        return new C7119q0(jArr3);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: N */
    public final boolean mo13772N() {
        return true;
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: O */
    public final int mo13773O() {
        long[] jArr = this.f30356f;
        return ((int) (jArr[0] ^ (jArr[4] >>> 15))) & 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = ((C7119q0) abstractC5996a0).f30356f;
        long[] jArr2 = this.f30356f;
        return new C7119q0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3], jArr[4] ^ jArr2[4]});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        long[] jArr = this.f30356f;
        return new C7119q0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3], jArr[4]});
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7119q0)) {
            return false;
        }
        long[] jArr = ((C7119q0) obj).f30356f;
        for (int i11 = 4; i11 >= 0; i11--) {
            if (this.f30356f[i11] != jArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        return mo13744x(abstractC5996a0.mo13738q());
    }

    public final int hashCode() {
        return AbstractC1064d.m2665z(this.f30356f, 5) ^ 2831275;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 283;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        long[] jArr = new long[5];
        for (int i11 = 0; i11 < 5; i11++) {
            long[] jArr2 = this.f30356f;
            if (jArr2[i11] != 0) {
                long[] jArr3 = new long[5];
                long[] jArr4 = new long[5];
                AbstractC7088b.m15400d1(jArr2, jArr3);
                AbstractC7088b.m15408g0(jArr3, jArr2, jArr3);
                AbstractC7088b.m15454v1(2, jArr3, jArr4);
                AbstractC7088b.m15408g0(jArr4, jArr3, jArr4);
                AbstractC7088b.m15454v1(4, jArr4, jArr3);
                AbstractC7088b.m15408g0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15454v1(8, jArr3, jArr4);
                AbstractC7088b.m15408g0(jArr4, jArr3, jArr4);
                AbstractC7088b.m15400d1(jArr4, jArr4);
                AbstractC7088b.m15408g0(jArr4, jArr2, jArr4);
                AbstractC7088b.m15454v1(17, jArr4, jArr3);
                AbstractC7088b.m15408g0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15400d1(jArr3, jArr3);
                AbstractC7088b.m15408g0(jArr3, jArr2, jArr3);
                AbstractC7088b.m15454v1(35, jArr3, jArr4);
                AbstractC7088b.m15408g0(jArr4, jArr3, jArr4);
                AbstractC7088b.m15454v1(70, jArr4, jArr3);
                AbstractC7088b.m15408g0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15400d1(jArr3, jArr3);
                AbstractC7088b.m15408g0(jArr3, jArr2, jArr3);
                AbstractC7088b.m15454v1(141, jArr3, jArr4);
                AbstractC7088b.m15408g0(jArr4, jArr3, jArr4);
                AbstractC7088b.m15400d1(jArr4, jArr);
                return new C7119q0(jArr);
            }
        }
        throw new IllegalStateException();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        long[] jArr = this.f30356f;
        if (jArr[0] == 1) {
            for (int i11 = 1; i11 < 5; i11++) {
                if (jArr[i11] == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        for (int i11 = 0; i11 < 5; i11++) {
            if (this.f30356f[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = new long[5];
        AbstractC7088b.m15408g0(this.f30356f, ((C7119q0) abstractC5996a0).f30356f, jArr);
        return new C7119q0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13746z(abstractC5996a0, abstractC5996a1, abstractC5996a2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        long[] jArr = ((C7119q0) abstractC5996a0).f30356f;
        long[] jArr2 = ((C7119q0) abstractC5996a1).f30356f;
        long[] jArr3 = ((C7119q0) abstractC5996a2).f30356f;
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[10];
        AbstractC7088b.m15322B(this.f30356f, jArr, jArr5);
        AbstractC7088b.m15413i(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[10];
        AbstractC7088b.m15322B(jArr2, jArr3, jArr6);
        AbstractC7088b.m15413i(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[5];
        AbstractC7088b.m15329D0(jArr4, jArr7);
        return new C7119q0(jArr7);
    }

    public C7119q0(long[] jArr) {
        super(4);
        this.f30356f = jArr;
    }
}
