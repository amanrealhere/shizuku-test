package m20;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6006i;
import java.math.BigInteger;
import p545x9.AbstractC11817n7;
import p545x9.AbstractC11937x7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7131w0 extends AbstractC6006i {

    /* JADX INFO: renamed from: f */
    public long[] f30381f;

    public C7131w0(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f30381f = AbstractC11949y7.m21348m(571, bigInteger);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        return this;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f30381f;
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            int i13 = i11 + 1;
            long jM21122e = AbstractC11817n7.m21122e(jArr2[i11]);
            i11 += 2;
            long jM21122e2 = AbstractC11817n7.m21122e(jArr2[i13]);
            jArr3[i12] = (SeslTokenColorPrimitives.basic_token_gray_white & jM21122e) | (jM21122e2 << 32);
            jArr4[i12] = (jM21122e >>> 32) | ((-4294967296L) & jM21122e2);
        }
        long jM21122e3 = AbstractC11817n7.m21122e(jArr2[i11]);
        jArr3[4] = SeslTokenColorPrimitives.basic_token_gray_white & jM21122e3;
        jArr4[4] = jM21122e3 >>> 32;
        AbstractC7088b.m15417j0(jArr4, AbstractC7088b.f30265H, jArr);
        AbstractC7088b.m15392b(jArr, jArr3, jArr);
        return new C7131w0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        long[] jArr = new long[9];
        AbstractC7088b.m15406f1(this.f30381f, jArr);
        return new C7131w0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        long[] jArr = this.f30381f;
        long[] jArr2 = ((C7131w0) abstractC5996a0).f30381f;
        long[] jArr3 = ((C7131w0) abstractC5996a1).f30381f;
        long[] jArr4 = new long[18];
        long[] jArr5 = new long[18];
        AbstractC7088b.m15379V(jArr, jArr5);
        AbstractC7088b.m15416j(jArr4, jArr5, jArr4);
        AbstractC7088b.m15447t0(jArr2, jArr3, jArr4);
        long[] jArr6 = new long[9];
        AbstractC7088b.m15335F0(jArr4, jArr6);
        return new C7131w0(jArr6);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: H */
    public final AbstractC5996a0 mo13726H(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArr = new long[9];
        AbstractC7088b.m15460x1(i11, this.f30381f, jArr);
        return new C7131w0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return (this.f30381f[0] & 1) != 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        long[] jArr = this.f30381f;
        byte[] bArr = new byte[72];
        for (int i11 = 0; i11 < 9; i11++) {
            long j11 = jArr[i11];
            if (j11 != 0) {
                AbstractC1064d.m2629Q(j11, (8 - i11) << 3, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: M */
    public final AbstractC5996a0 mo13771M() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f30381f;
        long[] jArr3 = new long[18];
        jArr[0] = jArr2[0];
        jArr[1] = jArr2[1];
        jArr[2] = jArr2[2];
        jArr[3] = jArr2[3];
        jArr[4] = jArr2[4];
        jArr[5] = jArr2[5];
        jArr[6] = jArr2[6];
        jArr[7] = jArr2[7];
        jArr[8] = jArr2[8];
        for (int i11 = 1; i11 < 571; i11 += 2) {
            AbstractC7088b.m15379V(jArr, jArr3);
            AbstractC7088b.m15335F0(jArr3, jArr);
            AbstractC7088b.m15379V(jArr, jArr3);
            AbstractC7088b.m15335F0(jArr3, jArr);
            for (int i12 = 0; i12 < 9; i12++) {
                jArr[i12] = jArr[i12] ^ jArr2[i12];
            }
        }
        return new C7131w0(jArr);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: N */
    public final boolean mo13772N() {
        return true;
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: O */
    public final int mo13773O() {
        long[] jArr = this.f30381f;
        long j11 = jArr[0];
        long j12 = jArr[8];
        return ((int) ((j11 ^ (j12 >>> 49)) ^ (j12 >>> 57))) & 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = new long[9];
        AbstractC7088b.m15392b(this.f30381f, ((C7131w0) abstractC5996a0).f30381f, jArr);
        return new C7131w0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f30381f;
        jArr[0] = jArr2[0] ^ 1;
        for (int i11 = 1; i11 < 9; i11++) {
            jArr[i11] = jArr2[i11];
        }
        return new C7131w0(jArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7131w0)) {
            return false;
        }
        long[] jArr = this.f30381f;
        long[] jArr2 = ((C7131w0) obj).f30381f;
        for (int i11 = 8; i11 >= 0; i11--) {
            if (jArr[i11] != jArr2[i11]) {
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
        return AbstractC1064d.m2665z(this.f30381f, 9) ^ 5711052;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 571;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        long[] jArr = new long[9];
        long[] jArr2 = this.f30381f;
        if (AbstractC11937x7.m21324b(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        long[] jArr5 = new long[9];
        AbstractC7088b.m15406f1(jArr2, jArr5);
        AbstractC7088b.m15406f1(jArr5, jArr3);
        AbstractC7088b.m15406f1(jArr3, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15460x1(2, jArr3, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15417j0(jArr3, jArr5, jArr3);
        AbstractC7088b.m15460x1(5, jArr3, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15460x1(5, jArr4, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15460x1(15, jArr3, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr5);
        AbstractC7088b.m15460x1(30, jArr5, jArr3);
        AbstractC7088b.m15460x1(30, jArr3, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15460x1(60, jArr3, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15460x1(60, jArr4, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15460x1(180, jArr3, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15460x1(180, jArr4, jArr4);
        AbstractC7088b.m15417j0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15417j0(jArr3, jArr5, jArr);
        return new C7131w0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        long[] jArr = this.f30381f;
        if (jArr[0] == 1) {
            for (int i11 = 1; i11 < 9; i11++) {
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
        return AbstractC11937x7.m21324b(this.f30381f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = new long[9];
        AbstractC7088b.m15417j0(this.f30381f, ((C7131w0) abstractC5996a0).f30381f, jArr);
        return new C7131w0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13746z(abstractC5996a0, abstractC5996a1, abstractC5996a2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        long[] jArr = this.f30381f;
        long[] jArr2 = ((C7131w0) abstractC5996a0).f30381f;
        long[] jArr3 = ((C7131w0) abstractC5996a1).f30381f;
        long[] jArr4 = ((C7131w0) abstractC5996a2).f30381f;
        long[] jArr5 = new long[18];
        AbstractC7088b.m15447t0(jArr, jArr2, jArr5);
        AbstractC7088b.m15447t0(jArr3, jArr4, jArr5);
        long[] jArr6 = new long[9];
        AbstractC7088b.m15335F0(jArr5, jArr6);
        return new C7131w0(jArr6);
    }

    public C7131w0(long[] jArr) {
        super(4);
        this.f30381f = jArr;
    }
}
