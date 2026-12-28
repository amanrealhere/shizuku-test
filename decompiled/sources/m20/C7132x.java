package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C7132x extends AbstractC6007j {

    /* JADX INFO: renamed from: s */
    public static final BigInteger f30382s = new BigInteger(1, AbstractC1559c.m3438c("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: f */
    public final int[] f30383f;

    public C7132x(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f30382s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        int[] iArrM21347l = AbstractC11949y7.m21347l(521, bigInteger);
        if (AbstractC11949y7.m21345j(17, iArrM21347l, AbstractC7088b.f30261D)) {
            for (int i11 = 0; i11 < 17; i11++) {
                iArrM21347l[i11] = 0;
            }
        }
        this.f30383f = iArrM21347l;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[17];
        int[] iArr2 = AbstractC7088b.f30261D;
        int[] iArr3 = this.f30383f;
        if (AbstractC11949y7.m21346k(17, iArr3) != 0) {
            AbstractC11949y7.m21331A(17, iArr2, iArr2, iArr);
        } else {
            AbstractC11949y7.m21331A(17, iArr2, iArr3, iArr);
        }
        return new C7132x(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f30383f;
        if (AbstractC11949y7.m21356u(17, iArr) || AbstractC11949y7.m21355t(17, iArr)) {
            return this;
        }
        int[] iArr2 = new int[33];
        int[] iArr3 = new int[17];
        int[] iArr4 = new int[17];
        AbstractC7088b.m15373S(iArr, iArr2);
        AbstractC7088b.m15323B0(iArr2, iArr3);
        int i11 = 519;
        while (true) {
            i11--;
            if (i11 <= 0) {
                break;
            }
            AbstractC7088b.m15373S(iArr3, iArr2);
            AbstractC7088b.m15323B0(iArr2, iArr3);
        }
        AbstractC7088b.m15373S(iArr3, iArr2);
        AbstractC7088b.m15323B0(iArr2, iArr4);
        if (AbstractC11949y7.m21345j(17, iArr, iArr4)) {
            return new C7132x(iArr3);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[17];
        int[] iArr2 = new int[33];
        AbstractC7088b.m15373S(this.f30383f, iArr2);
        AbstractC7088b.m15323B0(iArr2, iArr);
        return new C7132x(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[17];
        AbstractC7088b.m15342H1(this.f30383f, ((C7132x) abstractC5996a0).f30383f, iArr);
        return new C7132x(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11949y7.m21349n(this.f30383f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11949y7.m21335E(17, this.f30383f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[17];
        AbstractC7088b.m15398d(this.f30383f, ((C7132x) abstractC5996a0).f30383f, iArr);
        return new C7132x(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[17];
        int[] iArr2 = this.f30383f;
        int iM21351p = AbstractC11949y7.m21351p(16, iArr2, iArr) + iArr2[16];
        if (iM21351p > 511 || (iM21351p == 511 && AbstractC11949y7.m21345j(16, iArr, AbstractC7088b.f30261D))) {
            iM21351p = (AbstractC11949y7.m21352q(iArr) + iM21351p) & 511;
        }
        iArr[16] = iM21351p;
        return new C7132x(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7132x) {
            return AbstractC11949y7.m21345j(17, this.f30383f, ((C7132x) obj).f30383f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[17];
        AbstractC11829o7.m21133b(AbstractC7088b.f30261D, ((C7132x) abstractC5996a0).f30383f, iArr);
        int[] iArr2 = new int[33];
        AbstractC7088b.m15461y(iArr, this.f30383f, iArr2);
        AbstractC7088b.m15323B0(iArr2, iArr);
        return new C7132x(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: g */
    public final void mo13734g(int i11, byte[] bArr) {
        int[] iArr = this.f30383f;
        int i12 = iArr[16] << 16;
        bArr[i11] = (byte) (i12 >>> 24);
        bArr[i11 + 1] = (byte) (i12 >>> 16);
        int i13 = i11 + 2;
        for (int i14 = 15; i14 >= 0; i14--) {
            AbstractC1064d.m2615C(iArr[i14], ((15 - i14) << 2) + i13, bArr);
        }
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(17, this.f30383f) ^ f30382s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: j */
    public final int mo13735j() {
        return 66;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 521;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[17];
        AbstractC11829o7.m21133b(AbstractC7088b.f30261D, this.f30383f, iArr);
        return new C7132x(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11949y7.m21355t(17, this.f30383f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11949y7.m21356u(17, this.f30383f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[17];
        int[] iArr2 = new int[33];
        AbstractC7088b.m15461y(this.f30383f, ((C7132x) abstractC5996a0).f30383f, iArr2);
        AbstractC7088b.m15323B0(iArr2, iArr);
        return new C7132x(iArr);
    }

    public C7132x(int[] iArr) {
        super(4);
        this.f30383f = iArr;
    }
}
