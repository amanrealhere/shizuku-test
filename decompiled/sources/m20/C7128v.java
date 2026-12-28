package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import com.samsung.android.ocr.MOCRLang;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11913v7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C7128v extends AbstractC6007j {

    /* JADX INFO: renamed from: s */
    public static final BigInteger f30374s = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));

    /* JADX INFO: renamed from: f */
    public final int[] f30375f;

    public C7128v(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f30374s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        int[] iArrM21347l = AbstractC11949y7.m21347l(384, bigInteger);
        if (iArrM21347l[11] == -1) {
            int[] iArr = AbstractC7088b.f30258A;
            if (AbstractC11949y7.m21350o(12, iArrM21347l, iArr)) {
                AbstractC11949y7.m21334D(12, iArr, iArrM21347l);
            }
        }
        this.f30375f = iArrM21347l;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[12];
        int[] iArr2 = AbstractC7088b.f30258A;
        int[] iArr3 = this.f30375f;
        if (AbstractC11949y7.m21346k(12, iArr3) != 0) {
            AbstractC11949y7.m21331A(12, iArr2, iArr2, iArr);
        } else {
            AbstractC11949y7.m21331A(12, iArr2, iArr3, iArr);
        }
        return new C7128v(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f30375f;
        if (AbstractC11949y7.m21356u(12, iArr) || AbstractC11949y7.m21355t(12, iArr)) {
            return this;
        }
        int[] iArr2 = new int[24];
        int[] iArr3 = new int[12];
        int[] iArr4 = new int[12];
        int[] iArr5 = new int[12];
        int[] iArr6 = new int[12];
        AbstractC11913v7.m21306b(iArr, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr3);
        AbstractC11913v7.m21305a(iArr3, iArr, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr3);
        AbstractC7088b.m15451u1(2, iArr3, iArr4, iArr2);
        AbstractC11913v7.m21305a(iArr4, iArr3, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC11913v7.m21306b(iArr4, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC11913v7.m21305a(iArr4, iArr, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC7088b.m15451u1(5, iArr4, iArr5, iArr2);
        AbstractC11913v7.m21305a(iArr5, iArr4, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr5);
        AbstractC7088b.m15451u1(5, iArr5, iArr6, iArr2);
        AbstractC11913v7.m21305a(iArr6, iArr4, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr6);
        AbstractC7088b.m15451u1(15, iArr6, iArr4, iArr2);
        AbstractC11913v7.m21305a(iArr4, iArr6, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC7088b.m15451u1(2, iArr4, iArr5, iArr2);
        AbstractC11913v7.m21305a(iArr3, iArr5, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr3);
        AbstractC7088b.m15451u1(28, iArr5, iArr5, iArr2);
        AbstractC11913v7.m21305a(iArr4, iArr5, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC7088b.m15451u1(60, iArr4, iArr5, iArr2);
        AbstractC11913v7.m21305a(iArr5, iArr4, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr5);
        AbstractC7088b.m15451u1(MOCRLang.KANNADA, iArr5, iArr4, iArr2);
        AbstractC11913v7.m21305a(iArr4, iArr5, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC7088b.m15451u1(15, iArr4, iArr4, iArr2);
        AbstractC11913v7.m21305a(iArr4, iArr6, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC7088b.m15451u1(33, iArr4, iArr4, iArr2);
        AbstractC11913v7.m21305a(iArr4, iArr3, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC7088b.m15451u1(64, iArr4, iArr4, iArr2);
        AbstractC11913v7.m21305a(iArr4, iArr, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        AbstractC7088b.m15451u1(30, iArr4, iArr3, iArr2);
        AbstractC11913v7.m21306b(iArr3, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr4);
        if (AbstractC11949y7.m21345j(12, iArr, iArr4)) {
            return new C7128v(iArr3);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[12];
        int[] iArr2 = new int[24];
        AbstractC11913v7.m21306b(this.f30375f, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr);
        return new C7128v(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[12];
        AbstractC7088b.m15366P1(this.f30375f, ((C7128v) abstractC5996a0).f30375f, iArr);
        return new C7128v(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11949y7.m21349n(this.f30375f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11949y7.m21335E(12, this.f30375f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[12];
        if (AbstractC11949y7.m21336a(12, this.f30375f, ((C7128v) abstractC5996a0).f30375f, iArr) != 0 || (iArr[11] == -1 && AbstractC11949y7.m21350o(12, iArr, AbstractC7088b.f30258A))) {
            AbstractC7088b.m15443s(iArr);
        }
        return new C7128v(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[12];
        if (AbstractC11949y7.m21351p(12, this.f30375f, iArr) != 0 || (iArr[11] == -1 && AbstractC11949y7.m21350o(12, iArr, AbstractC7088b.f30258A))) {
            AbstractC7088b.m15443s(iArr);
        }
        return new C7128v(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7128v) {
            return AbstractC11949y7.m21345j(12, this.f30375f, ((C7128v) obj).f30375f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[12];
        AbstractC11829o7.m21133b(AbstractC7088b.f30258A, ((C7128v) abstractC5996a0).f30375f, iArr);
        int[] iArr2 = new int[24];
        AbstractC11913v7.m21305a(iArr, this.f30375f, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr);
        return new C7128v(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: g */
    public final void mo13734g(int i11, byte[] bArr) {
        for (int i12 = 11; i12 >= 0; i12--) {
            AbstractC1064d.m2615C(this.f30375f[i12], ((11 - i12) << 2) + i11, bArr);
        }
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(12, this.f30375f) ^ f30374s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: j */
    public final int mo13735j() {
        return 48;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 384;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[12];
        AbstractC11829o7.m21133b(AbstractC7088b.f30258A, this.f30375f, iArr);
        return new C7128v(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11949y7.m21355t(12, this.f30375f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11949y7.m21356u(12, this.f30375f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[12];
        int[] iArr2 = new int[24];
        AbstractC11913v7.m21305a(this.f30375f, ((C7128v) abstractC5996a0).f30375f, iArr2);
        AbstractC7088b.m15368Q0(iArr2, iArr);
        return new C7128v(iArr);
    }

    public C7128v(int[] iArr) {
        super(4);
        this.f30375f = iArr;
    }
}
