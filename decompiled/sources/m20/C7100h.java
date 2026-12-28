package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import com.samsung.android.ocr.MOCRLang;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11853q7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C7100h extends AbstractC6007j {

    /* JADX INFO: renamed from: s */
    public static final BigInteger f30315s = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));

    /* JADX INFO: renamed from: f */
    public final int[] f30316f;

    public C7100h(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f30315s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        int[] iArrM21174e = AbstractC11853q7.m21174e(bigInteger);
        if (iArrM21174e[4] == -1) {
            int[] iArr = AbstractC7088b.f30272g;
            if (AbstractC11853q7.m21176g(iArrM21174e, iArr)) {
                AbstractC11853q7.m21183n(iArr, iArrM21174e);
            }
        }
        this.f30316f = iArrM21174e;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[5];
        int[] iArr2 = AbstractC7088b.f30272g;
        int[] iArr3 = this.f30316f;
        if (AbstractC11949y7.m21346k(5, iArr3) != 0) {
            AbstractC11853q7.m21182m(iArr2, iArr2, iArr);
        } else {
            AbstractC11853q7.m21182m(iArr2, iArr3, iArr);
        }
        return new C7100h(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f30316f;
        if (AbstractC11853q7.m21178i(iArr) || AbstractC11853q7.m21177h(iArr)) {
            return this;
        }
        int[] iArr2 = new int[5];
        AbstractC7088b.m15409g1(iArr, iArr2);
        AbstractC7088b.m15402e0(iArr2, iArr, iArr2);
        int[] iArr3 = new int[5];
        AbstractC7088b.m15409g1(iArr2, iArr3);
        AbstractC7088b.m15402e0(iArr3, iArr, iArr3);
        int[] iArr4 = new int[5];
        AbstractC7088b.m15409g1(iArr3, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr, iArr4);
        int[] iArr5 = new int[5];
        AbstractC7088b.m15448t1(3, iArr4, iArr5);
        AbstractC7088b.m15402e0(iArr5, iArr3, iArr5);
        AbstractC7088b.m15448t1(7, iArr5, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr5, iArr4);
        AbstractC7088b.m15448t1(3, iArr4, iArr5);
        AbstractC7088b.m15402e0(iArr5, iArr3, iArr5);
        int[] iArr6 = new int[5];
        AbstractC7088b.m15448t1(14, iArr5, iArr6);
        AbstractC7088b.m15402e0(iArr6, iArr4, iArr6);
        AbstractC7088b.m15448t1(31, iArr6, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr6, iArr4);
        AbstractC7088b.m15448t1(62, iArr4, iArr6);
        AbstractC7088b.m15402e0(iArr6, iArr4, iArr6);
        AbstractC7088b.m15448t1(3, iArr6, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr3, iArr4);
        AbstractC7088b.m15448t1(18, iArr4, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr5, iArr4);
        AbstractC7088b.m15448t1(2, iArr4, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr, iArr4);
        AbstractC7088b.m15448t1(3, iArr4, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr2, iArr4);
        AbstractC7088b.m15448t1(6, iArr4, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr3, iArr4);
        AbstractC7088b.m15448t1(2, iArr4, iArr4);
        AbstractC7088b.m15402e0(iArr4, iArr, iArr4);
        AbstractC7088b.m15409g1(iArr4, iArr2);
        if (AbstractC11853q7.m21173d(iArr, iArr2)) {
            return new C7100h(iArr4);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[5];
        AbstractC7088b.m15409g1(this.f30316f, iArr);
        return new C7100h(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[5];
        AbstractC7088b.m15345I1(this.f30316f, ((C7100h) abstractC5996a0).f30316f, iArr);
        return new C7100h(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11853q7.m21175f(this.f30316f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11853q7.m21184o(this.f30316f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[5];
        if (AbstractC11853q7.m21170a(this.f30316f, ((C7100h) abstractC5996a0).f30316f, iArr) != 0 || (iArr[4] == -1 && AbstractC11853q7.m21176g(iArr, AbstractC7088b.f30272g))) {
            AbstractC11949y7.m21337b(5, 21389, iArr);
        }
        return new C7100h(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[5];
        if (AbstractC11949y7.m21351p(5, this.f30316f, iArr) != 0 || (iArr[4] == -1 && AbstractC11853q7.m21176g(iArr, AbstractC7088b.f30272g))) {
            AbstractC11949y7.m21337b(5, 21389, iArr);
        }
        return new C7100h(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7100h) {
            return AbstractC11853q7.m21173d(this.f30316f, ((C7100h) obj).f30316f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[5];
        AbstractC11829o7.m21133b(AbstractC7088b.f30272g, ((C7100h) abstractC5996a0).f30316f, iArr);
        AbstractC7088b.m15402e0(iArr, this.f30316f, iArr);
        return new C7100h(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: g */
    public final void mo13734g(int i11, byte[] bArr) {
        for (int i12 = 4; i12 >= 0; i12--) {
            AbstractC1064d.m2615C(this.f30316f[i12], ((4 - i12) << 2) + i11, bArr);
        }
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(5, this.f30316f) ^ f30315s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: j */
    public final int mo13735j() {
        return 20;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return MOCRLang.GURMUKHI;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[5];
        AbstractC11829o7.m21133b(AbstractC7088b.f30272g, this.f30316f, iArr);
        return new C7100h(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11853q7.m21177h(this.f30316f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11853q7.m21178i(this.f30316f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[5];
        AbstractC7088b.m15402e0(this.f30316f, ((C7100h) abstractC5996a0).f30316f, iArr);
        return new C7100h(iArr);
    }

    public C7100h(int[] iArr) {
        super(4);
        this.f30316f = iArr;
    }
}
