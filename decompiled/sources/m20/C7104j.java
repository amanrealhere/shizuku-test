package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11865r7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C7104j extends AbstractC6007j {

    /* JADX INFO: renamed from: s */
    public static final BigInteger f30323s = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));

    /* JADX INFO: renamed from: f */
    public final int[] f30324f;

    public C7104j(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f30323s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        int[] iArrM21199i = AbstractC11865r7.m21199i(bigInteger);
        if (iArrM21199i[5] == -1) {
            int[] iArr = AbstractC7088b.f30275j;
            if (AbstractC11865r7.m21201k(iArrM21199i, iArr)) {
                AbstractC11865r7.m21210t(iArr, iArrM21199i);
            }
        }
        this.f30324f = iArrM21199i;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[6];
        int[] iArr2 = AbstractC7088b.f30275j;
        int[] iArr3 = this.f30324f;
        if (AbstractC11949y7.m21346k(6, iArr3) != 0) {
            AbstractC11865r7.m21208r(iArr2, iArr2, iArr);
        } else {
            AbstractC11865r7.m21208r(iArr2, iArr3, iArr);
        }
        return new C7104j(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f30324f;
        if (AbstractC11865r7.m21203m(iArr) || AbstractC11865r7.m21202l(iArr)) {
            return this;
        }
        int[] iArr2 = new int[6];
        AbstractC7088b.m15415i1(iArr, iArr2);
        AbstractC7088b.m15411h0(iArr2, iArr, iArr2);
        int[] iArr3 = new int[6];
        AbstractC7088b.m15415i1(iArr2, iArr3);
        AbstractC7088b.m15411h0(iArr3, iArr, iArr3);
        int[] iArr4 = new int[6];
        AbstractC7088b.m15457w1(3, iArr3, iArr4);
        AbstractC7088b.m15411h0(iArr4, iArr3, iArr4);
        AbstractC7088b.m15457w1(2, iArr4, iArr4);
        AbstractC7088b.m15411h0(iArr4, iArr2, iArr4);
        AbstractC7088b.m15457w1(8, iArr4, iArr2);
        AbstractC7088b.m15411h0(iArr2, iArr4, iArr2);
        AbstractC7088b.m15457w1(3, iArr2, iArr4);
        AbstractC7088b.m15411h0(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[6];
        AbstractC7088b.m15457w1(16, iArr4, iArr5);
        AbstractC7088b.m15411h0(iArr5, iArr2, iArr5);
        AbstractC7088b.m15457w1(35, iArr5, iArr2);
        AbstractC7088b.m15411h0(iArr2, iArr5, iArr2);
        AbstractC7088b.m15457w1(70, iArr2, iArr5);
        AbstractC7088b.m15411h0(iArr5, iArr2, iArr5);
        AbstractC7088b.m15457w1(19, iArr5, iArr2);
        AbstractC7088b.m15411h0(iArr2, iArr4, iArr2);
        AbstractC7088b.m15457w1(20, iArr2, iArr2);
        AbstractC7088b.m15411h0(iArr2, iArr4, iArr2);
        AbstractC7088b.m15457w1(4, iArr2, iArr2);
        AbstractC7088b.m15411h0(iArr2, iArr3, iArr2);
        AbstractC7088b.m15457w1(6, iArr2, iArr2);
        AbstractC7088b.m15411h0(iArr2, iArr3, iArr2);
        AbstractC7088b.m15415i1(iArr2, iArr2);
        AbstractC7088b.m15415i1(iArr2, iArr3);
        if (AbstractC11865r7.m21198h(iArr, iArr3)) {
            return new C7104j(iArr2);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[6];
        AbstractC7088b.m15415i1(this.f30324f, iArr);
        return new C7104j(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[6];
        AbstractC7088b.m15348J1(this.f30324f, ((C7104j) abstractC5996a0).f30324f, iArr);
        return new C7104j(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11865r7.m21200j(this.f30324f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11865r7.m21211u(this.f30324f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[6];
        if (AbstractC11865r7.m21191a(this.f30324f, ((C7104j) abstractC5996a0).f30324f, iArr) != 0 || (iArr[5] == -1 && AbstractC11865r7.m21201k(iArr, AbstractC7088b.f30275j))) {
            AbstractC11949y7.m21337b(6, 4553, iArr);
        }
        return new C7104j(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[6];
        if (AbstractC11949y7.m21351p(6, this.f30324f, iArr) != 0 || (iArr[5] == -1 && AbstractC11865r7.m21201k(iArr, AbstractC7088b.f30275j))) {
            AbstractC11949y7.m21337b(6, 4553, iArr);
        }
        return new C7104j(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7104j) {
            return AbstractC11865r7.m21198h(this.f30324f, ((C7104j) obj).f30324f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[6];
        AbstractC11829o7.m21133b(AbstractC7088b.f30275j, ((C7104j) abstractC5996a0).f30324f, iArr);
        AbstractC7088b.m15411h0(iArr, this.f30324f, iArr);
        return new C7104j(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: g */
    public final void mo13734g(int i11, byte[] bArr) {
        for (int i12 = 5; i12 >= 0; i12--) {
            AbstractC1064d.m2615C(this.f30324f[i12], ((5 - i12) << 2) + i11, bArr);
        }
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(6, this.f30324f) ^ f30323s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: j */
    public final int mo13735j() {
        return 24;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 192;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[6];
        AbstractC11829o7.m21133b(AbstractC7088b.f30275j, this.f30324f, iArr);
        return new C7104j(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11865r7.m21202l(this.f30324f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11865r7.m21203m(this.f30324f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[6];
        AbstractC7088b.m15411h0(this.f30324f, ((C7104j) abstractC5996a0).f30324f, iArr);
        return new C7104j(iArr);
    }

    public C7104j(int[] iArr) {
        super(4);
        this.f30324f = iArr;
    }
}
