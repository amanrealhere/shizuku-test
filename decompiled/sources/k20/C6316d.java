package k20;

import b50.AbstractC1064d;
import com.samsung.android.ocr.MOCRLang;
import j20.AbstractC5996a0;
import j20.AbstractC6007j;
import java.math.BigInteger;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: k20.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6316d extends AbstractC6007j {

    /* JADX INFO: renamed from: f */
    public int[] f27934f;

    /* JADX INFO: renamed from: s */
    public static final BigInteger f27933s = AbstractC11889t7.m21286x(AbstractC6315c.f27930a);

    /* JADX INFO: renamed from: H */
    public static final int[] f27932H = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    public C6316d(BigInteger bigInteger) {
        super(4);
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f27933s) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        int[] iArrM21273k = AbstractC11889t7.m21273k(bigInteger);
        while (true) {
            int[] iArr = AbstractC6315c.f27930a;
            if (!AbstractC11889t7.m21275m(iArrM21273k, iArr)) {
                this.f27934f = iArrM21273k;
                return;
            }
            AbstractC11889t7.m21285w(iArr, iArrM21273k);
        }
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        int[] iArr = new int[8];
        int[] iArr2 = this.f27934f;
        int iM21346k = AbstractC11949y7.m21346k(8, iArr2);
        int[] iArr3 = AbstractC6315c.f27930a;
        if (iM21346k != 0) {
            AbstractC11889t7.m21283u(iArr3, iArr3, iArr);
        } else {
            AbstractC11889t7.m21283u(iArr3, iArr2, iArr);
        }
        return new C6316d(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        int[] iArr = this.f27934f;
        if (AbstractC11889t7.m21278p(iArr) || AbstractC11889t7.m21276n(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        AbstractC6315c.m14148d(iArr, iArr2);
        AbstractC6315c.m14145a(iArr2, iArr, iArr2);
        AbstractC6315c.m14148d(iArr2, iArr2);
        AbstractC6315c.m14145a(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        AbstractC6315c.m14148d(iArr2, iArr3);
        AbstractC6315c.m14145a(iArr3, iArr, iArr3);
        int[] iArr4 = new int[8];
        AbstractC6315c.m14149e(3, iArr3, iArr4);
        AbstractC6315c.m14145a(iArr4, iArr2, iArr4);
        AbstractC6315c.m14149e(4, iArr4, iArr2);
        AbstractC6315c.m14145a(iArr2, iArr3, iArr2);
        AbstractC6315c.m14149e(4, iArr2, iArr4);
        AbstractC6315c.m14145a(iArr4, iArr3, iArr4);
        AbstractC6315c.m14149e(15, iArr4, iArr3);
        AbstractC6315c.m14145a(iArr3, iArr4, iArr3);
        AbstractC6315c.m14149e(30, iArr3, iArr4);
        AbstractC6315c.m14145a(iArr4, iArr3, iArr4);
        AbstractC6315c.m14149e(60, iArr4, iArr3);
        AbstractC6315c.m14145a(iArr3, iArr4, iArr3);
        AbstractC6315c.m14149e(11, iArr3, iArr4);
        AbstractC6315c.m14145a(iArr4, iArr2, iArr4);
        AbstractC6315c.m14149e(MOCRLang.KANNADA, iArr4, iArr2);
        AbstractC6315c.m14145a(iArr2, iArr3, iArr2);
        AbstractC6315c.m14148d(iArr2, iArr2);
        AbstractC6315c.m14148d(iArr2, iArr3);
        if (AbstractC11889t7.m21271i(iArr, iArr3)) {
            return new C6316d(iArr2);
        }
        AbstractC6315c.m14145a(iArr2, f27932H, iArr2);
        AbstractC6315c.m14148d(iArr2, iArr3);
        if (AbstractC11889t7.m21271i(iArr, iArr3)) {
            return new C6316d(iArr2);
        }
        return null;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        int[] iArr = new int[8];
        AbstractC6315c.m14148d(this.f27934f, iArr);
        return new C6316d(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public final AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC6315c.m14151g(this.f27934f, ((C6316d) abstractC5996a0).f27934f, iArr);
        return new C6316d(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        return AbstractC11889t7.m21274l(this.f27934f) == 1;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        return AbstractC11889t7.m21286x(this.f27934f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC11889t7.m21263a(this.f27934f, ((C6316d) abstractC5996a0).f27934f, iArr);
        if (AbstractC11889t7.m21275m(iArr, AbstractC6315c.f27930a)) {
            AbstractC6315c.m14150f(iArr);
        }
        return new C6316d(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        int[] iArr = new int[8];
        AbstractC11949y7.m21351p(8, this.f27934f, iArr);
        if (AbstractC11889t7.m21275m(iArr, AbstractC6315c.f27930a)) {
            AbstractC6315c.m14150f(iArr);
        }
        return new C6316d(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6316d) {
            return AbstractC11889t7.m21271i(this.f27934f, ((C6316d) obj).f27934f);
        }
        return false;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC11829o7.m21133b(AbstractC6315c.f27930a, ((C6316d) abstractC5996a0).f27934f, iArr);
        AbstractC6315c.m14145a(iArr, this.f27934f, iArr);
        return new C6316d(iArr);
    }

    public final int hashCode() {
        return AbstractC1064d.m2663x(8, this.f27934f) ^ f27933s.hashCode();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return f27933s.bitLength();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int[] iArr = new int[8];
        AbstractC11829o7.m21133b(AbstractC6315c.f27930a, this.f27934f, iArr);
        return new C6316d(iArr);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return AbstractC11889t7.m21276n(this.f27934f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        return AbstractC11889t7.m21278p(this.f27934f);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int[] iArr = new int[8];
        AbstractC6315c.m14145a(this.f27934f, ((C6316d) abstractC5996a0).f27934f, iArr);
        return new C6316d(iArr);
    }

    public C6316d(int[] iArr) {
        super(4);
        this.f27934f = iArr;
    }
}
