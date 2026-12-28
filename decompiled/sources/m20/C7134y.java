package m20;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6006i;
import java.math.BigInteger;
import p545x9.AbstractC11817n7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C7134y extends AbstractC6006i {

    /* JADX INFO: renamed from: f */
    public final long[] f30388f;

    public C7134y(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f30388f = AbstractC11949y7.m21348m(113, bigInteger);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        return this;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        long[] jArr = this.f30388f;
        long jM21122e = AbstractC11817n7.m21122e(jArr[0]);
        long jM21122e2 = AbstractC11817n7.m21122e(jArr[1]);
        long j11 = (SeslTokenColorPrimitives.basic_token_gray_white & jM21122e) | (jM21122e2 << 32);
        long j12 = (jM21122e >>> 32) | (jM21122e2 & (-4294967296L));
        return new C7134y(new long[]{((j12 << 57) ^ j11) ^ (j12 << 5), (j12 >>> 59) ^ (j12 >>> 7)});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        long[] jArr = new long[2];
        long[] jArr2 = new long[4];
        AbstractC11817n7.m21120c(2, this.f30388f, jArr2);
        AbstractC7088b.m15341H0(jArr2, jArr);
        return new C7134y(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        long[] jArr = ((C7134y) abstractC5996a0).f30388f;
        long[] jArr2 = ((C7134y) abstractC5996a1).f30388f;
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        AbstractC11817n7.m21120c(2, this.f30388f, jArr4);
        AbstractC7088b.m15419k(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC7088b.m15328D(jArr, jArr2, jArr5);
        AbstractC7088b.m15419k(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[2];
        AbstractC7088b.m15341H0(jArr3, jArr6);
        return new C7134y(jArr6);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: H */
    public final AbstractC5996a0 mo13726H(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArr = new long[2];
        AbstractC7088b.m15466z1(i11, this.f30388f, jArr);
        return new C7134y(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return (this.f30388f[0] & 1) != 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        byte[] bArr = new byte[16];
        for (int i11 = 0; i11 < 2; i11++) {
            long j11 = this.f30388f[i11];
            if (j11 != 0) {
                AbstractC1064d.m2629Q(j11, (1 - i11) << 3, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: M */
    public final AbstractC5996a0 mo13771M() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f30388f;
        long[] jArr3 = {jArr2[0], jArr2[1]};
        for (int i11 = 1; i11 < 113; i11 += 2) {
            AbstractC11817n7.m21120c(2, jArr3, jArr);
            AbstractC7088b.m15341H0(jArr, jArr3);
            AbstractC11817n7.m21120c(2, jArr3, jArr);
            AbstractC7088b.m15341H0(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
        }
        return new C7134y(jArr3);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: O */
    public final int mo13773O() {
        return ((int) this.f30388f[0]) & 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = ((C7134y) abstractC5996a0).f30388f;
        long[] jArr2 = this.f30388f;
        return new C7134y(new long[]{jArr2[0] ^ jArr[0], jArr[1] ^ jArr2[1]});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        long[] jArr = this.f30388f;
        return new C7134y(new long[]{jArr[0] ^ 1, jArr[1]});
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7134y)) {
            return false;
        }
        long[] jArr = ((C7134y) obj).f30388f;
        for (int i11 = 1; i11 >= 0; i11--) {
            if (this.f30388f[i11] != jArr[i11]) {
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
        return AbstractC1064d.m2665z(this.f30388f, 2) ^ 113009;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 113;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        long[] jArr = new long[2];
        for (int i11 = 0; i11 < 2; i11++) {
            long[] jArr2 = this.f30388f;
            if (jArr2[i11] != 0) {
                long[] jArr3 = new long[2];
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[4];
                AbstractC11817n7.m21120c(2, jArr2, jArr5);
                AbstractC7088b.m15341H0(jArr5, jArr3);
                AbstractC7088b.m15423l0(jArr3, jArr2, jArr3);
                long[] jArr6 = new long[4];
                AbstractC11817n7.m21120c(2, jArr3, jArr6);
                AbstractC7088b.m15341H0(jArr6, jArr3);
                AbstractC7088b.m15423l0(jArr3, jArr2, jArr3);
                AbstractC7088b.m15466z1(3, jArr3, jArr4);
                AbstractC7088b.m15423l0(jArr4, jArr3, jArr4);
                long[] jArr7 = new long[4];
                AbstractC11817n7.m21120c(2, jArr4, jArr7);
                AbstractC7088b.m15341H0(jArr7, jArr4);
                AbstractC7088b.m15423l0(jArr4, jArr2, jArr4);
                AbstractC7088b.m15466z1(7, jArr4, jArr3);
                AbstractC7088b.m15423l0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15466z1(14, jArr3, jArr4);
                AbstractC7088b.m15423l0(jArr4, jArr3, jArr4);
                AbstractC7088b.m15466z1(28, jArr4, jArr3);
                AbstractC7088b.m15423l0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15466z1(56, jArr3, jArr4);
                AbstractC7088b.m15423l0(jArr4, jArr3, jArr4);
                long[] jArr8 = new long[4];
                AbstractC11817n7.m21120c(2, jArr4, jArr8);
                AbstractC7088b.m15341H0(jArr8, jArr);
                return new C7134y(jArr);
            }
        }
        throw new IllegalStateException();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        long[] jArr = this.f30388f;
        return jArr[0] == 1 && jArr[1] == 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        for (int i11 = 0; i11 < 2; i11++) {
            if (this.f30388f[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = new long[2];
        AbstractC7088b.m15423l0(this.f30388f, ((C7134y) abstractC5996a0).f30388f, jArr);
        return new C7134y(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13746z(abstractC5996a0, abstractC5996a1, abstractC5996a2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        long[] jArr = ((C7134y) abstractC5996a0).f30388f;
        long[] jArr2 = ((C7134y) abstractC5996a1).f30388f;
        long[] jArr3 = ((C7134y) abstractC5996a2).f30388f;
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[8];
        AbstractC7088b.m15328D(this.f30388f, jArr, jArr5);
        AbstractC7088b.m15419k(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC7088b.m15328D(jArr2, jArr3, jArr6);
        AbstractC7088b.m15419k(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[2];
        AbstractC7088b.m15341H0(jArr4, jArr7);
        return new C7134y(jArr7);
    }

    public C7134y(long[] jArr) {
        super(4);
        this.f30388f = jArr;
    }
}
