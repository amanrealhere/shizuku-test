package m20;

import b50.AbstractC1064d;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6006i;
import java.math.BigInteger;
import p545x9.AbstractC11817n7;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7115o0 extends AbstractC6006i {

    /* JADX INFO: renamed from: f */
    public final long[] f30348f;

    public C7115o0(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f30348f = AbstractC11949y7.m21348m(239, bigInteger);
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
        long[] jArr2 = this.f30348f;
        boolean z9 = false;
        long jM21122e = AbstractC11817n7.m21122e(jArr2[0]);
        boolean z11 = true;
        long jM21122e2 = AbstractC11817n7.m21122e(jArr2[1]);
        long j11 = (jM21122e & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e2 << 32);
        long j12 = (jM21122e >>> 32) | (jM21122e2 & (-4294967296L));
        long jM21122e3 = AbstractC11817n7.m21122e(jArr2[2]);
        long jM21122e4 = AbstractC11817n7.m21122e(jArr2[3]);
        long j13 = (jM21122e3 & SeslTokenColorPrimitives.basic_token_gray_white) | (jM21122e4 << 32);
        long j14 = (jM21122e3 >>> 32) | (jM21122e4 & (-4294967296L));
        long j15 = j14 >>> 49;
        long j16 = (j12 >>> 49) | (j14 << 15);
        long j17 = j14 ^ (j12 << 15);
        long[] jArr3 = new long[8];
        int[] iArr = {39, MOCRLang.KANNADA};
        int i11 = 0;
        while (i11 < 2) {
            int i12 = iArr[i11];
            int i13 = i12 >>> 6;
            boolean z12 = z9;
            int i14 = i12 & 63;
            jArr3[i13] = jArr3[i13] ^ (j12 << i14);
            int i15 = i13 + 1;
            boolean z13 = z11;
            int i16 = -i14;
            jArr3[i15] = jArr3[i15] ^ ((j17 << i14) | (j12 >>> i16));
            int i17 = i13 + 2;
            jArr3[i17] = jArr3[i17] ^ ((j16 << i14) | (j17 >>> i16));
            int i18 = i13 + 3;
            jArr3[i18] = jArr3[i18] ^ ((j15 << i14) | (j16 >>> i16));
            int i19 = i13 + 4;
            jArr3[i19] = jArr3[i19] ^ (j15 >>> i16);
            i11++;
            z9 = z12;
            z11 = z13;
        }
        boolean z14 = z9;
        boolean z15 = z11;
        AbstractC7088b.m15359N0(jArr3, jArr);
        jArr[z14 ? 1 : 0] = jArr[z14 ? 1 : 0] ^ j11;
        jArr[z15 ? 1 : 0] = jArr[z15 ? 1 : 0] ^ j13;
        return new C7115o0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        long[] jArr = new long[4];
        AbstractC7088b.m15418j1(this.f30348f, jArr);
        return new C7115o0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        long[] jArr = ((C7115o0) abstractC5996a0).f30348f;
        long[] jArr2 = ((C7115o0) abstractC5996a1).f30348f;
        long[] jArr3 = new long[8];
        long[] jArr4 = new long[8];
        AbstractC11817n7.m21120c(4, this.f30348f, jArr4);
        AbstractC7088b.m15428n(jArr3, jArr4, jArr3);
        long[] jArr5 = new long[8];
        AbstractC7088b.m15337G(jArr, jArr2, jArr5);
        AbstractC7088b.m15428n(jArr3, jArr5, jArr3);
        long[] jArr6 = new long[4];
        AbstractC7088b.m15359N0(jArr3, jArr6);
        return new C7115o0(jArr6);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: H */
    public final AbstractC5996a0 mo13726H(int i11) {
        if (i11 < 1) {
            return this;
        }
        long[] jArr = new long[4];
        AbstractC7088b.m15330D1(i11, this.f30348f, jArr);
        return new C7115o0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return (this.f30348f[0] & 1) != 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11889t7.m21287y(this.f30348f);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: M */
    public final AbstractC5996a0 mo13771M() {
        long[] jArr = new long[4];
        long[] jArr2 = new long[8];
        long[] jArr3 = this.f30348f;
        AbstractC11889t7.m21269g(jArr3, jArr);
        for (int i11 = 1; i11 < 239; i11 += 2) {
            AbstractC11817n7.m21120c(4, jArr, jArr2);
            AbstractC7088b.m15359N0(jArr2, jArr);
            AbstractC11817n7.m21120c(4, jArr, jArr2);
            AbstractC7088b.m15359N0(jArr2, jArr);
            jArr[0] = jArr[0] ^ jArr3[0];
            jArr[1] = jArr[1] ^ jArr3[1];
            jArr[2] = jArr[2] ^ jArr3[2];
            jArr[3] = jArr[3] ^ jArr3[3];
        }
        return new C7115o0(jArr);
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: N */
    public final boolean mo13772N() {
        return true;
    }

    @Override // j20.AbstractC6006i
    /* JADX INFO: renamed from: O */
    public final int mo13773O() {
        long[] jArr = this.f30348f;
        return ((int) ((jArr[0] ^ (jArr[1] >>> 17)) ^ (jArr[2] >>> 34))) & 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = ((C7115o0) abstractC5996a0).f30348f;
        long[] jArr2 = this.f30348f;
        return new C7115o0(new long[]{jArr2[0] ^ jArr[0], jArr2[1] ^ jArr[1], jArr2[2] ^ jArr[2], jArr[3] ^ jArr2[3]});
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        long[] jArr = this.f30348f;
        return new C7115o0(new long[]{jArr[0] ^ 1, jArr[1], jArr[2], jArr[3]});
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7115o0) {
            return AbstractC11889t7.m21272j(this.f30348f, ((C7115o0) obj).f30348f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        return mo13744x(abstractC5996a0.mo13738q());
    }

    public final int hashCode() {
        return AbstractC1064d.m2665z(this.f30348f, 4) ^ 23900158;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 239;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        long[] jArr = new long[4];
        long[] jArr2 = this.f30348f;
        if (AbstractC11889t7.m21279q(jArr2)) {
            throw new IllegalStateException();
        }
        long[] jArr3 = new long[4];
        long[] jArr4 = new long[4];
        AbstractC7088b.m15418j1(jArr2, jArr3);
        AbstractC7088b.m15438q0(jArr3, jArr2, jArr3);
        AbstractC7088b.m15418j1(jArr3, jArr3);
        AbstractC7088b.m15438q0(jArr3, jArr2, jArr3);
        AbstractC7088b.m15330D1(3, jArr3, jArr4);
        AbstractC7088b.m15438q0(jArr4, jArr3, jArr4);
        AbstractC7088b.m15418j1(jArr4, jArr4);
        AbstractC7088b.m15438q0(jArr4, jArr2, jArr4);
        AbstractC7088b.m15330D1(7, jArr4, jArr3);
        AbstractC7088b.m15438q0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15330D1(14, jArr3, jArr4);
        AbstractC7088b.m15438q0(jArr4, jArr3, jArr4);
        AbstractC7088b.m15418j1(jArr4, jArr4);
        AbstractC7088b.m15438q0(jArr4, jArr2, jArr4);
        AbstractC7088b.m15330D1(29, jArr4, jArr3);
        AbstractC7088b.m15438q0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15418j1(jArr3, jArr3);
        AbstractC7088b.m15438q0(jArr3, jArr2, jArr3);
        AbstractC7088b.m15330D1(59, jArr3, jArr4);
        AbstractC7088b.m15438q0(jArr4, jArr3, jArr4);
        AbstractC7088b.m15418j1(jArr4, jArr4);
        AbstractC7088b.m15438q0(jArr4, jArr2, jArr4);
        AbstractC7088b.m15330D1(119, jArr4, jArr3);
        AbstractC7088b.m15438q0(jArr3, jArr4, jArr3);
        AbstractC7088b.m15418j1(jArr3, jArr);
        return new C7115o0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11889t7.m21277o(this.f30348f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11889t7.m21279q(this.f30348f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        long[] jArr = new long[4];
        AbstractC7088b.m15438q0(this.f30348f, ((C7115o0) abstractC5996a0).f30348f, jArr);
        return new C7115o0(jArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13746z(abstractC5996a0, abstractC5996a1, abstractC5996a2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        long[] jArr = ((C7115o0) abstractC5996a0).f30348f;
        long[] jArr2 = ((C7115o0) abstractC5996a1).f30348f;
        long[] jArr3 = ((C7115o0) abstractC5996a2).f30348f;
        long[] jArr4 = new long[8];
        long[] jArr5 = new long[8];
        AbstractC7088b.m15337G(this.f30348f, jArr, jArr5);
        AbstractC7088b.m15428n(jArr4, jArr5, jArr4);
        long[] jArr6 = new long[8];
        AbstractC7088b.m15337G(jArr2, jArr3, jArr6);
        AbstractC7088b.m15428n(jArr4, jArr6, jArr4);
        long[] jArr7 = new long[4];
        AbstractC7088b.m15359N0(jArr4, jArr7);
        return new C7115o0(jArr7);
    }

    public C7115o0(long[] jArr) {
        super(4);
        this.f30348f = jArr;
    }
}
