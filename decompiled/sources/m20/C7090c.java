package m20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11841p7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: m20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7090c extends AbstractC6007j {

    /* JADX INFO: renamed from: s */
    public static final BigInteger f30293s = new BigInteger(1, AbstractC1559c.m3438c("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: f */
    public final int[] f30294f;

    public C7090c(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f30293s) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[4];
        for (int i11 = 0; i11 < 4; i11++) {
            iArr[i11] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        if ((iArr[3] >>> 1) >= 2147483646) {
            int[] iArr2 = AbstractC7088b.f30266a;
            if (AbstractC11841p7.m21155d(iArr, iArr2)) {
                long j11 = (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
                iArr[0] = (int) j11;
                long j12 = ((((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j11 >> 32);
                iArr[1] = (int) j12;
                long j13 = ((((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j12 >> 32);
                iArr[2] = (int) j13;
                iArr[3] = (int) (((((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) - (((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white)) + (j13 >> 32));
            }
        }
        this.f30294f = iArr;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[4];
        int[] iArr2 = AbstractC7088b.f30266a;
        int[] iArr3 = this.f30294f;
        if (AbstractC11949y7.m21346k(4, iArr3) != 0) {
            AbstractC11841p7.m21160i(iArr2, iArr2, iArr);
        } else {
            AbstractC11841p7.m21160i(iArr2, iArr3, iArr);
        }
        return new C7090c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f30294f;
        if (AbstractC11841p7.m21157f(iArr) || AbstractC11841p7.m21156e(iArr)) {
            return this;
        }
        int[] iArr2 = new int[4];
        AbstractC7088b.m15397c1(iArr, iArr2);
        AbstractC7088b.m15385Y(iArr2, iArr, iArr2);
        int[] iArr3 = new int[4];
        AbstractC7088b.m15430n1(2, iArr2, iArr3);
        AbstractC7088b.m15385Y(iArr3, iArr2, iArr3);
        int[] iArr4 = new int[4];
        AbstractC7088b.m15430n1(4, iArr3, iArr4);
        AbstractC7088b.m15385Y(iArr4, iArr3, iArr4);
        AbstractC7088b.m15430n1(2, iArr4, iArr3);
        AbstractC7088b.m15385Y(iArr3, iArr2, iArr3);
        AbstractC7088b.m15430n1(10, iArr3, iArr2);
        AbstractC7088b.m15385Y(iArr2, iArr3, iArr2);
        AbstractC7088b.m15430n1(10, iArr2, iArr4);
        AbstractC7088b.m15385Y(iArr4, iArr3, iArr4);
        AbstractC7088b.m15397c1(iArr4, iArr3);
        AbstractC7088b.m15385Y(iArr3, iArr, iArr3);
        AbstractC7088b.m15430n1(95, iArr3, iArr3);
        AbstractC7088b.m15397c1(iArr3, iArr4);
        for (int i11 = 3; i11 >= 0; i11--) {
            if (iArr[i11] != iArr4[i11]) {
                return null;
            }
        }
        return new C7090c(iArr3);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[4];
        AbstractC7088b.m15397c1(this.f30294f, iArr);
        return new C7090c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[4];
        AbstractC7088b.m15336F1(this.f30294f, ((C7090c) abstractC5996a0).f30294f, iArr);
        return new C7090c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return (this.f30294f[0] & 1) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        byte[] bArr = new byte[16];
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = this.f30294f[i11];
            if (i12 != 0) {
                AbstractC1064d.m2615C(i12, (3 - i11) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[4];
        AbstractC7088b.m15389a(this.f30294f, ((C7090c) abstractC5996a0).f30294f, iArr);
        return new C7090c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[4];
        if (AbstractC11949y7.m21351p(4, this.f30294f, iArr) != 0 || ((iArr[3] >>> 1) >= 2147483646 && AbstractC11841p7.m21155d(iArr, AbstractC7088b.f30266a))) {
            AbstractC7088b.m15431o(iArr);
        }
        return new C7090c(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7090c)) {
            return false;
        }
        int[] iArr = ((C7090c) obj).f30294f;
        for (int i11 = 3; i11 >= 0; i11--) {
            if (this.f30294f[i11] != iArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[4];
        AbstractC11829o7.m21133b(AbstractC7088b.f30266a, ((C7090c) abstractC5996a0).f30294f, iArr);
        AbstractC7088b.m15385Y(iArr, this.f30294f, iArr);
        return new C7090c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: g */
    public final void mo13734g(int i11, byte[] bArr) {
        for (int i12 = 3; i12 >= 0; i12--) {
            AbstractC1064d.m2615C(this.f30294f[i12], ((3 - i12) << 2) + i11, bArr);
        }
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(4, this.f30294f) ^ f30293s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: j */
    public final int mo13735j() {
        return 16;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return 128;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[4];
        AbstractC11829o7.m21133b(AbstractC7088b.f30266a, this.f30294f, iArr);
        return new C7090c(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11841p7.m21156e(this.f30294f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11841p7.m21157f(this.f30294f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[4];
        AbstractC7088b.m15385Y(this.f30294f, ((C7090c) abstractC5996a0).f30294f, iArr);
        return new C7090c(iArr);
    }

    public C7090c(int[] iArr) {
        super(4);
        this.f30294f = iArr;
    }
}
