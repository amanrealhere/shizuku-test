package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C7124t extends AbstractC6007j {

    /* JADX INFO: renamed from: s */
    public static final BigInteger f30366s = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: f */
    public final int[] f30367f;

    public C7124t(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f30366s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        int[] iArrM21273k = AbstractC11889t7.m21273k(bigInteger);
        if (iArrM21273k[7] == -1) {
            int[] iArr = AbstractC7088b.f30290y;
            if (AbstractC11889t7.m21275m(iArrM21273k, iArr)) {
                AbstractC11889t7.m21285w(iArr, iArrM21273k);
            }
        }
        this.f30367f = iArrM21273k;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[8];
        int[] iArr2 = AbstractC7088b.f30290y;
        int[] iArr3 = this.f30367f;
        if (AbstractC11949y7.m21346k(8, iArr3) != 0) {
            AbstractC11889t7.m21283u(iArr2, iArr2, iArr);
        } else {
            AbstractC11889t7.m21283u(iArr2, iArr3, iArr);
        }
        return new C7124t(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f30367f;
        if (AbstractC11889t7.m21278p(iArr) || AbstractC11889t7.m21276n(iArr)) {
            return this;
        }
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[8];
        int[] iArr4 = new int[8];
        AbstractC11889t7.m21282t(iArr, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr3);
        AbstractC11889t7.m21280r(iArr3, iArr, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr3);
        AbstractC7088b.m15442r1(2, iArr3, iArr4, iArr2);
        AbstractC11889t7.m21280r(iArr4, iArr3, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr4);
        AbstractC7088b.m15442r1(4, iArr4, iArr3, iArr2);
        AbstractC11889t7.m21280r(iArr3, iArr4, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr3);
        AbstractC7088b.m15442r1(8, iArr3, iArr4, iArr2);
        AbstractC11889t7.m21280r(iArr4, iArr3, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr4);
        AbstractC7088b.m15442r1(16, iArr4, iArr3, iArr2);
        AbstractC11889t7.m21280r(iArr3, iArr4, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr3);
        AbstractC7088b.m15442r1(32, iArr3, iArr3, iArr2);
        AbstractC11889t7.m21280r(iArr3, iArr, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr3);
        AbstractC7088b.m15442r1(96, iArr3, iArr3, iArr2);
        AbstractC11889t7.m21280r(iArr3, iArr, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr3);
        AbstractC7088b.m15442r1(94, iArr3, iArr3, iArr2);
        AbstractC11889t7.m21282t(iArr3, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr4);
        if (AbstractC11889t7.m21271i(iArr, iArr4)) {
            return new C7124t(iArr3);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[8];
        int[] iArr2 = new int[16];
        AbstractC11889t7.m21282t(this.f30367f, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr);
        return new C7124t(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC7088b.m15363O1(this.f30367f, ((C7124t) abstractC5996a0).f30367f, iArr);
        return new C7124t(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11889t7.m21274l(this.f30367f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11889t7.m21286x(this.f30367f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        if (AbstractC11889t7.m21263a(this.f30367f, ((C7124t) abstractC5996a0).f30367f, iArr) != 0 || (iArr[7] == -1 && AbstractC11889t7.m21275m(iArr, AbstractC7088b.f30290y))) {
            AbstractC7088b.m15440r(iArr);
        }
        return new C7124t(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[8];
        if (AbstractC11949y7.m21351p(8, this.f30367f, iArr) != 0 || (iArr[7] == -1 && AbstractC11889t7.m21275m(iArr, AbstractC7088b.f30290y))) {
            AbstractC7088b.m15440r(iArr);
        }
        return new C7124t(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7124t) {
            return AbstractC11889t7.m21271i(this.f30367f, ((C7124t) obj).f30367f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC11829o7.m21133b(AbstractC7088b.f30290y, ((C7124t) abstractC5996a0).f30367f, iArr);
        int[] iArr2 = new int[16];
        AbstractC11889t7.m21280r(iArr, this.f30367f, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr);
        return new C7124t(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: g */
    public final void mo13734g(int i11, byte[] bArr) {
        for (int i12 = 7; i12 >= 0; i12--) {
            AbstractC1064d.m2615C(this.f30367f[i12], ((7 - i12) << 2) + i11, bArr);
        }
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(8, this.f30367f) ^ f30366s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: j */
    public final int mo13735j() {
        return 32;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 256;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[8];
        AbstractC11829o7.m21133b(AbstractC7088b.f30290y, this.f30367f, iArr);
        return new C7124t(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11889t7.m21276n(this.f30367f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11889t7.m21278p(this.f30367f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        int[] iArr2 = new int[16];
        AbstractC11889t7.m21280r(this.f30367f, ((C7124t) abstractC5996a0).f30367f, iArr2);
        AbstractC7088b.m15362O0(iArr2, iArr);
        return new C7124t(iArr);
    }

    public C7124t(int[] iArr) {
        super(4);
        this.f30367f = iArr;
    }
}
