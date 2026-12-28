package m20;

import b50.AbstractC1064d;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6006i;
import java.math.BigInteger;
import p545x9.AbstractC11817n7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7125t0 extends AbstractC6006i {

    /* JADX INFO: renamed from: f */
    public final long[] f30368f;

    public C7125t0(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f30368f = AbstractC11949y7.m21348m(409, bigInteger);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        return this;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        long[] jArr = this.f30368f;
        long jM21122e = AbstractC11817n7.m21122e(jArr[0]);
        long jM21122e2 = AbstractC11817n7.m21122e(jArr[1]);
        long j11 = (jM21122e & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e2 << 32);
        long j12 = (jM21122e >>> 32) | (jM21122e2 & (-4294967296L));
        long jM21122e3 = AbstractC11817n7.m21122e(jArr[2]);
        long jM21122e4 = AbstractC11817n7.m21122e(jArr[3]);
        long j13 = (jM21122e3 & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e4 << 32);
        long j14 = (jM21122e3 >>> 32) | (jM21122e4 & (-4294967296L));
        long jM21122e5 = AbstractC11817n7.m21122e(jArr[4]);
        long jM21122e6 = AbstractC11817n7.m21122e(jArr[5]);
        long j15 = (jM21122e5 & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e6 << 32);
        long j16 = (jM21122e5 >>> 32) | (jM21122e6 & (-4294967296L));
        long jM21122e7 = AbstractC11817n7.m21122e(jArr[6]);
        long j17 = jM21122e7 >>> 32;
        return new C7125t0(new long[]{j11 ^ (j12 << 44), (j13 ^ (j14 << 44)) ^ (j12 >>> 20), (j15 ^ (j16 << 44)) ^ (j14 >>> 20), (((jM21122e7 & SeslTokenColorPrimitives.basic_token_gray_white) ^ (j17 << 44)) ^ (j16 >>> 20)) ^ (j12 << 13), ((jM21122e7 >>> 52) ^ (j14 << 13)) ^ (j12 >>> 51), (j16 << 13) ^ (j14 >>> 51), (j17 << 13) ^ (j16 >>> 51)});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        long[] jArr = new long[7];
        long[] jArr2 = new long[13];
        AbstractC7088b.m15383X(this.f30368f, jArr2);
        AbstractC7088b.m15365P0(jArr2, jArr);
        return new C7125t0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        long[] jArr = ((C7125t0) abstractC5996a0).f30368f;
        long[] jArr2 = ((C7125t0) abstractC5996a1).f30368f;
        long[] jArr3 = new long[13];
        long[] jArr4 = new long[13];
        AbstractC7088b.m15383X(this.f30368f, jArr4);
        for (int i11 = 0; i11 < 13; i11++) {
            jArr3[i11] = jArr3[i11] ^ jArr4[i11];
        }
        long[] jArr5 = new long[14];
        AbstractC7088b.m15340H(jArr, jArr2, jArr5);
        for (int i12 = 0; i12 < 13; i12++) {
            jArr3[i12] = jArr3[i12] ^ jArr5[i12];
        }
        long[] jArr6 = new long[7];
        AbstractC7088b.m15365P0(jArr3, jArr6);
        return new C7125t0(jArr6);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: H */
    public final AbstractC5996a0 mo13726H(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArr = new long[7];
        AbstractC7088b.m15333E1(i11, this.f30368f, jArr);
        return new C7125t0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return (this.f30368f[0] & 1) != 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        byte[] bArr = new byte[56];
        for (int i11 = 0; i11 < 7; i11++) {
            long j11 = this.f30368f[i11];
            if (j11 != 0) {
                AbstractC1064d.m2629Q(j11, (6 - i11) << 3, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: M */
    public final AbstractC5996a0 mo13771M() {
        long[] jArr = new long[13];
        long[] jArr2 = this.f30368f;
        long[] jArr3 = {jArr2[0], jArr2[1], jArr2[2], jArr2[3], jArr2[4], jArr2[5], jArr2[6]};
        for (int i11 = 1; i11 < 409; i11 += 2) {
            AbstractC7088b.m15383X(jArr3, jArr);
            AbstractC7088b.m15365P0(jArr, jArr3);
            AbstractC7088b.m15383X(jArr3, jArr);
            AbstractC7088b.m15365P0(jArr, jArr3);
            jArr3[0] = jArr3[0] ^ jArr2[0];
            jArr3[1] = jArr3[1] ^ jArr2[1];
            jArr3[2] = jArr3[2] ^ jArr2[2];
            jArr3[3] = jArr3[3] ^ jArr2[3];
            jArr3[4] = jArr3[4] ^ jArr2[4];
            jArr3[5] = jArr3[5] ^ jArr2[5];
            jArr3[6] = jArr3[6] ^ jArr2[6];
        }
        return new C7125t0(jArr3);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: N */
    public final boolean mo13772N() {
        return true;
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: O */
    public final int mo13773O() {
        return ((int) this.f30368f[0]) & 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = ((C7125t0) abstractC5996a0).f30368f;
        long[] jArr2 = this.f30368f;
        return new C7125t0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr2[3] ^ jArr[3], jArr2[4] ^ jArr[4], jArr2[5] ^ jArr[5], jArr2[6] ^ jArr[6]});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        long[] jArr = this.f30368f;
        return new C7125t0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3], jArr[4], jArr[5], jArr[6]});
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7125t0)) {
            return false;
        }
        long[] jArr = ((C7125t0) obj).f30368f;
        for (int i11 = 6; i11 >= 0; i11--) {
            if (this.f30368f[i11] != jArr[i11]) {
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
        return AbstractC1064d.m2665z(this.f30368f, 7) ^ 4090087;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 409;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        long[] jArr = new long[7];
        for (int i11 = 0; i11 < 7; i11++) {
            long[] jArr2 = this.f30368f;
            if (jArr2[i11] != 0) {
                long[] jArr3 = new long[7];
                long[] jArr4 = new long[7];
                long[] jArr5 = new long[7];
                long[] jArr6 = new long[13];
                AbstractC7088b.m15383X(jArr2, jArr6);
                AbstractC7088b.m15365P0(jArr6, jArr3);
                AbstractC7088b.m15333E1(1, jArr3, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15333E1(1, jArr4, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15333E1(3, jArr3, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15333E1(6, jArr3, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15333E1(12, jArr3, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr5);
                AbstractC7088b.m15333E1(24, jArr5, jArr3);
                AbstractC7088b.m15333E1(24, jArr3, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15333E1(48, jArr3, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15333E1(96, jArr3, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15333E1(192, jArr3, jArr4);
                AbstractC7088b.m15441r0(jArr3, jArr4, jArr3);
                AbstractC7088b.m15441r0(jArr3, jArr5, jArr);
                return new C7125t0(jArr);
            }
        }
        throw new IllegalStateException();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        long[] jArr = this.f30368f;
        if (jArr[0] == 1) {
            for (int i11 = 1; i11 < 7; i11++) {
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
        for (int i11 = 0; i11 < 7; i11++) {
            if (this.f30368f[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = new long[7];
        AbstractC7088b.m15441r0(this.f30368f, ((C7125t0) abstractC5996a0).f30368f, jArr);
        return new C7125t0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13746z(abstractC5996a0, abstractC5996a1, abstractC5996a2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        long[] jArr = ((C7125t0) abstractC5996a0).f30368f;
        long[] jArr2 = ((C7125t0) abstractC5996a1).f30368f;
        long[] jArr3 = ((C7125t0) abstractC5996a2).f30368f;
        long[] jArr4 = new long[13];
        long[] jArr5 = new long[14];
        AbstractC7088b.m15340H(this.f30368f, jArr, jArr5);
        for (int i11 = 0; i11 < 13; i11++) {
            jArr4[i11] = jArr4[i11] ^ jArr5[i11];
        }
        long[] jArr6 = new long[14];
        AbstractC7088b.m15340H(jArr2, jArr3, jArr6);
        for (int i12 = 0; i12 < 13; i12++) {
            jArr4[i12] = jArr4[i12] ^ jArr6[i12];
        }
        long[] jArr7 = new long[7];
        AbstractC7088b.m15365P0(jArr4, jArr7);
        return new C7125t0(jArr7);
    }

    public C7125t0(long[] jArr) {
        super(4);
        this.f30368f = jArr;
    }
}
