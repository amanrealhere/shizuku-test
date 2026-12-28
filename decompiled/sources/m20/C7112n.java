package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11877s7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C7112n extends AbstractC6007j {

    /* JADX INFO: renamed from: f */
    public final int[] f30342f;

    /* JADX INFO: renamed from: s */
    public static final BigInteger f30341s = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));

    /* JADX INFO: renamed from: H */
    public static final int[] f30340H = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    public C7112n(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f30341s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        int[] iArrM21237i = AbstractC11877s7.m21237i(bigInteger);
        if (iArrM21237i[6] == -1 && AbstractC11877s7.m21239k(iArrM21237i, AbstractC7088b.f30281p)) {
            AbstractC11949y7.m21337b(7, 6803, iArrM21237i);
        }
        this.f30342f = iArrM21237i;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[7];
        int[] iArr2 = AbstractC7088b.f30281p;
        int[] iArr3 = this.f30342f;
        if (AbstractC11949y7.m21346k(7, iArr3) != 0) {
            AbstractC11877s7.m21245q(iArr2, iArr2, iArr);
        } else {
            AbstractC11877s7.m21245q(iArr2, iArr3, iArr);
        }
        return new C7112n(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f30342f;
        if (AbstractC11877s7.m21241m(iArr) || AbstractC11877s7.m21240l(iArr)) {
            return this;
        }
        int[] iArr2 = new int[7];
        AbstractC7088b.m15424l1(iArr, iArr2);
        AbstractC7088b.m15426m0(iArr2, iArr, iArr2);
        AbstractC7088b.m15424l1(iArr2, iArr2);
        AbstractC7088b.m15426m0(iArr2, iArr, iArr2);
        int[] iArr3 = new int[7];
        AbstractC7088b.m15424l1(iArr2, iArr3);
        AbstractC7088b.m15426m0(iArr3, iArr, iArr3);
        int[] iArr4 = new int[7];
        AbstractC7088b.m15321A1(4, iArr3, iArr4);
        AbstractC7088b.m15426m0(iArr4, iArr3, iArr4);
        int[] iArr5 = new int[7];
        AbstractC7088b.m15321A1(3, iArr4, iArr5);
        AbstractC7088b.m15426m0(iArr5, iArr2, iArr5);
        AbstractC7088b.m15321A1(8, iArr5, iArr5);
        AbstractC7088b.m15426m0(iArr5, iArr4, iArr5);
        AbstractC7088b.m15321A1(4, iArr5, iArr4);
        AbstractC7088b.m15426m0(iArr4, iArr3, iArr4);
        AbstractC7088b.m15321A1(19, iArr4, iArr3);
        AbstractC7088b.m15426m0(iArr3, iArr5, iArr3);
        int[] iArr6 = new int[7];
        AbstractC7088b.m15321A1(42, iArr3, iArr6);
        AbstractC7088b.m15426m0(iArr6, iArr3, iArr6);
        AbstractC7088b.m15321A1(23, iArr6, iArr3);
        AbstractC7088b.m15426m0(iArr3, iArr4, iArr3);
        AbstractC7088b.m15321A1(84, iArr3, iArr4);
        AbstractC7088b.m15426m0(iArr4, iArr6, iArr4);
        AbstractC7088b.m15321A1(20, iArr4, iArr4);
        AbstractC7088b.m15426m0(iArr4, iArr5, iArr4);
        AbstractC7088b.m15321A1(3, iArr4, iArr4);
        AbstractC7088b.m15426m0(iArr4, iArr, iArr4);
        AbstractC7088b.m15321A1(2, iArr4, iArr4);
        AbstractC7088b.m15426m0(iArr4, iArr, iArr4);
        AbstractC7088b.m15321A1(4, iArr4, iArr4);
        AbstractC7088b.m15426m0(iArr4, iArr2, iArr4);
        AbstractC7088b.m15424l1(iArr4, iArr4);
        AbstractC7088b.m15424l1(iArr4, iArr6);
        if (AbstractC11877s7.m21236h(iArr, iArr6)) {
            return new C7112n(iArr4);
        }
        AbstractC7088b.m15426m0(iArr4, f30340H, iArr4);
        AbstractC7088b.m15424l1(iArr4, iArr6);
        if (AbstractC11877s7.m21236h(iArr, iArr6)) {
            return new C7112n(iArr4);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[7];
        AbstractC7088b.m15424l1(this.f30342f, iArr);
        return new C7112n(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[7];
        AbstractC7088b.m15354L1(this.f30342f, ((C7112n) abstractC5996a0).f30342f, iArr);
        return new C7112n(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11877s7.m21238j(this.f30342f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11877s7.m21247s(this.f30342f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[7];
        if (AbstractC11877s7.m21229a(this.f30342f, ((C7112n) abstractC5996a0).f30342f, iArr) != 0 || (iArr[6] == -1 && AbstractC11877s7.m21239k(iArr, AbstractC7088b.f30281p))) {
            AbstractC11949y7.m21337b(7, 6803, iArr);
        }
        return new C7112n(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[7];
        if (AbstractC11949y7.m21351p(7, this.f30342f, iArr) != 0 || (iArr[6] == -1 && AbstractC11877s7.m21239k(iArr, AbstractC7088b.f30281p))) {
            AbstractC11949y7.m21337b(7, 6803, iArr);
        }
        return new C7112n(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7112n) {
            return AbstractC11877s7.m21236h(this.f30342f, ((C7112n) obj).f30342f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[7];
        AbstractC11829o7.m21133b(AbstractC7088b.f30281p, ((C7112n) abstractC5996a0).f30342f, iArr);
        AbstractC7088b.m15426m0(iArr, this.f30342f, iArr);
        return new C7112n(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: g */
    public final void mo13734g(int i11, byte[] bArr) {
        for (int i12 = 6; i12 >= 0; i12--) {
            AbstractC1064d.m2615C(this.f30342f[i12], ((6 - i12) << 2) + i11, bArr);
        }
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(7, this.f30342f) ^ f30341s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: j */
    public final int mo13735j() {
        return 28;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 224;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[7];
        AbstractC11829o7.m21133b(AbstractC7088b.f30281p, this.f30342f, iArr);
        return new C7112n(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11877s7.m21240l(this.f30342f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11877s7.m21241m(this.f30342f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[7];
        AbstractC7088b.m15426m0(this.f30342f, ((C7112n) abstractC5996a0).f30342f, iArr);
        return new C7112n(iArr);
    }

    public C7112n(int[] iArr) {
        super(4);
        this.f30342f = iArr;
    }
}
