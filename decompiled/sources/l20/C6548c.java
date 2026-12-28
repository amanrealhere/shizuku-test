package l20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: l20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6548c extends AbstractC6007j {

    /* JADX INFO: renamed from: s */
    public static final BigInteger f28675s = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: f */
    public final int[] f28676f;

    public C6548c(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f28675s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        int[] iArrM21273k = AbstractC11889t7.m21273k(bigInteger);
        if ((iArrM21273k[7] >>> 1) >= Integer.MAX_VALUE) {
            int[] iArr = AbstractC6547b.f28673a;
            if (AbstractC11889t7.m21275m(iArrM21273k, iArr)) {
                AbstractC11889t7.m21285w(iArr, iArrM21273k);
            }
        }
        this.f28676f = iArrM21273k;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[8];
        int[] iArr2 = this.f28676f;
        int iM21346k = AbstractC11949y7.m21346k(8, iArr2);
        int[] iArr3 = AbstractC6547b.f28673a;
        if (iM21346k != 0) {
            AbstractC11889t7.m21283u(iArr3, iArr3, iArr);
        } else {
            AbstractC11889t7.m21283u(iArr3, iArr2, iArr);
        }
        return new C6548c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f28676f;
        if (AbstractC11889t7.m21278p(iArr) || AbstractC11889t7.m21276n(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        AbstractC6547b.m14593f(iArr, iArr2);
        AbstractC6547b.m14590c(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        AbstractC6547b.m14594g(2, iArr2, iArr3);
        AbstractC6547b.m14590c(iArr3, iArr2, iArr3);
        int[] iArr4 = new int[8];
        AbstractC6547b.m14594g(2, iArr3, iArr4);
        AbstractC6547b.m14590c(iArr4, iArr2, iArr4);
        AbstractC6547b.m14594g(6, iArr4, iArr2);
        AbstractC6547b.m14590c(iArr2, iArr4, iArr2);
        int[] iArr5 = new int[8];
        AbstractC6547b.m14594g(12, iArr2, iArr5);
        AbstractC6547b.m14590c(iArr5, iArr2, iArr5);
        AbstractC6547b.m14594g(6, iArr5, iArr2);
        AbstractC6547b.m14590c(iArr2, iArr4, iArr2);
        AbstractC6547b.m14593f(iArr2, iArr4);
        AbstractC6547b.m14590c(iArr4, iArr, iArr4);
        AbstractC6547b.m14594g(31, iArr4, iArr5);
        AbstractC6547b.m14590c(iArr5, iArr4, iArr2);
        AbstractC6547b.m14594g(32, iArr5, iArr5);
        AbstractC6547b.m14590c(iArr5, iArr2, iArr5);
        AbstractC6547b.m14594g(62, iArr5, iArr5);
        AbstractC6547b.m14590c(iArr5, iArr2, iArr5);
        AbstractC6547b.m14594g(4, iArr5, iArr5);
        AbstractC6547b.m14590c(iArr5, iArr3, iArr5);
        AbstractC6547b.m14594g(32, iArr5, iArr5);
        AbstractC6547b.m14590c(iArr5, iArr, iArr5);
        AbstractC6547b.m14594g(62, iArr5, iArr5);
        AbstractC6547b.m14593f(iArr5, iArr3);
        if (AbstractC11889t7.m21271i(iArr, iArr3)) {
            return new C6548c(iArr5);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[8];
        AbstractC6547b.m14593f(this.f28676f, iArr);
        return new C6548c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC6547b.m14595h(this.f28676f, ((C6548c) abstractC5996a0).f28676f, iArr);
        return new C6548c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11889t7.m21274l(this.f28676f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11889t7.m21286x(this.f28676f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC6547b.m14588a(this.f28676f, ((C6548c) abstractC5996a0).f28676f, iArr);
        return new C6548c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[8];
        if (AbstractC11949y7.m21351p(8, this.f28676f, iArr) != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && AbstractC11889t7.m21275m(iArr, AbstractC6547b.f28673a))) {
            AbstractC6547b.m14589b(iArr);
        }
        return new C6548c(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6548c) {
            return AbstractC11889t7.m21271i(this.f28676f, ((C6548c) obj).f28676f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC11829o7.m21133b(AbstractC6547b.f28673a, ((C6548c) abstractC5996a0).f28676f, iArr);
        AbstractC6547b.m14590c(iArr, this.f28676f, iArr);
        return new C6548c(iArr);
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(8, this.f28676f) ^ f28675s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return f28675s.bitLength();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[8];
        AbstractC11829o7.m21133b(AbstractC6547b.f28673a, this.f28676f, iArr);
        return new C6548c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11889t7.m21276n(this.f28676f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11889t7.m21278p(this.f28676f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC6547b.m14590c(this.f28676f, ((C6548c) abstractC5996a0).f28676f, iArr);
        return new C6548c(iArr);
    }

    public C6548c(int[] iArr) {
        super(4);
        this.f28676f = iArr;
    }
}
