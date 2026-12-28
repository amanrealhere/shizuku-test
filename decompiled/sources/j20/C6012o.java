package j20;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.math.BigInteger;
import k20.AbstractC6315c;
import k20.C6316d;
import l20.AbstractC6547b;
import l20.C6548c;
import m20.AbstractC7088b;
import m20.C7090c;
import m20.C7096f;
import m20.C7100h;
import m20.C7104j;
import m20.C7108l;
import m20.C7112n;
import m20.C7116p;
import m20.C7120r;
import m20.C7124t;
import m20.C7128v;
import m20.C7132x;
import p545x9.AbstractC11841p7;
import p545x9.AbstractC11853q7;
import p545x9.AbstractC11865r7;
import p545x9.AbstractC11877s7;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11913v7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: j20.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C6012o extends AbstractC6013p {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f26909g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6012o(AbstractC6005h abstractC6005h, AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, int i11) {
        super(abstractC6005h, abstractC5996a0, abstractC5996a1);
        this.f26909g = i11;
    }

    /* JADX INFO: renamed from: A */
    private final AbstractC6013p m13795A(AbstractC6013p abstractC6013p) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        if (this == abstractC6013p) {
            return mo13793y();
        }
        C7116p c7116p = (C7116p) this.f26912b;
        C7116p c7116p2 = (C7116p) this.f26913c;
        C7116p c7116p3 = (C7116p) abstractC6013p.f26912b;
        C7116p c7116p4 = (C7116p) abstractC6013p.mo13786i();
        C7116p c7116p5 = (C7116p) this.f26914d[0];
        C7116p c7116p6 = (C7116p) abstractC6013p.m13811j();
        int[] iArr5 = new int[14];
        int[] iArr6 = new int[7];
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = c7116p5.f30350f;
        boolean zM21240l = AbstractC11877s7.m21240l(iArr9);
        if (zM21240l) {
            iArr = c7116p3.f30350f;
            iArr2 = c7116p4.f30350f;
        } else {
            AbstractC7088b.m15427m1(iArr9, iArr7);
            AbstractC7088b.m15432o0(iArr7, c7116p3.f30350f, iArr6);
            AbstractC7088b.m15432o0(iArr7, iArr9, iArr7);
            AbstractC7088b.m15432o0(iArr7, c7116p4.f30350f, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = c7116p6.f30350f;
        boolean zM21240l2 = AbstractC11877s7.m21240l(iArr10);
        if (zM21240l2) {
            iArr3 = c7116p.f30350f;
            iArr4 = c7116p2.f30350f;
        } else {
            AbstractC7088b.m15427m1(iArr10, iArr8);
            AbstractC7088b.m15432o0(iArr8, c7116p.f30350f, iArr5);
            AbstractC7088b.m15432o0(iArr8, iArr10, iArr8);
            AbstractC7088b.m15432o0(iArr8, c7116p2.f30350f, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[7];
        AbstractC7088b.m15357M1(iArr3, iArr, iArr11);
        AbstractC7088b.m15357M1(iArr4, iArr2, iArr6);
        boolean zM21241m = AbstractC11877s7.m21241m(iArr11);
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zM21241m) {
            return AbstractC11877s7.m21241m(iArr6) ? mo13793y() : abstractC6005h.mo13762m();
        }
        AbstractC7088b.m15427m1(iArr11, iArr7);
        int[] iArr12 = new int[7];
        AbstractC7088b.m15432o0(iArr7, iArr11, iArr12);
        AbstractC7088b.m15432o0(iArr7, iArr3, iArr7);
        AbstractC7088b.m15453v0(iArr12, iArr12);
        AbstractC11877s7.m21242n(iArr4, iArr12, iArr5);
        AbstractC7088b.m15386Y0(AbstractC11877s7.m21230b(iArr7, iArr7, iArr12), iArr12);
        C7116p c7116p7 = new C7116p(iArr8);
        AbstractC7088b.m15427m1(iArr6, iArr8);
        AbstractC7088b.m15357M1(iArr8, iArr12, iArr8);
        C7116p c7116p8 = new C7116p(iArr12);
        AbstractC7088b.m15357M1(iArr7, iArr8, iArr12);
        if ((AbstractC11877s7.m21243o(iArr12, iArr6, iArr5) != 0 || (iArr5[13] == -1 && AbstractC11949y7.m21350o(14, iArr5, AbstractC7088b.f30285t))) && AbstractC11949y7.m21340e(11, AbstractC7088b.f30286u, iArr5) != 0) {
            AbstractC11949y7.m21353r(14, 11, iArr5);
        }
        AbstractC7088b.m15350K0(iArr5, iArr12);
        C7116p c7116p9 = new C7116p(iArr11);
        if (!zM21240l) {
            AbstractC7088b.m15432o0(iArr11, iArr9, iArr11);
        }
        if (!zM21240l2) {
            AbstractC7088b.m15432o0(iArr11, iArr10, iArr11);
        }
        return new C6012o(abstractC6005h, c7116p7, c7116p8, new AbstractC5996a0[]{c7116p9}, 10);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0124  */
    /* JADX WARN: Code duplicated, block: B:46:0x0129  */
    /* JADX INFO: renamed from: B */
    private final AbstractC6013p m13796B(AbstractC6013p abstractC6013p) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i11;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        if (this == abstractC6013p) {
            return mo13793y();
        }
        C7120r c7120r = (C7120r) this.f26912b;
        C7120r c7120r2 = (C7120r) this.f26913c;
        C7120r c7120r3 = (C7120r) abstractC6013p.f26912b;
        C7120r c7120r4 = (C7120r) abstractC6013p.mo13786i();
        C7120r c7120r5 = (C7120r) this.f26914d[0];
        C7120r c7120r6 = (C7120r) abstractC6013p.m13811j();
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[16];
        int[] iArr7 = new int[8];
        int[] iArr8 = new int[8];
        int[] iArr9 = new int[8];
        int[] iArr10 = c7120r5.f30358f;
        boolean zM21276n = AbstractC11889t7.m21276n(iArr10);
        if (zM21276n) {
            iArr = c7120r3.f30358f;
            iArr2 = c7120r4.f30358f;
        } else {
            AbstractC11889t7.m21282t(iArr10, iArr5);
            AbstractC7088b.m15356M0(iArr5, iArr8);
            AbstractC7088b.m15387Z(iArr8, c7120r3.f30358f, iArr7, iArr5);
            AbstractC11889t7.m21280r(iArr8, iArr10, iArr5);
            AbstractC7088b.m15356M0(iArr5, iArr8);
            AbstractC7088b.m15387Z(iArr8, c7120r4.f30358f, iArr8, iArr5);
            iArr = iArr7;
            iArr2 = iArr8;
        }
        int[] iArr11 = c7120r6.f30358f;
        boolean zM21276n2 = AbstractC11889t7.m21276n(iArr11);
        if (zM21276n2) {
            iArr3 = c7120r.f30358f;
            iArr4 = c7120r2.f30358f;
        } else {
            AbstractC11889t7.m21282t(iArr11, iArr5);
            AbstractC7088b.m15356M0(iArr5, iArr9);
            AbstractC7088b.m15387Z(iArr9, c7120r.f30358f, iArr6, iArr5);
            AbstractC11889t7.m21280r(iArr9, iArr11, iArr5);
            AbstractC7088b.m15356M0(iArr5, iArr9);
            AbstractC7088b.m15387Z(iArr9, c7120r2.f30358f, iArr9, iArr5);
            iArr3 = iArr6;
            iArr4 = iArr9;
        }
        int[] iArr12 = new int[8];
        AbstractC7088b.m15360N1(iArr3, iArr, iArr12);
        AbstractC7088b.m15360N1(iArr4, iArr2, iArr7);
        boolean zM21278p = AbstractC11889t7.m21278p(iArr12);
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zM21278p) {
            return AbstractC11889t7.m21278p(iArr7) ? mo13793y() : abstractC6005h.mo13762m();
        }
        AbstractC11889t7.m21282t(iArr12, iArr5);
        AbstractC7088b.m15356M0(iArr5, iArr8);
        int[] iArr13 = new int[8];
        AbstractC11889t7.m21280r(iArr8, iArr12, iArr5);
        AbstractC7088b.m15356M0(iArr5, iArr13);
        AbstractC11889t7.m21280r(iArr8, iArr3, iArr5);
        AbstractC7088b.m15356M0(iArr5, iArr8);
        int[] iArr14 = AbstractC7088b.f30287v;
        if (AbstractC11949y7.m21346k(8, iArr13) != 0) {
            AbstractC11889t7.m21283u(iArr14, iArr14, iArr13);
        } else {
            AbstractC11889t7.m21283u(iArr14, iArr13, iArr13);
        }
        AbstractC11889t7.m21280r(iArr4, iArr13, iArr6);
        AbstractC7088b.m15388Z0(AbstractC11889t7.m21264b(iArr8, iArr8, iArr13), iArr13);
        C7120r c7120r7 = new C7120r(iArr9);
        AbstractC11889t7.m21282t(iArr7, iArr5);
        AbstractC7088b.m15356M0(iArr5, iArr9);
        AbstractC7088b.m15360N1(iArr9, iArr13, iArr9);
        C7120r c7120r8 = new C7120r(iArr13);
        AbstractC7088b.m15360N1(iArr8, iArr9, iArr13);
        if (AbstractC11889t7.m21281s(iArr13, iArr7, iArr6) == 0) {
            if (iArr6[15] == -1) {
                i11 = 16;
                if (AbstractC11949y7.m21350o(16, iArr6, AbstractC7088b.f30288w)) {
                }
            }
            AbstractC7088b.m15356M0(iArr6, iArr13);
            C7120r c7120r9 = new C7120r(iArr12);
            if (!zM21276n) {
                AbstractC7088b.m15387Z(iArr12, iArr10, iArr12, iArr5);
            }
            if (!zM21276n2) {
                AbstractC7088b.m15387Z(iArr12, iArr11, iArr12, iArr5);
            }
            return new C6012o(abstractC6005h, c7120r7, c7120r8, new AbstractC5996a0[]{c7120r9}, 11);
        }
        i11 = 16;
        if (AbstractC11949y7.m21340e(10, AbstractC7088b.f30289x, iArr6) != 0) {
            AbstractC11949y7.m21353r(i11, 10, iArr6);
        }
        AbstractC7088b.m15356M0(iArr6, iArr13);
        C7120r c7120r10 = new C7120r(iArr12);
        if (!zM21276n) {
            AbstractC7088b.m15387Z(iArr12, iArr10, iArr12, iArr5);
        }
        if (!zM21276n2) {
            AbstractC7088b.m15387Z(iArr12, iArr11, iArr12, iArr5);
        }
        return new C6012o(abstractC6005h, c7120r7, c7120r8, new AbstractC5996a0[]{c7120r10}, 11);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x011e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX INFO: renamed from: C */
    private final AbstractC6013p m13797C(AbstractC6013p abstractC6013p) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i11;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        if (this == abstractC6013p) {
            return mo13793y();
        }
        C7124t c7124t = (C7124t) this.f26912b;
        C7124t c7124t2 = (C7124t) this.f26913c;
        C7124t c7124t3 = (C7124t) abstractC6013p.f26912b;
        C7124t c7124t4 = (C7124t) abstractC6013p.mo13786i();
        C7124t c7124t5 = (C7124t) this.f26914d[0];
        C7124t c7124t6 = (C7124t) abstractC6013p.m13811j();
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[16];
        int[] iArr7 = new int[8];
        int[] iArr8 = new int[8];
        int[] iArr9 = new int[8];
        int[] iArr10 = c7124t5.f30367f;
        boolean zM21276n = AbstractC11889t7.m21276n(iArr10);
        if (zM21276n) {
            iArr = c7124t3.f30367f;
            iArr2 = c7124t4.f30367f;
        } else {
            AbstractC11889t7.m21282t(iArr10, iArr5);
            AbstractC7088b.m15362O0(iArr5, iArr8);
            AbstractC7088b.m15396c0(iArr8, c7124t3.f30367f, iArr7, iArr5);
            AbstractC11889t7.m21280r(iArr8, iArr10, iArr5);
            AbstractC7088b.m15362O0(iArr5, iArr8);
            AbstractC7088b.m15396c0(iArr8, c7124t4.f30367f, iArr8, iArr5);
            iArr = iArr7;
            iArr2 = iArr8;
        }
        int[] iArr11 = c7124t6.f30367f;
        boolean zM21276n2 = AbstractC11889t7.m21276n(iArr11);
        if (zM21276n2) {
            iArr3 = c7124t.f30367f;
            iArr4 = c7124t2.f30367f;
        } else {
            AbstractC11889t7.m21282t(iArr11, iArr5);
            AbstractC7088b.m15362O0(iArr5, iArr9);
            AbstractC7088b.m15396c0(iArr9, c7124t.f30367f, iArr6, iArr5);
            AbstractC11889t7.m21280r(iArr9, iArr11, iArr5);
            AbstractC7088b.m15362O0(iArr5, iArr9);
            AbstractC7088b.m15396c0(iArr9, c7124t2.f30367f, iArr9, iArr5);
            iArr3 = iArr6;
            iArr4 = iArr9;
        }
        int[] iArr12 = new int[8];
        AbstractC7088b.m15363O1(iArr3, iArr, iArr12);
        AbstractC7088b.m15363O1(iArr4, iArr2, iArr7);
        boolean zM21278p = AbstractC11889t7.m21278p(iArr12);
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zM21278p) {
            return AbstractC11889t7.m21278p(iArr7) ? mo13793y() : abstractC6005h.mo13762m();
        }
        AbstractC11889t7.m21282t(iArr12, iArr5);
        AbstractC7088b.m15362O0(iArr5, iArr8);
        int[] iArr13 = new int[8];
        AbstractC11889t7.m21280r(iArr8, iArr12, iArr5);
        AbstractC7088b.m15362O0(iArr5, iArr13);
        AbstractC11889t7.m21280r(iArr8, iArr3, iArr5);
        AbstractC7088b.m15362O0(iArr5, iArr8);
        int[] iArr14 = AbstractC7088b.f30290y;
        if (AbstractC11949y7.m21346k(8, iArr13) != 0) {
            AbstractC11889t7.m21283u(iArr14, iArr14, iArr13);
        } else {
            AbstractC11889t7.m21283u(iArr14, iArr13, iArr13);
        }
        AbstractC11889t7.m21280r(iArr4, iArr13, iArr6);
        AbstractC7088b.m15391a1(AbstractC11889t7.m21264b(iArr8, iArr8, iArr13), iArr13);
        C7124t c7124t7 = new C7124t(iArr9);
        AbstractC11889t7.m21282t(iArr7, iArr5);
        AbstractC7088b.m15362O0(iArr5, iArr9);
        AbstractC7088b.m15363O1(iArr9, iArr13, iArr9);
        C7124t c7124t8 = new C7124t(iArr13);
        AbstractC7088b.m15363O1(iArr8, iArr9, iArr13);
        int[] iArr15 = AbstractC7088b.f30291z;
        if (AbstractC11889t7.m21281s(iArr13, iArr7, iArr6) == 0) {
            if ((iArr6[15] >>> 1) >= Integer.MAX_VALUE) {
                i11 = 16;
                if (AbstractC11949y7.m21350o(16, iArr6, iArr15)) {
                }
            }
            AbstractC7088b.m15362O0(iArr6, iArr13);
            C7124t c7124t9 = new C7124t(iArr12);
            if (!zM21276n) {
                AbstractC7088b.m15396c0(iArr12, iArr10, iArr12, iArr5);
            }
            if (!zM21276n2) {
                AbstractC7088b.m15396c0(iArr12, iArr11, iArr12, iArr5);
            }
            return new C6012o(abstractC6005h, c7124t7, c7124t8, new AbstractC5996a0[]{c7124t9}, 12);
        }
        i11 = 16;
        AbstractC11949y7.m21334D(i11, iArr15, iArr6);
        AbstractC7088b.m15362O0(iArr6, iArr13);
        C7124t c7124t10 = new C7124t(iArr12);
        if (!zM21276n) {
            AbstractC7088b.m15396c0(iArr12, iArr10, iArr12, iArr5);
        }
        if (!zM21276n2) {
            AbstractC7088b.m15396c0(iArr12, iArr11, iArr12, iArr5);
        }
        return new C6012o(abstractC6005h, c7124t7, c7124t8, new AbstractC5996a0[]{c7124t10}, 12);
    }

    /* JADX INFO: renamed from: D */
    private final AbstractC6013p m13798D(AbstractC6013p abstractC6013p) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (m13813l()) {
            return abstractC6013p;
        }
        if (abstractC6013p.m13813l()) {
            return this;
        }
        if (this == abstractC6013p) {
            return mo13793y();
        }
        C7128v c7128v = (C7128v) this.f26912b;
        C7128v c7128v2 = (C7128v) this.f26913c;
        C7128v c7128v3 = (C7128v) abstractC6013p.f26912b;
        C7128v c7128v4 = (C7128v) abstractC6013p.mo13786i();
        C7128v c7128v5 = (C7128v) this.f26914d[0];
        C7128v c7128v6 = (C7128v) abstractC6013p.m13811j();
        int[] iArr5 = new int[24];
        int[] iArr6 = new int[24];
        int[] iArr7 = new int[24];
        int[] iArr8 = new int[12];
        int[] iArr9 = new int[12];
        boolean zMo13739s = c7128v5.mo13739s();
        int[] iArr10 = c7128v5.f30375f;
        if (zMo13739s) {
            iArr = c7128v3.f30375f;
            iArr2 = c7128v4.f30375f;
        } else {
            AbstractC11913v7.m21306b(iArr10, iArr5);
            AbstractC7088b.m15368Q0(iArr5, iArr8);
            AbstractC7088b.m15405f0(iArr8, c7128v3.f30375f, iArr7, iArr5);
            AbstractC11913v7.m21305a(iArr8, iArr10, iArr5);
            AbstractC7088b.m15368Q0(iArr5, iArr8);
            AbstractC7088b.m15405f0(iArr8, c7128v4.f30375f, iArr8, iArr5);
            iArr = iArr7;
            iArr2 = iArr8;
        }
        boolean zMo13739s2 = c7128v6.mo13739s();
        int[] iArr11 = c7128v6.f30375f;
        if (zMo13739s2) {
            iArr3 = c7128v.f30375f;
            iArr4 = c7128v2.f30375f;
        } else {
            AbstractC11913v7.m21306b(iArr11, iArr5);
            AbstractC7088b.m15368Q0(iArr5, iArr9);
            AbstractC7088b.m15405f0(iArr9, c7128v.f30375f, iArr6, iArr5);
            AbstractC11913v7.m21305a(iArr9, iArr11, iArr5);
            AbstractC7088b.m15368Q0(iArr5, iArr9);
            AbstractC7088b.m15405f0(iArr9, c7128v2.f30375f, iArr9, iArr5);
            iArr3 = iArr6;
            iArr4 = iArr9;
        }
        int[] iArr12 = new int[12];
        AbstractC7088b.m15366P1(iArr3, iArr, iArr12);
        int[] iArr13 = new int[12];
        AbstractC7088b.m15366P1(iArr4, iArr2, iArr13);
        boolean zM21356u = AbstractC11949y7.m21356u(12, iArr12);
        AbstractC6005h abstractC6005h = this.f26911a;
        if (zM21356u) {
            return AbstractC11949y7.m21356u(12, iArr13) ? mo13793y() : abstractC6005h.mo13762m();
        }
        AbstractC11913v7.m21306b(iArr12, iArr5);
        AbstractC7088b.m15368Q0(iArr5, iArr8);
        int[] iArr14 = new int[12];
        AbstractC11913v7.m21305a(iArr8, iArr12, iArr5);
        AbstractC7088b.m15368Q0(iArr5, iArr14);
        AbstractC7088b.m15405f0(iArr8, iArr3, iArr8, iArr5);
        int[] iArr15 = AbstractC7088b.f30258A;
        if (AbstractC11949y7.m21346k(12, iArr14) != 0) {
            AbstractC11949y7.m21331A(12, iArr15, iArr15, iArr14);
        } else {
            AbstractC11949y7.m21331A(12, iArr15, iArr14, iArr14);
        }
        AbstractC11913v7.m21305a(iArr4, iArr14, iArr6);
        AbstractC7088b.m15394b1(AbstractC11949y7.m21338c(12, iArr8, iArr8, iArr14), iArr14);
        C7128v c7128v7 = new C7128v(iArr9);
        AbstractC11913v7.m21306b(iArr13, iArr5);
        AbstractC7088b.m15368Q0(iArr5, iArr9);
        AbstractC7088b.m15366P1(iArr9, iArr14, iArr9);
        C7128v c7128v8 = new C7128v(iArr14);
        AbstractC7088b.m15366P1(iArr8, iArr9, iArr14);
        AbstractC11913v7.m21305a(iArr14, iArr13, iArr7);
        if ((AbstractC11949y7.m21336a(24, iArr6, iArr7, iArr6) != 0 || (iArr6[23] == -1 && AbstractC11949y7.m21350o(24, iArr6, AbstractC7088b.f30259B))) && AbstractC11949y7.m21340e(17, AbstractC7088b.f30260C, iArr6) != 0) {
            AbstractC11949y7.m21353r(24, 17, iArr6);
        }
        AbstractC7088b.m15368Q0(iArr6, iArr14);
        C7128v c7128v9 = new C7128v(iArr12);
        if (!zMo13739s) {
            AbstractC7088b.m15405f0(iArr12, iArr10, iArr12, iArr5);
        }
        if (!zMo13739s2) {
            AbstractC7088b.m15405f0(iArr12, iArr11, iArr12, iArr5);
        }
        return new C6012o(abstractC6005h, c7128v7, c7128v8, new AbstractC5996a0[]{c7128v9}, 13);
    }

    /* JADX INFO: renamed from: E */
    public AbstractC5996a0 m13799E(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        AbstractC5996a0 abstractC5996a2 = this.f26911a.f26891b;
        if (abstractC5996a2.mo13740t() || abstractC5996a0.mo13739s()) {
            return abstractC5996a2;
        }
        if (abstractC5996a1 == null) {
            abstractC5996a1 = abstractC5996a0.mo13724F();
        }
        AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a1.mo13724F();
        AbstractC5996a0 abstractC5996a0Mo13722B = abstractC5996a2.mo13722B();
        return abstractC5996a0Mo13722B.mo13732c() < abstractC5996a2.mo13732c() ? abstractC5996a0Mo13724F.mo13744x(abstractC5996a0Mo13722B).mo13722B() : abstractC5996a0Mo13724F.mo13744x(abstractC5996a2);
    }

    /* JADX INFO: renamed from: F */
    public C6316d m13800F(C6316d c6316d, int[] iArr) {
        C6316d c6316d2 = (C6316d) this.f26911a.f26891b;
        if (AbstractC11889t7.m21276n(c6316d.f27934f)) {
            return c6316d2;
        }
        C6316d c6316d3 = new C6316d(4);
        int[] iArr2 = new int[8];
        c6316d3.f27934f = iArr2;
        if (iArr == null) {
            AbstractC6315c.m14148d(c6316d.f27934f, iArr2);
            iArr = iArr2;
        }
        AbstractC6315c.m14148d(iArr, iArr2);
        AbstractC6315c.m14145a(iArr2, c6316d2.f27934f, iArr2);
        return c6316d3;
    }

    /* JADX INFO: renamed from: G */
    public AbstractC5996a0 m13801G() {
        AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
        AbstractC5996a0 abstractC5996a0 = abstractC5996a0Arr[1];
        if (abstractC5996a0 != null) {
            return abstractC5996a0;
        }
        AbstractC5996a0 abstractC5996a0M13799E = m13799E(abstractC5996a0Arr[0], null);
        abstractC5996a0Arr[1] = abstractC5996a0M13799E;
        return abstractC5996a0M13799E;
    }

    /* JADX INFO: renamed from: H */
    public C6012o m13802H(boolean z9) {
        AbstractC5996a0 abstractC5996a0Mo13730a;
        AbstractC5996a0 abstractC5996a0 = this.f26914d[0];
        AbstractC5996a0 abstractC5996a0M13801G = m13801G();
        AbstractC5996a0 abstractC5996a1 = this.f26912b;
        AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a1.mo13724F();
        AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13724F.mo13730a(abstractC5996a0Mo13724F).mo13730a(abstractC5996a0Mo13724F).mo13730a(abstractC5996a0M13801G);
        AbstractC5996a0 abstractC5996a2 = this.f26913c;
        AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a2.mo13730a(abstractC5996a2);
        AbstractC5996a0 abstractC5996a0Mo13744x = abstractC5996a0Mo13730a3.mo13744x(abstractC5996a2);
        AbstractC5996a0 abstractC5996a0Mo13744x2 = abstractC5996a1.mo13744x(abstractC5996a0Mo13744x);
        AbstractC5996a0 abstractC5996a0Mo13730a4 = abstractC5996a0Mo13744x2.mo13730a(abstractC5996a0Mo13744x2);
        AbstractC5996a0 abstractC5996a0Mo13727I = abstractC5996a0Mo13730a2.mo13724F().mo13727I(abstractC5996a0Mo13730a4.mo13730a(abstractC5996a0Mo13730a4));
        AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a0Mo13744x.mo13724F();
        AbstractC5996a0 abstractC5996a0Mo13730a5 = abstractC5996a0Mo13724F2.mo13730a(abstractC5996a0Mo13724F2);
        AbstractC5996a0 abstractC5996a0Mo13727I2 = abstractC5996a0Mo13730a2.mo13744x(abstractC5996a0Mo13730a4.mo13727I(abstractC5996a0Mo13727I)).mo13727I(abstractC5996a0Mo13730a5);
        if (z9) {
            AbstractC5996a0 abstractC5996a0Mo13744x3 = abstractC5996a0Mo13730a5.mo13744x(abstractC5996a0M13801G);
            abstractC5996a0Mo13730a = abstractC5996a0Mo13744x3.mo13730a(abstractC5996a0Mo13744x3);
        } else {
            abstractC5996a0Mo13730a = null;
        }
        if (!abstractC5996a0.mo13739s()) {
            abstractC5996a0Mo13730a3 = abstractC5996a0Mo13730a3.mo13744x(abstractC5996a0);
        }
        return new C6012o(this.f26911a, abstractC5996a0Mo13727I, abstractC5996a0Mo13727I2, new AbstractC5996a0[]{abstractC5996a0Mo13730a3, abstractC5996a0Mo13730a}, 0);
    }

    /* JADX INFO: renamed from: I */
    public C6012o m13803I(boolean z9) {
        C6316d c6316d;
        C6316d c6316d2 = (C6316d) this.f26912b;
        C6316d c6316d3 = (C6316d) this.f26913c;
        AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
        AbstractC5996a0 abstractC5996a0 = abstractC5996a0Arr[0];
        C6316d c6316d4 = (C6316d) abstractC5996a0;
        C6316d c6316dM13800F = (C6316d) abstractC5996a0Arr[1];
        if (c6316dM13800F == null) {
            c6316dM13800F = m13800F((C6316d) abstractC5996a0, null);
            abstractC5996a0Arr[1] = c6316dM13800F;
        }
        int[] iArr = {(int) j, (int) j, (int) j, (int) j, (int) j, (int) j, (int) j, (int) j};
        AbstractC6315c.m14148d(c6316d2.f27934f, iArr);
        int iM21264b = AbstractC11889t7.m21264b(iArr, iArr, iArr);
        int[] iArr2 = c6316dM13800F.f27934f;
        long j11 = (((long) iArr2[0]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr[0]) & SeslTokenColorPrimitives.basic_token_gray_white);
        long j12 = (((long) iArr2[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr[1]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j11 >>> 32);
        long j13 = (((long) iArr2[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr[2]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j12 >>> 32);
        long j14 = (((long) iArr2[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr[3]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j13 >>> 32);
        long j15 = (((long) iArr2[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr[4]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j14 >>> 32);
        long j16 = (((long) iArr2[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr[5]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j15 >>> 32);
        long j17 = (((long) iArr2[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr[6]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j16 >>> 32);
        long j18 = (((long) iArr2[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) iArr[7]) & SeslTokenColorPrimitives.basic_token_gray_white) + (j17 >>> 32);
        AbstractC6315c.m14147c(iM21264b + ((int) (j18 >>> 32)), iArr);
        int[] iArr3 = new int[8];
        AbstractC6315c.m14152h(c6316d3.f27934f, iArr3);
        int[] iArr4 = new int[8];
        AbstractC6315c.m14145a(iArr3, c6316d3.f27934f, iArr4);
        int[] iArr5 = new int[8];
        AbstractC6315c.m14145a(iArr4, c6316d2.f27934f, iArr5);
        AbstractC6315c.m14152h(iArr5, iArr5);
        int[] iArr6 = new int[8];
        AbstractC6315c.m14148d(iArr4, iArr6);
        AbstractC6315c.m14152h(iArr6, iArr6);
        C6316d c6316d5 = new C6316d(iArr4);
        AbstractC6315c.m14148d(iArr, iArr4);
        AbstractC6315c.m14151g(iArr4, iArr5, iArr4);
        AbstractC6315c.m14151g(iArr4, iArr5, iArr4);
        C6316d c6316d6 = new C6316d(iArr5);
        AbstractC6315c.m14151g(iArr5, iArr4, iArr5);
        AbstractC6315c.m14145a(iArr5, iArr, iArr5);
        AbstractC6315c.m14151g(iArr5, iArr6, iArr5);
        C6316d c6316d7 = new C6316d(iArr3);
        if (!AbstractC11889t7.m21276n(c6316d4.f27934f)) {
            AbstractC6315c.m14145a(iArr3, c6316d4.f27934f, iArr3);
        }
        if (z9) {
            c6316d = new C6316d(iArr6);
            AbstractC6315c.m14145a(iArr6, c6316dM13800F.f27934f, iArr6);
            AbstractC6315c.m14152h(iArr6, iArr6);
        } else {
            c6316d = null;
        }
        return new C6012o(this.f26911a, c6316d5, c6316d6, new AbstractC5996a0[]{c6316d7, c6316d}, 1);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: a */
    public final j20.AbstractC6013p mo13783a(j20.AbstractC6013p r39) {
        /*
            Method dump skipped, instruction units count: 3662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j20.C6012o.mo13783a(j20.p):j20.p");
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: c */
    public final AbstractC6013p mo13784c() {
        switch (this.f26909g) {
            case 0:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 0);
            case 1:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 1);
            case 2:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 2);
            case 3:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 3);
            case 4:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 4);
            case 5:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 5);
            case 6:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 6);
            case 7:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 7);
            case 8:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 8);
            case 9:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 9);
            case 10:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 10);
            case 11:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 11);
            case 12:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 12);
            case 13:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 13);
            default:
                m13806b();
                return new C6012o(null, this.f26912b, m13808e(), 14);
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: f */
    public final boolean mo13785f() {
        return m13808e().mo13728K();
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: o */
    public final AbstractC6013p mo13787o() {
        switch (this.f26909g) {
            case 0:
                if (m13813l()) {
                    return this;
                }
                AbstractC6005h abstractC6005h = this.f26911a;
                int i11 = abstractC6005h.f26895f;
                AbstractC5996a0 abstractC5996a0 = this.f26913c;
                AbstractC5996a0 abstractC5996a1 = this.f26912b;
                return i11 != 0 ? new C6012o(abstractC6005h, abstractC5996a1, abstractC5996a0.mo13722B(), this.f26914d, 0) : new C6012o(abstractC6005h, abstractC5996a1, abstractC5996a0.mo13722B(), 0);
            case 1:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 1);
            case 2:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 2);
            case 3:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 3);
            case 4:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 4);
            case 5:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 5);
            case 6:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 6);
            case 7:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 7);
            case 8:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 8);
            case 9:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 9);
            case 10:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 10);
            case 11:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 11);
            case 12:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 12);
            case 13:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 13);
            default:
                if (m13813l()) {
                    return this;
                }
                return new C6012o(this.f26911a, this.f26912b, this.f26913c.mo13722B(), this.f26914d, 14);
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: r */
    public final boolean mo13788r() {
        AbstractC6005h abstractC6005h = this.f26911a;
        AbstractC5996a0 abstractC5996a0Mo13744x = abstractC6005h.f26891b;
        AbstractC5996a0 abstractC5996a0Mo13744x2 = abstractC6005h.f26892c;
        AbstractC5996a0 abstractC5996a0Mo13724F = this.f26913c.mo13724F();
        int iM13809g = m13809g();
        if (iM13809g != 0) {
            AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
            if (iM13809g == 1) {
                AbstractC5996a0 abstractC5996a0 = abstractC5996a0Arr[0];
                if (!abstractC5996a0.mo13739s()) {
                    AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a0.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13744x3 = abstractC5996a0.mo13744x(abstractC5996a0Mo13724F2);
                    abstractC5996a0Mo13724F = abstractC5996a0Mo13724F.mo13744x(abstractC5996a0);
                    abstractC5996a0Mo13744x = abstractC5996a0Mo13744x.mo13744x(abstractC5996a0Mo13724F2);
                    abstractC5996a0Mo13744x2 = abstractC5996a0Mo13744x2.mo13744x(abstractC5996a0Mo13744x3);
                }
            } else {
                if (iM13809g != 2 && iM13809g != 3 && iM13809g != 4) {
                    throw new IllegalStateException("unsupported coordinate system");
                }
                AbstractC5996a0 abstractC5996a1 = abstractC5996a0Arr[0];
                if (!abstractC5996a1.mo13739s()) {
                    AbstractC5996a0 abstractC5996a0Mo13724F3 = abstractC5996a1.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13724F4 = abstractC5996a0Mo13724F3.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13744x4 = abstractC5996a0Mo13724F3.mo13744x(abstractC5996a0Mo13724F4);
                    abstractC5996a0Mo13744x = abstractC5996a0Mo13744x.mo13744x(abstractC5996a0Mo13724F4);
                    abstractC5996a0Mo13744x2 = abstractC5996a0Mo13744x2.mo13744x(abstractC5996a0Mo13744x4);
                }
            }
        }
        AbstractC5996a0 abstractC5996a2 = this.f26912b;
        return abstractC5996a0Mo13724F.equals(abstractC5996a2.mo13724F().mo13730a(abstractC5996a0Mo13744x).mo13744x(abstractC5996a2).mo13730a(abstractC5996a0Mo13744x2));
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: v */
    public final AbstractC6013p mo13792v(AbstractC6013p abstractC6013p) {
        return abstractC6013p.m13813l() ? this : mo13783a(abstractC6013p.mo13787o());
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: w */
    public final AbstractC6013p mo13804w() {
        switch (this.f26909g) {
            case 0:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0 = this.f26913c;
                if (abstractC5996a0.mo13740t()) {
                    return this;
                }
                AbstractC6005h abstractC6005h = this.f26911a;
                int i11 = abstractC6005h.f26895f;
                if (i11 != 0) {
                    return i11 != 4 ? mo13793y().mo13783a(this) : m13802H(false).mo13783a(this);
                }
                AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0.mo13730a(abstractC5996a0);
                AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13730a.mo13724F();
                AbstractC5996a0 abstractC5996a1 = this.f26912b;
                AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a1.mo13724F();
                AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13724F2.mo13730a(abstractC5996a0Mo13724F2).mo13730a(abstractC5996a0Mo13724F2).mo13730a(abstractC6005h.f26891b);
                AbstractC5996a0 abstractC5996a0Mo13727I = abstractC5996a1.mo13730a(abstractC5996a1).mo13730a(abstractC5996a1).mo13744x(abstractC5996a0Mo13724F).mo13727I(abstractC5996a0Mo13730a2.mo13724F());
                if (abstractC5996a0Mo13727I.mo13740t()) {
                    return abstractC6005h.mo13762m();
                }
                AbstractC5996a0 abstractC5996a0Mo13738q = abstractC5996a0Mo13727I.mo13744x(abstractC5996a0Mo13730a).mo13738q();
                AbstractC5996a0 abstractC5996a0Mo13744x = abstractC5996a0Mo13727I.mo13744x(abstractC5996a0Mo13738q).mo13744x(abstractC5996a0Mo13730a2);
                AbstractC5996a0 abstractC5996a0Mo13727I2 = abstractC5996a0Mo13724F.mo13724F().mo13744x(abstractC5996a0Mo13738q).mo13727I(abstractC5996a0Mo13744x);
                AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13727I2.mo13727I(abstractC5996a0Mo13744x).mo13744x(abstractC5996a0Mo13744x.mo13730a(abstractC5996a0Mo13727I2)).mo13730a(abstractC5996a1);
                return new C6012o(abstractC6005h, abstractC5996a0Mo13730a3, abstractC5996a1.mo13727I(abstractC5996a0Mo13730a3).mo13744x(abstractC5996a0Mo13727I2).mo13727I(abstractC5996a0), 0);
            case 1:
                return (m13813l() || this.f26913c.mo13740t()) ? this : m13803I(false).mo13783a(this);
            case 2:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 3:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 4:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 5:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 6:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 7:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 8:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 9:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 10:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 11:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 12:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            case 13:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
            default:
                return (m13813l() || this.f26913c.mo13740t()) ? this : mo13793y().mo13783a(this);
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: x */
    public AbstractC6013p mo13805x(int i11) {
        C6012o c6012o;
        AbstractC5996a0 abstractC5996a0Mo13724F;
        switch (this.f26909g) {
            case 0:
                if (i11 < 0) {
                    throw new IllegalArgumentException("'e' cannot be negative");
                }
                if (i11 == 0 || m13813l()) {
                    return this;
                }
                if (i11 == 1) {
                    return mo13793y();
                }
                AbstractC5996a0 abstractC5996a0Mo13744x = this.f26913c;
                boolean zMo13740t = abstractC5996a0Mo13744x.mo13740t();
                AbstractC6005h abstractC6005h = this.f26911a;
                if (!zMo13740t) {
                    int i12 = abstractC6005h.f26895f;
                    AbstractC5996a0 abstractC5996a0Mo13730a = abstractC6005h.f26891b;
                    AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
                    int i13 = 0;
                    AbstractC5996a0 abstractC5996a0Mo13760j = abstractC5996a0Arr.length < 1 ? abstractC6005h.mo13760j(InterfaceC5995a.f26860y0) : abstractC5996a0Arr[0];
                    boolean zMo13739s = abstractC5996a0Mo13760j.mo13739s();
                    AbstractC5996a0 abstractC5996a0Mo13744x2 = this.f26912b;
                    if (!zMo13739s && i12 != 0) {
                        if (i12 == 1) {
                            abstractC5996a0Mo13724F = abstractC5996a0Mo13760j.mo13724F();
                            abstractC5996a0Mo13744x2 = abstractC5996a0Mo13744x2.mo13744x(abstractC5996a0Mo13760j);
                            abstractC5996a0Mo13744x = abstractC5996a0Mo13744x.mo13744x(abstractC5996a0Mo13724F);
                        } else if (i12 == 2) {
                            abstractC5996a0Mo13724F = null;
                        } else {
                            if (i12 != 4) {
                                throw new IllegalStateException("unsupported coordinate system");
                            }
                            abstractC5996a0Mo13730a = m13801G();
                        }
                        abstractC5996a0Mo13730a = m13799E(abstractC5996a0Mo13760j, abstractC5996a0Mo13724F);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13727I = abstractC5996a0Mo13744x;
                    while (i13 < i11) {
                        if (!abstractC5996a0Mo13727I.mo13740t()) {
                            AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a0Mo13744x2.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13724F2.mo13730a(abstractC5996a0Mo13724F2).mo13730a(abstractC5996a0Mo13724F2);
                            AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13727I.mo13730a(abstractC5996a0Mo13727I);
                            AbstractC5996a0 abstractC5996a0Mo13744x3 = abstractC5996a0Mo13730a3.mo13744x(abstractC5996a0Mo13727I);
                            AbstractC5996a0 abstractC5996a0Mo13744x4 = abstractC5996a0Mo13744x2.mo13744x(abstractC5996a0Mo13744x3);
                            AbstractC5996a0 abstractC5996a0Mo13730a4 = abstractC5996a0Mo13744x4.mo13730a(abstractC5996a0Mo13744x4);
                            AbstractC5996a0 abstractC5996a0Mo13724F3 = abstractC5996a0Mo13744x3.mo13724F();
                            AbstractC5996a0 abstractC5996a0Mo13730a5 = abstractC5996a0Mo13724F3.mo13730a(abstractC5996a0Mo13724F3);
                            if (!abstractC5996a0Mo13730a.mo13740t()) {
                                abstractC5996a0Mo13730a2 = abstractC5996a0Mo13730a2.mo13730a(abstractC5996a0Mo13730a);
                                AbstractC5996a0 abstractC5996a0Mo13744x5 = abstractC5996a0Mo13730a5.mo13744x(abstractC5996a0Mo13730a);
                                abstractC5996a0Mo13730a = abstractC5996a0Mo13744x5.mo13730a(abstractC5996a0Mo13744x5);
                            }
                            AbstractC5996a0 abstractC5996a0Mo13727I2 = abstractC5996a0Mo13730a2.mo13724F().mo13727I(abstractC5996a0Mo13730a4.mo13730a(abstractC5996a0Mo13730a4));
                            abstractC5996a0Mo13727I = abstractC5996a0Mo13730a2.mo13744x(abstractC5996a0Mo13730a4.mo13727I(abstractC5996a0Mo13727I2)).mo13727I(abstractC5996a0Mo13730a5);
                            abstractC5996a0Mo13760j = abstractC5996a0Mo13760j.mo13739s() ? abstractC5996a0Mo13730a3 : abstractC5996a0Mo13730a3.mo13744x(abstractC5996a0Mo13760j);
                            i13++;
                            abstractC5996a0Mo13744x2 = abstractC5996a0Mo13727I2;
                        }
                    }
                    if (i12 == 0) {
                        AbstractC5996a0 abstractC5996a0Mo13738q = abstractC5996a0Mo13760j.mo13738q();
                        AbstractC5996a0 abstractC5996a0Mo13724F4 = abstractC5996a0Mo13738q.mo13724F();
                        return new C6012o(abstractC6005h, abstractC5996a0Mo13744x2.mo13744x(abstractC5996a0Mo13724F4), abstractC5996a0Mo13727I.mo13744x(abstractC5996a0Mo13724F4.mo13744x(abstractC5996a0Mo13738q)), 0);
                    }
                    if (i12 == 1) {
                        AbstractC5996a0 abstractC5996a0 = abstractC5996a0Mo13760j;
                        c6012o = new C6012o(abstractC6005h, abstractC5996a0Mo13744x2.mo13744x(abstractC5996a0), abstractC5996a0Mo13727I, new AbstractC5996a0[]{abstractC5996a0.mo13744x(abstractC5996a0.mo13724F())}, 0);
                    } else {
                        if (i12 != 2) {
                            if (i12 == 4) {
                                return new C6012o(abstractC6005h, abstractC5996a0Mo13744x2, abstractC5996a0Mo13727I, new AbstractC5996a0[]{abstractC5996a0Mo13760j, abstractC5996a0Mo13730a}, 0);
                            }
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                        c6012o = new C6012o(abstractC6005h, abstractC5996a0Mo13744x2, abstractC5996a0Mo13727I, new AbstractC5996a0[]{abstractC5996a0Mo13760j}, 0);
                    }
                    return c6012o;
                }
                return abstractC6005h.mo13762m();
            default:
                return super.mo13805x(i11);
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: y */
    public final AbstractC6013p mo13793y() {
        C6012o c6012o;
        AbstractC5996a0 abstractC5996a0Mo13727I;
        AbstractC5996a0 abstractC5996a0Mo13744x;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5;
        int[] iArr6;
        int[] iArr7;
        int[] iArr8;
        int[] iArr9;
        switch (this.f26909g) {
            case 0:
                if (m13813l()) {
                    return this;
                }
                AbstractC5996a0 abstractC5996a0 = this.f26913c;
                boolean zMo13740t = abstractC5996a0.mo13740t();
                AbstractC6005h abstractC6005h = this.f26911a;
                if (zMo13740t) {
                    return abstractC6005h.mo13762m();
                }
                int i11 = abstractC6005h.f26895f;
                AbstractC5996a0 abstractC5996a1 = this.f26912b;
                if (i11 == 0) {
                    AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a1.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13733f = abstractC5996a0Mo13724F.mo13730a(abstractC5996a0Mo13724F).mo13730a(abstractC5996a0Mo13724F).mo13730a(abstractC6005h.f26891b).mo13733f(abstractC5996a0.mo13730a(abstractC5996a0));
                    AbstractC5996a0 abstractC5996a0Mo13727I2 = abstractC5996a0Mo13733f.mo13724F().mo13727I(abstractC5996a1.mo13730a(abstractC5996a1));
                    return new C6012o(abstractC6005h, abstractC5996a0Mo13727I2, abstractC5996a0Mo13733f.mo13744x(abstractC5996a1.mo13727I(abstractC5996a0Mo13727I2)).mo13727I(abstractC5996a0), 0);
                }
                AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
                if (i11 == 1) {
                    AbstractC5996a0 abstractC5996a2 = abstractC5996a0Arr[0];
                    boolean zMo13739s = abstractC5996a2.mo13739s();
                    AbstractC5996a0 abstractC5996a0Mo13744x2 = abstractC6005h.f26891b;
                    if (!abstractC5996a0Mo13744x2.mo13740t() && !zMo13739s) {
                        abstractC5996a0Mo13744x2 = abstractC5996a0Mo13744x2.mo13744x(abstractC5996a2.mo13724F());
                    }
                    AbstractC5996a0 abstractC5996a0Mo13724F2 = abstractC5996a1.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0Mo13744x2.mo13730a(abstractC5996a0Mo13724F2.mo13730a(abstractC5996a0Mo13724F2).mo13730a(abstractC5996a0Mo13724F2));
                    AbstractC5996a0 abstractC5996a0Mo13744x3 = zMo13739s ? abstractC5996a0 : abstractC5996a0.mo13744x(abstractC5996a2);
                    AbstractC5996a0 abstractC5996a0Mo13724F3 = zMo13739s ? abstractC5996a0.mo13724F() : abstractC5996a0Mo13744x3.mo13744x(abstractC5996a0);
                    AbstractC5996a0 abstractC5996a0Mo13744x4 = abstractC5996a1.mo13744x(abstractC5996a0Mo13724F3);
                    AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13744x4.mo13730a(abstractC5996a0Mo13744x4);
                    AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13730a2.mo13730a(abstractC5996a0Mo13730a2);
                    AbstractC5996a0 abstractC5996a0Mo13727I3 = abstractC5996a0Mo13730a.mo13724F().mo13727I(abstractC5996a0Mo13730a3.mo13730a(abstractC5996a0Mo13730a3));
                    AbstractC5996a0 abstractC5996a0Mo13730a4 = abstractC5996a0Mo13744x3.mo13730a(abstractC5996a0Mo13744x3);
                    AbstractC5996a0 abstractC5996a0Mo13744x5 = abstractC5996a0Mo13727I3.mo13744x(abstractC5996a0Mo13730a4);
                    AbstractC5996a0 abstractC5996a0Mo13730a5 = abstractC5996a0Mo13724F3.mo13730a(abstractC5996a0Mo13724F3);
                    AbstractC5996a0 abstractC5996a0Mo13744x6 = abstractC5996a0Mo13730a3.mo13727I(abstractC5996a0Mo13727I3).mo13744x(abstractC5996a0Mo13730a);
                    AbstractC5996a0 abstractC5996a0Mo13724F4 = abstractC5996a0Mo13730a5.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13727I4 = abstractC5996a0Mo13744x6.mo13727I(abstractC5996a0Mo13724F4.mo13730a(abstractC5996a0Mo13724F4));
                    AbstractC5996a0 abstractC5996a0Mo13730a6 = zMo13739s ? abstractC5996a0Mo13730a5.mo13730a(abstractC5996a0Mo13730a5) : abstractC5996a0Mo13730a4.mo13724F();
                    c6012o = new C6012o(abstractC6005h, abstractC5996a0Mo13744x5, abstractC5996a0Mo13727I4, new AbstractC5996a0[]{abstractC5996a0Mo13730a6.mo13730a(abstractC5996a0Mo13730a6).mo13744x(abstractC5996a0Mo13744x3)}, 0);
                } else {
                    if (i11 != 2) {
                        if (i11 == 4) {
                            return m13802H(true);
                        }
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    AbstractC5996a0 abstractC5996a3 = abstractC5996a0Arr[0];
                    boolean zMo13739s2 = abstractC5996a3.mo13739s();
                    AbstractC5996a0 abstractC5996a0Mo13724F5 = abstractC5996a0.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13724F6 = abstractC5996a0Mo13724F5.mo13724F();
                    AbstractC5996a0 abstractC5996a0Mo13744x7 = abstractC6005h.f26891b;
                    AbstractC5996a0 abstractC5996a0Mo13722B = abstractC5996a0Mo13744x7.mo13722B();
                    if (abstractC5996a0Mo13722B.mo13729L().equals(BigInteger.valueOf(3L))) {
                        AbstractC5996a0 abstractC5996a0Mo13724F7 = zMo13739s2 ? abstractC5996a3 : abstractC5996a3.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13744x8 = abstractC5996a1.mo13730a(abstractC5996a0Mo13724F7).mo13744x(abstractC5996a1.mo13727I(abstractC5996a0Mo13724F7));
                        abstractC5996a0Mo13727I = abstractC5996a0Mo13744x8.mo13730a(abstractC5996a0Mo13744x8).mo13730a(abstractC5996a0Mo13744x8);
                        abstractC5996a0Mo13744x = abstractC5996a0Mo13724F5.mo13744x(abstractC5996a1);
                    } else {
                        AbstractC5996a0 abstractC5996a0Mo13724F8 = abstractC5996a1.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13730a7 = abstractC5996a0Mo13724F8.mo13730a(abstractC5996a0Mo13724F8).mo13730a(abstractC5996a0Mo13724F8);
                        if (zMo13739s2) {
                            abstractC5996a0Mo13727I = abstractC5996a0Mo13730a7.mo13730a(abstractC5996a0Mo13744x7);
                        } else if (abstractC5996a0Mo13744x7.mo13740t()) {
                            abstractC5996a0Mo13727I = abstractC5996a0Mo13730a7;
                        } else {
                            AbstractC5996a0 abstractC5996a0Mo13724F9 = abstractC5996a3.mo13724F().mo13724F();
                            if (abstractC5996a0Mo13722B.mo13732c() < abstractC5996a0Mo13744x7.mo13732c()) {
                                abstractC5996a0Mo13727I = abstractC5996a0Mo13730a7.mo13727I(abstractC5996a0Mo13724F9.mo13744x(abstractC5996a0Mo13722B));
                            } else {
                                abstractC5996a0Mo13744x7 = abstractC5996a0Mo13724F9.mo13744x(abstractC5996a0Mo13744x7);
                                abstractC5996a0Mo13727I = abstractC5996a0Mo13730a7.mo13730a(abstractC5996a0Mo13744x7);
                            }
                        }
                        abstractC5996a0Mo13744x = abstractC5996a1.mo13744x(abstractC5996a0Mo13724F5);
                    }
                    AbstractC5996a0 abstractC5996a0Mo13730a8 = abstractC5996a0Mo13744x.mo13730a(abstractC5996a0Mo13744x);
                    AbstractC5996a0 abstractC5996a0Mo13730a9 = abstractC5996a0Mo13730a8.mo13730a(abstractC5996a0Mo13730a8);
                    AbstractC5996a0 abstractC5996a0Mo13727I5 = abstractC5996a0Mo13727I.mo13724F().mo13727I(abstractC5996a0Mo13730a9.mo13730a(abstractC5996a0Mo13730a9));
                    AbstractC5996a0 abstractC5996a0Mo13744x9 = abstractC5996a0Mo13730a9.mo13727I(abstractC5996a0Mo13727I5).mo13744x(abstractC5996a0Mo13727I);
                    AbstractC5996a0 abstractC5996a0Mo13730a10 = abstractC5996a0Mo13724F6.mo13730a(abstractC5996a0Mo13724F6);
                    AbstractC5996a0 abstractC5996a0Mo13730a11 = abstractC5996a0Mo13730a10.mo13730a(abstractC5996a0Mo13730a10);
                    AbstractC5996a0 abstractC5996a0Mo13727I6 = abstractC5996a0Mo13744x9.mo13727I(abstractC5996a0Mo13730a11.mo13730a(abstractC5996a0Mo13730a11));
                    AbstractC5996a0 abstractC5996a0Mo13730a12 = abstractC5996a0.mo13730a(abstractC5996a0);
                    if (!zMo13739s2) {
                        abstractC5996a0Mo13730a12 = abstractC5996a0Mo13730a12.mo13744x(abstractC5996a3);
                    }
                    c6012o = new C6012o(abstractC6005h, abstractC5996a0Mo13727I5, abstractC5996a0Mo13727I6, new AbstractC5996a0[]{abstractC5996a0Mo13730a12}, 0);
                }
                return c6012o;
            case 1:
                if (m13813l()) {
                    return this;
                }
                return this.f26913c.mo13740t() ? this.f26911a.mo13762m() : m13803I(true);
            case 2:
                if (m13813l()) {
                    return this;
                }
                int[] iArr10 = ((C6548c) this.f26913c).f28676f;
                boolean zM21278p = AbstractC11889t7.m21278p(iArr10);
                AbstractC6005h abstractC6005h2 = this.f26911a;
                if (zM21278p) {
                    return abstractC6005h2.mo13762m();
                }
                C6548c c6548c = (C6548c) this.f26912b;
                C6548c c6548c2 = (C6548c) this.f26914d[0];
                int[] iArr11 = new int[8];
                int[] iArr12 = new int[8];
                int[] iArr13 = new int[8];
                AbstractC6547b.m14593f(iArr10, iArr13);
                int[] iArr14 = new int[8];
                AbstractC6547b.m14593f(iArr13, iArr14);
                int[] iArr15 = c6548c2.f28676f;
                boolean zM21276n = AbstractC11889t7.m21276n(iArr15);
                if (zM21276n) {
                    iArr = iArr15;
                } else {
                    AbstractC6547b.m14593f(iArr15, iArr12);
                    iArr = iArr12;
                }
                int[] iArr16 = c6548c.f28676f;
                AbstractC6547b.m14595h(iArr16, iArr, iArr11);
                AbstractC6547b.m14588a(iArr16, iArr, iArr12);
                AbstractC6547b.m14590c(iArr12, iArr11, iArr12);
                AbstractC6547b.m14592e(AbstractC11889t7.m21264b(iArr12, iArr12, iArr12), iArr12);
                AbstractC6547b.m14590c(iArr13, iArr16, iArr13);
                AbstractC6547b.m14592e(AbstractC11949y7.m21360y(8, iArr13), iArr13);
                AbstractC6547b.m14592e(AbstractC11949y7.m21361z(8, iArr14, iArr11), iArr11);
                C6548c c6548c3 = new C6548c(iArr14);
                AbstractC6547b.m14593f(iArr12, iArr14);
                AbstractC6547b.m14595h(iArr14, iArr13, iArr14);
                AbstractC6547b.m14595h(iArr14, iArr13, iArr14);
                C6548c c6548c4 = new C6548c(iArr13);
                AbstractC6547b.m14595h(iArr13, iArr14, iArr13);
                AbstractC6547b.m14590c(iArr13, iArr12, iArr13);
                AbstractC6547b.m14595h(iArr13, iArr11, iArr13);
                C6548c c6548c5 = new C6548c(iArr12);
                if (AbstractC11949y7.m21359x(8, 0, iArr10, iArr12) != 0 || ((iArr12[7] >>> 1) >= Integer.MAX_VALUE && AbstractC11889t7.m21275m(iArr12, AbstractC6547b.f28673a))) {
                    AbstractC6547b.m14589b(iArr12);
                }
                if (!zM21276n) {
                    AbstractC6547b.m14590c(iArr12, iArr15, iArr12);
                }
                return new C6012o(abstractC6005h2, c6548c3, c6548c4, new AbstractC5996a0[]{c6548c5}, 2);
            case 3:
                if (m13813l()) {
                    return this;
                }
                int[] iArr17 = ((C7090c) this.f26913c).f30294f;
                boolean zM21157f = AbstractC11841p7.m21157f(iArr17);
                AbstractC6005h abstractC6005h3 = this.f26911a;
                if (zM21157f) {
                    return abstractC6005h3.mo13762m();
                }
                C7090c c7090c = (C7090c) this.f26912b;
                C7090c c7090c2 = (C7090c) this.f26914d[0];
                int[] iArr18 = new int[4];
                int[] iArr19 = new int[4];
                int[] iArr20 = new int[4];
                AbstractC7088b.m15397c1(iArr17, iArr20);
                int[] iArr21 = new int[4];
                AbstractC7088b.m15397c1(iArr20, iArr21);
                int[] iArr22 = c7090c2.f30294f;
                boolean zM21156e = AbstractC11841p7.m21156e(iArr22);
                if (zM21156e) {
                    iArr2 = iArr22;
                } else {
                    AbstractC7088b.m15397c1(iArr22, iArr19);
                    iArr2 = iArr19;
                }
                int[] iArr23 = c7090c.f30294f;
                AbstractC7088b.m15336F1(iArr23, iArr2, iArr18);
                AbstractC7088b.m15389a(iArr23, iArr2, iArr19);
                AbstractC7088b.m15385Y(iArr19, iArr18, iArr19);
                AbstractC7088b.m15374S0(AbstractC11841p7.m21152a(iArr19, iArr19, iArr19), iArr19);
                AbstractC7088b.m15385Y(iArr20, iArr23, iArr20);
                AbstractC7088b.m15374S0(AbstractC11949y7.m21360y(4, iArr20), iArr20);
                AbstractC7088b.m15374S0(AbstractC11949y7.m21361z(4, iArr21, iArr18), iArr18);
                C7090c c7090c3 = new C7090c(iArr21);
                AbstractC7088b.m15397c1(iArr19, iArr21);
                AbstractC7088b.m15336F1(iArr21, iArr20, iArr21);
                AbstractC7088b.m15336F1(iArr21, iArr20, iArr21);
                C7090c c7090c4 = new C7090c(iArr20);
                AbstractC7088b.m15336F1(iArr20, iArr21, iArr20);
                AbstractC7088b.m15385Y(iArr20, iArr19, iArr20);
                AbstractC7088b.m15336F1(iArr20, iArr18, iArr20);
                C7090c c7090c5 = new C7090c(iArr19);
                if (AbstractC11949y7.m21359x(4, 0, iArr17, iArr19) != 0 || ((iArr19[3] >>> 1) >= 2147483646 && AbstractC11841p7.m21155d(iArr19, AbstractC7088b.f30266a))) {
                    AbstractC7088b.m15431o(iArr19);
                }
                if (!zM21156e) {
                    AbstractC7088b.m15385Y(iArr19, iArr22, iArr19);
                }
                return new C6012o(abstractC6005h3, c7090c3, c7090c4, new AbstractC5996a0[]{c7090c5}, 3);
            case 4:
                if (m13813l()) {
                    return this;
                }
                int[] iArr24 = ((C7100h) this.f26913c).f30316f;
                boolean zM21178i = AbstractC11853q7.m21178i(iArr24);
                AbstractC6005h abstractC6005h4 = this.f26911a;
                if (zM21178i) {
                    return abstractC6005h4.mo13762m();
                }
                C7100h c7100h = (C7100h) this.f26912b;
                C7100h c7100h2 = (C7100h) this.f26914d[0];
                int[] iArr25 = new int[5];
                AbstractC7088b.m15409g1(iArr24, iArr25);
                int[] iArr26 = new int[5];
                AbstractC7088b.m15409g1(iArr25, iArr26);
                int[] iArr27 = new int[5];
                AbstractC7088b.m15409g1(c7100h.f30316f, iArr27);
                AbstractC7088b.m15378U0(AbstractC11853q7.m21171b(iArr27, iArr27, iArr27), iArr27);
                AbstractC7088b.m15402e0(iArr25, c7100h.f30316f, iArr25);
                AbstractC7088b.m15378U0(AbstractC11949y7.m21360y(5, iArr25), iArr25);
                int[] iArr28 = new int[5];
                AbstractC7088b.m15378U0(AbstractC11949y7.m21361z(5, iArr26, iArr28), iArr28);
                C7100h c7100h3 = new C7100h(iArr26);
                AbstractC7088b.m15409g1(iArr27, iArr26);
                AbstractC7088b.m15345I1(iArr26, iArr25, iArr26);
                AbstractC7088b.m15345I1(iArr26, iArr25, iArr26);
                C7100h c7100h4 = new C7100h(iArr25);
                AbstractC7088b.m15345I1(iArr25, iArr26, iArr25);
                AbstractC7088b.m15402e0(iArr25, iArr27, iArr25);
                AbstractC7088b.m15345I1(iArr25, iArr28, iArr25);
                C7100h c7100h5 = new C7100h(iArr27);
                AbstractC7088b.m15369Q1(iArr24, iArr27);
                if (!AbstractC11853q7.m21177h(c7100h2.f30316f)) {
                    AbstractC7088b.m15402e0(iArr27, c7100h2.f30316f, iArr27);
                }
                return new C6012o(abstractC6005h4, c7100h3, c7100h4, new AbstractC5996a0[]{c7100h5}, 4);
            case 5:
                int[] iArr29 = AbstractC7088b.f30269d;
                if (m13813l()) {
                    return this;
                }
                int[] iArr30 = ((C7096f) this.f26913c).f30307f;
                boolean zM21178i2 = AbstractC11853q7.m21178i(iArr30);
                AbstractC6005h abstractC6005h5 = this.f26911a;
                if (zM21178i2) {
                    return abstractC6005h5.mo13762m();
                }
                C7096f c7096f = (C7096f) this.f26912b;
                C7096f c7096f2 = (C7096f) this.f26914d[0];
                int[] iArr31 = new int[5];
                int[] iArr32 = new int[5];
                int[] iArr33 = new int[5];
                AbstractC7088b.m15403e1(iArr30, iArr33);
                int[] iArr34 = new int[5];
                AbstractC7088b.m15403e1(iArr33, iArr34);
                int[] iArr35 = c7096f2.f30307f;
                boolean zM21177h = AbstractC11853q7.m21177h(iArr35);
                if (zM21177h) {
                    iArr3 = iArr35;
                } else {
                    AbstractC7088b.m15403e1(iArr35, iArr32);
                    iArr3 = iArr32;
                }
                int[] iArr36 = c7096f.f30307f;
                AbstractC7088b.m15339G1(iArr36, iArr3, iArr31);
                if (AbstractC11853q7.m21170a(iArr36, iArr3, iArr32) != 0 || (iArr32[4] == -1 && AbstractC11853q7.m21176g(iArr32, iArr29))) {
                    AbstractC11949y7.m21342g(5, -2147483647, iArr32);
                }
                AbstractC7088b.m15393b0(iArr32, iArr31, iArr32);
                AbstractC7088b.m15376T0(AbstractC11853q7.m21171b(iArr32, iArr32, iArr32), iArr32);
                AbstractC7088b.m15393b0(iArr33, iArr36, iArr33);
                AbstractC7088b.m15376T0(AbstractC11949y7.m21360y(5, iArr33), iArr33);
                AbstractC7088b.m15376T0(AbstractC11949y7.m21361z(5, iArr34, iArr31), iArr31);
                C7096f c7096f3 = new C7096f(iArr34);
                AbstractC7088b.m15403e1(iArr32, iArr34);
                AbstractC7088b.m15339G1(iArr34, iArr33, iArr34);
                AbstractC7088b.m15339G1(iArr34, iArr33, iArr34);
                C7096f c7096f4 = new C7096f(iArr33);
                AbstractC7088b.m15339G1(iArr33, iArr34, iArr33);
                AbstractC7088b.m15393b0(iArr33, iArr32, iArr33);
                AbstractC7088b.m15339G1(iArr33, iArr31, iArr33);
                C7096f c7096f5 = new C7096f(iArr32);
                if (AbstractC11949y7.m21359x(5, 0, iArr30, iArr32) != 0 || (iArr32[4] == -1 && AbstractC11853q7.m21176g(iArr32, iArr29))) {
                    AbstractC11949y7.m21342g(5, -2147483647, iArr32);
                }
                if (!zM21177h) {
                    AbstractC7088b.m15393b0(iArr32, iArr35, iArr32);
                }
                return new C6012o(abstractC6005h5, c7096f3, c7096f4, new AbstractC5996a0[]{c7096f5}, 5);
            case 6:
                if (m13813l()) {
                    return this;
                }
                int[] iArr37 = ((C7100h) this.f26913c).f30316f;
                boolean zM21178i3 = AbstractC11853q7.m21178i(iArr37);
                AbstractC6005h abstractC6005h6 = this.f26911a;
                if (zM21178i3) {
                    return abstractC6005h6.mo13762m();
                }
                C7100h c7100h6 = (C7100h) this.f26912b;
                C7100h c7100h7 = (C7100h) this.f26914d[0];
                int[] iArr38 = new int[5];
                int[] iArr39 = new int[5];
                int[] iArr40 = new int[5];
                AbstractC7088b.m15409g1(iArr37, iArr40);
                int[] iArr41 = new int[5];
                AbstractC7088b.m15409g1(iArr40, iArr41);
                int[] iArr42 = c7100h7.f30316f;
                boolean zM21177h2 = AbstractC11853q7.m21177h(iArr42);
                if (zM21177h2) {
                    iArr4 = iArr42;
                } else {
                    AbstractC7088b.m15409g1(iArr42, iArr39);
                    iArr4 = iArr39;
                }
                int[] iArr43 = c7100h6.f30316f;
                AbstractC7088b.m15345I1(iArr43, iArr4, iArr38);
                if (AbstractC11853q7.m21170a(iArr43, iArr4, iArr39) != 0 || (iArr39[4] == -1 && AbstractC11853q7.m21176g(iArr39, AbstractC7088b.f30272g))) {
                    AbstractC11949y7.m21337b(5, 21389, iArr39);
                }
                AbstractC7088b.m15402e0(iArr39, iArr38, iArr39);
                AbstractC7088b.m15378U0(AbstractC11853q7.m21171b(iArr39, iArr39, iArr39), iArr39);
                AbstractC7088b.m15402e0(iArr40, iArr43, iArr40);
                AbstractC7088b.m15378U0(AbstractC11949y7.m21360y(5, iArr40), iArr40);
                AbstractC7088b.m15378U0(AbstractC11949y7.m21361z(5, iArr41, iArr38), iArr38);
                C7100h c7100h8 = new C7100h(iArr41);
                AbstractC7088b.m15409g1(iArr39, iArr41);
                AbstractC7088b.m15345I1(iArr41, iArr40, iArr41);
                AbstractC7088b.m15345I1(iArr41, iArr40, iArr41);
                C7100h c7100h9 = new C7100h(iArr40);
                AbstractC7088b.m15345I1(iArr40, iArr41, iArr40);
                AbstractC7088b.m15402e0(iArr40, iArr39, iArr40);
                AbstractC7088b.m15345I1(iArr40, iArr38, iArr40);
                C7100h c7100h10 = new C7100h(iArr39);
                AbstractC7088b.m15369Q1(iArr37, iArr39);
                if (!zM21177h2) {
                    AbstractC7088b.m15402e0(iArr39, iArr42, iArr39);
                }
                return new C6012o(abstractC6005h6, c7100h8, c7100h9, new AbstractC5996a0[]{c7100h10}, 6);
            case 7:
                if (m13813l()) {
                    return this;
                }
                int[] iArr44 = ((C7104j) this.f26913c).f30324f;
                boolean zM21203m = AbstractC11865r7.m21203m(iArr44);
                AbstractC6005h abstractC6005h7 = this.f26911a;
                if (zM21203m) {
                    return abstractC6005h7.mo13762m();
                }
                C7104j c7104j = (C7104j) this.f26912b;
                C7104j c7104j2 = (C7104j) this.f26914d[0];
                int[] iArr45 = new int[6];
                AbstractC7088b.m15415i1(iArr44, iArr45);
                int[] iArr46 = new int[6];
                AbstractC7088b.m15415i1(iArr45, iArr46);
                int[] iArr47 = new int[6];
                AbstractC7088b.m15415i1(c7104j.f30324f, iArr47);
                AbstractC7088b.m15380V0(AbstractC11865r7.m21192b(iArr47, iArr47, iArr47), iArr47);
                AbstractC7088b.m15411h0(iArr45, c7104j.f30324f, iArr45);
                AbstractC7088b.m15380V0(AbstractC11949y7.m21360y(6, iArr45), iArr45);
                int[] iArr48 = new int[6];
                AbstractC7088b.m15380V0(AbstractC11949y7.m21361z(6, iArr46, iArr48), iArr48);
                C7104j c7104j3 = new C7104j(iArr46);
                AbstractC7088b.m15415i1(iArr47, iArr46);
                AbstractC7088b.m15348J1(iArr46, iArr45, iArr46);
                AbstractC7088b.m15348J1(iArr46, iArr45, iArr46);
                C7104j c7104j4 = new C7104j(iArr45);
                AbstractC7088b.m15348J1(iArr45, iArr46, iArr45);
                AbstractC7088b.m15411h0(iArr45, iArr47, iArr45);
                AbstractC7088b.m15348J1(iArr45, iArr48, iArr45);
                C7104j c7104j5 = new C7104j(iArr47);
                if (AbstractC11949y7.m21359x(6, 0, iArr44, iArr47) != 0 || (iArr47[5] == -1 && AbstractC11865r7.m21201k(iArr47, AbstractC7088b.f30275j))) {
                    AbstractC11949y7.m21337b(6, 4553, iArr47);
                }
                if (!AbstractC11865r7.m21202l(c7104j2.f30324f)) {
                    AbstractC7088b.m15411h0(iArr47, c7104j2.f30324f, iArr47);
                }
                return new C6012o(abstractC6005h7, c7104j3, c7104j4, new AbstractC5996a0[]{c7104j5}, 7);
            case 8:
                int[] iArr49 = AbstractC7088b.f30278m;
                if (m13813l()) {
                    return this;
                }
                int[] iArr50 = ((C7108l) this.f26913c).f30333f;
                boolean zM21203m2 = AbstractC11865r7.m21203m(iArr50);
                AbstractC6005h abstractC6005h8 = this.f26911a;
                if (zM21203m2) {
                    return abstractC6005h8.mo13762m();
                }
                C7108l c7108l = (C7108l) this.f26912b;
                C7108l c7108l2 = (C7108l) this.f26914d[0];
                int[] iArr51 = new int[6];
                int[] iArr52 = new int[6];
                int[] iArr53 = new int[6];
                AbstractC7088b.m15421k1(iArr50, iArr53);
                int[] iArr54 = new int[6];
                AbstractC7088b.m15421k1(iArr53, iArr54);
                int[] iArr55 = c7108l2.f30333f;
                boolean zM21202l = AbstractC11865r7.m21202l(iArr55);
                if (zM21202l) {
                    iArr5 = iArr55;
                } else {
                    AbstractC7088b.m15421k1(iArr55, iArr52);
                    iArr5 = iArr52;
                }
                int[] iArr56 = c7108l.f30333f;
                AbstractC7088b.m15351K1(iArr56, iArr5, iArr51);
                if (AbstractC11865r7.m21191a(iArr56, iArr5, iArr52) != 0 || (iArr52[5] == -1 && AbstractC11865r7.m21201k(iArr52, iArr49))) {
                    AbstractC7088b.m15434p(iArr52);
                }
                AbstractC7088b.m15420k0(iArr52, iArr51, iArr52);
                AbstractC7088b.m15382W0(AbstractC11865r7.m21192b(iArr52, iArr52, iArr52), iArr52);
                AbstractC7088b.m15420k0(iArr53, iArr56, iArr53);
                AbstractC7088b.m15382W0(AbstractC11949y7.m21360y(6, iArr53), iArr53);
                AbstractC7088b.m15382W0(AbstractC11949y7.m21361z(6, iArr54, iArr51), iArr51);
                C7108l c7108l3 = new C7108l(iArr54);
                AbstractC7088b.m15421k1(iArr52, iArr54);
                AbstractC7088b.m15351K1(iArr54, iArr53, iArr54);
                AbstractC7088b.m15351K1(iArr54, iArr53, iArr54);
                C7108l c7108l4 = new C7108l(iArr53);
                AbstractC7088b.m15351K1(iArr53, iArr54, iArr53);
                AbstractC7088b.m15420k0(iArr53, iArr52, iArr53);
                AbstractC7088b.m15351K1(iArr53, iArr51, iArr53);
                C7108l c7108l5 = new C7108l(iArr52);
                if (AbstractC11949y7.m21359x(6, 0, iArr50, iArr52) != 0 || (iArr52[5] == -1 && AbstractC11865r7.m21201k(iArr52, iArr49))) {
                    AbstractC7088b.m15434p(iArr52);
                }
                if (!zM21202l) {
                    AbstractC7088b.m15420k0(iArr52, iArr55, iArr52);
                }
                return new C6012o(abstractC6005h8, c7108l3, c7108l4, new AbstractC5996a0[]{c7108l5}, 8);
            case 9:
                if (m13813l()) {
                    return this;
                }
                int[] iArr57 = ((C7112n) this.f26913c).f30342f;
                boolean zM21241m = AbstractC11877s7.m21241m(iArr57);
                AbstractC6005h abstractC6005h9 = this.f26911a;
                if (zM21241m) {
                    return abstractC6005h9.mo13762m();
                }
                C7112n c7112n = (C7112n) this.f26912b;
                C7112n c7112n2 = (C7112n) this.f26914d[0];
                int[] iArr58 = new int[7];
                AbstractC7088b.m15424l1(iArr57, iArr58);
                int[] iArr59 = new int[7];
                AbstractC7088b.m15424l1(iArr58, iArr59);
                int[] iArr60 = new int[7];
                AbstractC7088b.m15424l1(c7112n.f30342f, iArr60);
                AbstractC7088b.m15384X0(AbstractC11877s7.m21230b(iArr60, iArr60, iArr60), iArr60);
                AbstractC7088b.m15426m0(iArr58, c7112n.f30342f, iArr58);
                AbstractC7088b.m15384X0(AbstractC11949y7.m21360y(7, iArr58), iArr58);
                int[] iArr61 = new int[7];
                AbstractC7088b.m15384X0(AbstractC11949y7.m21361z(7, iArr59, iArr61), iArr61);
                C7112n c7112n3 = new C7112n(iArr59);
                AbstractC7088b.m15424l1(iArr60, iArr59);
                AbstractC7088b.m15354L1(iArr59, iArr58, iArr59);
                AbstractC7088b.m15354L1(iArr59, iArr58, iArr59);
                C7112n c7112n4 = new C7112n(iArr58);
                AbstractC7088b.m15354L1(iArr58, iArr59, iArr58);
                AbstractC7088b.m15426m0(iArr58, iArr60, iArr58);
                AbstractC7088b.m15354L1(iArr58, iArr61, iArr58);
                C7112n c7112n5 = new C7112n(iArr60);
                if (AbstractC11949y7.m21359x(7, 0, iArr57, iArr60) != 0 || (iArr60[6] == -1 && AbstractC11877s7.m21239k(iArr60, AbstractC7088b.f30281p))) {
                    AbstractC11949y7.m21337b(7, 6803, iArr60);
                }
                if (!AbstractC11877s7.m21240l(c7112n2.f30342f)) {
                    AbstractC7088b.m15426m0(iArr60, c7112n2.f30342f, iArr60);
                }
                return new C6012o(abstractC6005h9, c7112n3, c7112n4, new AbstractC5996a0[]{c7112n5}, 9);
            case 10:
                if (m13813l()) {
                    return this;
                }
                int[] iArr62 = ((C7116p) this.f26913c).f30350f;
                boolean zM21241m2 = AbstractC11877s7.m21241m(iArr62);
                AbstractC6005h abstractC6005h10 = this.f26911a;
                if (zM21241m2) {
                    return abstractC6005h10.mo13762m();
                }
                C7116p c7116p = (C7116p) this.f26912b;
                C7116p c7116p2 = (C7116p) this.f26914d[0];
                int[] iArr63 = new int[7];
                int[] iArr64 = new int[7];
                int[] iArr65 = new int[7];
                AbstractC7088b.m15427m1(iArr62, iArr65);
                int[] iArr66 = new int[7];
                AbstractC7088b.m15427m1(iArr65, iArr66);
                int[] iArr67 = c7116p2.f30350f;
                boolean zM21240l = AbstractC11877s7.m21240l(iArr67);
                if (zM21240l) {
                    iArr6 = iArr67;
                } else {
                    AbstractC7088b.m15427m1(iArr67, iArr64);
                    iArr6 = iArr64;
                }
                int[] iArr68 = c7116p.f30350f;
                AbstractC7088b.m15357M1(iArr68, iArr6, iArr63);
                AbstractC7088b.m15395c(iArr68, iArr6, iArr64);
                AbstractC7088b.m15432o0(iArr64, iArr63, iArr64);
                AbstractC7088b.m15386Y0(AbstractC11877s7.m21230b(iArr64, iArr64, iArr64), iArr64);
                AbstractC7088b.m15432o0(iArr65, iArr68, iArr65);
                AbstractC7088b.m15386Y0(AbstractC11949y7.m21360y(7, iArr65), iArr65);
                AbstractC7088b.m15386Y0(AbstractC11949y7.m21361z(7, iArr66, iArr63), iArr63);
                C7116p c7116p3 = new C7116p(iArr66);
                AbstractC7088b.m15427m1(iArr64, iArr66);
                AbstractC7088b.m15357M1(iArr66, iArr65, iArr66);
                AbstractC7088b.m15357M1(iArr66, iArr65, iArr66);
                C7116p c7116p4 = new C7116p(iArr65);
                AbstractC7088b.m15357M1(iArr65, iArr66, iArr65);
                AbstractC7088b.m15432o0(iArr65, iArr64, iArr65);
                AbstractC7088b.m15357M1(iArr65, iArr63, iArr65);
                C7116p c7116p5 = new C7116p(iArr64);
                AbstractC7088b.m15372R1(iArr62, iArr64);
                if (!zM21240l) {
                    AbstractC7088b.m15432o0(iArr64, iArr67, iArr64);
                }
                return new C6012o(abstractC6005h10, c7116p3, c7116p4, new AbstractC5996a0[]{c7116p5}, 10);
            case 11:
                if (m13813l()) {
                    return this;
                }
                int[] iArr69 = ((C7120r) this.f26913c).f30358f;
                boolean zM21278p2 = AbstractC11889t7.m21278p(iArr69);
                AbstractC6005h abstractC6005h11 = this.f26911a;
                if (zM21278p2) {
                    return abstractC6005h11.mo13762m();
                }
                C7120r c7120r = (C7120r) this.f26912b;
                C7120r c7120r2 = (C7120r) this.f26914d[0];
                int[] iArr70 = new int[16];
                int[] iArr71 = new int[8];
                AbstractC11889t7.m21282t(iArr69, iArr70);
                AbstractC7088b.m15356M0(iArr70, iArr71);
                int[] iArr72 = new int[8];
                AbstractC11889t7.m21282t(iArr71, iArr70);
                AbstractC7088b.m15356M0(iArr70, iArr72);
                int[] iArr73 = new int[8];
                AbstractC11889t7.m21282t(c7120r.f30358f, iArr70);
                AbstractC7088b.m15356M0(iArr70, iArr73);
                AbstractC7088b.m15388Z0(AbstractC11889t7.m21264b(iArr73, iArr73, iArr73), iArr73);
                AbstractC7088b.m15387Z(iArr71, c7120r.f30358f, iArr71, iArr70);
                AbstractC7088b.m15388Z0(AbstractC11949y7.m21360y(8, iArr71), iArr71);
                int[] iArr74 = new int[8];
                AbstractC7088b.m15388Z0(AbstractC11949y7.m21361z(8, iArr72, iArr74), iArr74);
                C7120r c7120r3 = new C7120r(iArr72);
                AbstractC11889t7.m21282t(iArr73, iArr70);
                AbstractC7088b.m15356M0(iArr70, iArr72);
                AbstractC7088b.m15360N1(iArr72, iArr71, iArr72);
                AbstractC7088b.m15360N1(iArr72, iArr71, iArr72);
                C7120r c7120r4 = new C7120r(iArr71);
                AbstractC7088b.m15360N1(iArr71, iArr72, iArr71);
                AbstractC11889t7.m21280r(iArr71, iArr73, iArr70);
                AbstractC7088b.m15356M0(iArr70, iArr71);
                AbstractC7088b.m15360N1(iArr71, iArr74, iArr71);
                C7120r c7120r5 = new C7120r(iArr73);
                if (AbstractC11949y7.m21359x(8, 0, iArr69, iArr73) != 0 || (iArr73[7] == -1 && AbstractC11889t7.m21275m(iArr73, AbstractC7088b.f30287v))) {
                    AbstractC11949y7.m21337b(8, 977, iArr73);
                }
                if (!AbstractC11889t7.m21276n(c7120r2.f30358f)) {
                    AbstractC7088b.m15387Z(iArr73, c7120r2.f30358f, iArr73, iArr70);
                }
                return new C6012o(abstractC6005h11, c7120r3, c7120r4, new AbstractC5996a0[]{c7120r5}, 11);
            case 12:
                int[] iArr75 = AbstractC7088b.f30290y;
                if (m13813l()) {
                    return this;
                }
                int[] iArr76 = ((C7124t) this.f26913c).f30367f;
                boolean zM21278p3 = AbstractC11889t7.m21278p(iArr76);
                AbstractC6005h abstractC6005h12 = this.f26911a;
                if (zM21278p3) {
                    return abstractC6005h12.mo13762m();
                }
                C7124t c7124t = (C7124t) this.f26912b;
                C7124t c7124t2 = (C7124t) this.f26914d[0];
                int[] iArr77 = new int[16];
                int[] iArr78 = new int[8];
                int[] iArr79 = new int[8];
                int[] iArr80 = new int[8];
                AbstractC11889t7.m21282t(iArr76, iArr77);
                AbstractC7088b.m15362O0(iArr77, iArr80);
                int[] iArr81 = new int[8];
                AbstractC11889t7.m21282t(iArr80, iArr77);
                AbstractC7088b.m15362O0(iArr77, iArr81);
                int[] iArr82 = c7124t2.f30367f;
                boolean zM21276n2 = AbstractC11889t7.m21276n(iArr82);
                if (zM21276n2) {
                    iArr7 = iArr82;
                } else {
                    AbstractC11889t7.m21282t(iArr82, iArr77);
                    AbstractC7088b.m15362O0(iArr77, iArr79);
                    iArr7 = iArr79;
                }
                int[] iArr83 = c7124t.f30367f;
                AbstractC7088b.m15363O1(iArr83, iArr7, iArr78);
                if (AbstractC11889t7.m21263a(iArr83, iArr7, iArr79) != 0 || (iArr79[7] == -1 && AbstractC11889t7.m21275m(iArr79, iArr75))) {
                    AbstractC7088b.m15440r(iArr79);
                }
                AbstractC11889t7.m21280r(iArr79, iArr78, iArr77);
                AbstractC7088b.m15362O0(iArr77, iArr79);
                AbstractC7088b.m15391a1(AbstractC11889t7.m21264b(iArr79, iArr79, iArr79), iArr79);
                AbstractC11889t7.m21280r(iArr80, iArr83, iArr77);
                AbstractC7088b.m15362O0(iArr77, iArr80);
                AbstractC7088b.m15391a1(AbstractC11949y7.m21360y(8, iArr80), iArr80);
                AbstractC7088b.m15391a1(AbstractC11949y7.m21361z(8, iArr81, iArr78), iArr78);
                C7124t c7124t3 = new C7124t(iArr81);
                AbstractC11889t7.m21282t(iArr79, iArr77);
                AbstractC7088b.m15362O0(iArr77, iArr81);
                AbstractC7088b.m15363O1(iArr81, iArr80, iArr81);
                AbstractC7088b.m15363O1(iArr81, iArr80, iArr81);
                C7124t c7124t4 = new C7124t(iArr80);
                AbstractC7088b.m15363O1(iArr80, iArr81, iArr80);
                AbstractC11889t7.m21280r(iArr80, iArr79, iArr77);
                AbstractC7088b.m15362O0(iArr77, iArr80);
                AbstractC7088b.m15363O1(iArr80, iArr78, iArr80);
                C7124t c7124t5 = new C7124t(iArr79);
                if (AbstractC11949y7.m21359x(8, 0, iArr76, iArr79) != 0 || (iArr79[7] == -1 && AbstractC11889t7.m21275m(iArr79, iArr75))) {
                    AbstractC7088b.m15440r(iArr79);
                }
                if (!zM21276n2) {
                    AbstractC7088b.m15396c0(iArr79, iArr82, iArr79, iArr77);
                }
                return new C6012o(abstractC6005h12, c7124t3, c7124t4, new AbstractC5996a0[]{c7124t5}, 12);
            case 13:
                int[] iArr84 = AbstractC7088b.f30258A;
                if (m13813l()) {
                    return this;
                }
                C7128v c7128v = (C7128v) this.f26913c;
                boolean zMo13740t2 = c7128v.mo13740t();
                int[] iArr85 = c7128v.f30375f;
                AbstractC6005h abstractC6005h13 = this.f26911a;
                if (zMo13740t2) {
                    return abstractC6005h13.mo13762m();
                }
                C7128v c7128v2 = (C7128v) this.f26912b;
                C7128v c7128v3 = (C7128v) this.f26914d[0];
                int[] iArr86 = new int[24];
                int[] iArr87 = new int[12];
                int[] iArr88 = new int[12];
                int[] iArr89 = new int[12];
                AbstractC11913v7.m21306b(iArr85, iArr86);
                AbstractC7088b.m15368Q0(iArr86, iArr89);
                int[] iArr90 = new int[12];
                AbstractC11913v7.m21306b(iArr89, iArr86);
                AbstractC7088b.m15368Q0(iArr86, iArr90);
                boolean zMo13739s3 = c7128v3.mo13739s();
                int[] iArr91 = c7128v3.f30375f;
                if (zMo13739s3) {
                    iArr8 = iArr91;
                } else {
                    AbstractC11913v7.m21306b(iArr91, iArr86);
                    AbstractC7088b.m15368Q0(iArr86, iArr88);
                    iArr8 = iArr88;
                }
                int[] iArr92 = c7128v2.f30375f;
                AbstractC7088b.m15366P1(iArr92, iArr8, iArr87);
                if (AbstractC11949y7.m21336a(12, iArr92, iArr8, iArr88) != 0 || (iArr88[11] == -1 && AbstractC11949y7.m21350o(12, iArr88, iArr84))) {
                    AbstractC7088b.m15443s(iArr88);
                }
                AbstractC11913v7.m21305a(iArr88, iArr87, iArr86);
                AbstractC7088b.m15368Q0(iArr86, iArr88);
                AbstractC7088b.m15394b1(AbstractC11949y7.m21338c(12, iArr88, iArr88, iArr88), iArr88);
                AbstractC7088b.m15405f0(iArr89, iArr92, iArr89, iArr86);
                AbstractC7088b.m15394b1(AbstractC11949y7.m21360y(12, iArr89), iArr89);
                AbstractC7088b.m15394b1(AbstractC11949y7.m21361z(12, iArr90, iArr87), iArr87);
                C7128v c7128v4 = new C7128v(iArr90);
                AbstractC11913v7.m21306b(iArr88, iArr86);
                AbstractC7088b.m15368Q0(iArr86, iArr90);
                AbstractC7088b.m15366P1(iArr90, iArr89, iArr90);
                AbstractC7088b.m15366P1(iArr90, iArr89, iArr90);
                C7128v c7128v5 = new C7128v(iArr89);
                AbstractC7088b.m15366P1(iArr89, iArr90, iArr89);
                AbstractC11913v7.m21305a(iArr89, iArr88, iArr86);
                AbstractC7088b.m15368Q0(iArr86, iArr89);
                AbstractC7088b.m15366P1(iArr89, iArr87, iArr89);
                C7128v c7128v6 = new C7128v(iArr88);
                if (AbstractC11949y7.m21359x(12, 0, iArr85, iArr88) != 0 || (iArr88[11] == -1 && AbstractC11949y7.m21350o(12, iArr88, iArr84))) {
                    AbstractC7088b.m15443s(iArr88);
                }
                if (!zMo13739s3) {
                    AbstractC7088b.m15405f0(iArr88, iArr91, iArr88, iArr86);
                }
                return new C6012o(abstractC6005h13, c7128v4, c7128v5, new AbstractC5996a0[]{c7128v6}, 13);
            default:
                if (m13813l()) {
                    return this;
                }
                C7132x c7132x = (C7132x) this.f26913c;
                boolean zMo13740t3 = c7132x.mo13740t();
                int[] iArr93 = c7132x.f30383f;
                AbstractC6005h abstractC6005h14 = this.f26911a;
                if (zMo13740t3) {
                    return abstractC6005h14.mo13762m();
                }
                C7132x c7132x2 = (C7132x) this.f26912b;
                C7132x c7132x3 = (C7132x) this.f26914d[0];
                int[] iArr94 = new int[33];
                int[] iArr95 = new int[17];
                int[] iArr96 = new int[17];
                int[] iArr97 = new int[17];
                AbstractC7088b.m15373S(iArr93, iArr94);
                AbstractC7088b.m15323B0(iArr94, iArr97);
                int[] iArr98 = new int[17];
                AbstractC7088b.m15373S(iArr97, iArr94);
                AbstractC7088b.m15323B0(iArr94, iArr98);
                boolean zMo13739s4 = c7132x3.mo13739s();
                int[] iArr99 = c7132x3.f30383f;
                if (zMo13739s4) {
                    iArr9 = iArr99;
                } else {
                    AbstractC7088b.m15373S(iArr99, iArr94);
                    AbstractC7088b.m15323B0(iArr94, iArr96);
                    iArr9 = iArr96;
                }
                int[] iArr100 = c7132x2.f30383f;
                AbstractC7088b.m15342H1(iArr100, iArr9, iArr95);
                AbstractC7088b.m15398d(iArr100, iArr9, iArr96);
                AbstractC7088b.m15461y(iArr96, iArr95, iArr94);
                AbstractC7088b.m15323B0(iArr94, iArr96);
                AbstractC11949y7.m21338c(17, iArr96, iArr96, iArr96);
                AbstractC7088b.m15371R0(iArr96);
                AbstractC7088b.m15461y(iArr97, iArr100, iArr94);
                AbstractC7088b.m15323B0(iArr94, iArr97);
                AbstractC11949y7.m21360y(17, iArr97);
                AbstractC7088b.m15371R0(iArr97);
                AbstractC11949y7.m21361z(17, iArr98, iArr95);
                AbstractC7088b.m15371R0(iArr95);
                C7132x c7132x4 = new C7132x(iArr98);
                AbstractC7088b.m15373S(iArr96, iArr94);
                AbstractC7088b.m15323B0(iArr94, iArr98);
                AbstractC7088b.m15342H1(iArr98, iArr97, iArr98);
                AbstractC7088b.m15342H1(iArr98, iArr97, iArr98);
                C7132x c7132x5 = new C7132x(iArr97);
                AbstractC7088b.m15342H1(iArr97, iArr98, iArr97);
                AbstractC7088b.m15461y(iArr97, iArr96, iArr94);
                AbstractC7088b.m15323B0(iArr94, iArr97);
                AbstractC7088b.m15342H1(iArr97, iArr95, iArr97);
                C7132x c7132x6 = new C7132x(iArr96);
                int i12 = iArr93[16];
                iArr96[16] = (AbstractC11949y7.m21359x(16, i12 << 23, iArr93, iArr96) | (i12 << 1)) & 511;
                if (!zMo13739s4) {
                    AbstractC7088b.m15414i0(iArr96, iArr99, iArr96, iArr94);
                }
                return new C6012o(abstractC6005h14, c7132x4, c7132x5, new AbstractC5996a0[]{c7132x6}, 14);
        }
    }

    @Override // j20.AbstractC6013p
    /* JADX INFO: renamed from: z */
    public final AbstractC6013p mo13794z(AbstractC6013p abstractC6013p) {
        switch (this.f26909g) {
            case 0:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (!m13813l()) {
                    if (abstractC6013p.m13813l()) {
                        return mo13793y();
                    }
                    AbstractC5996a0 abstractC5996a0 = this.f26913c;
                    if (!abstractC5996a0.mo13740t()) {
                        AbstractC6005h abstractC6005h = this.f26911a;
                        int i11 = abstractC6005h.f26895f;
                        if (i11 != 0) {
                            return i11 != 4 ? mo13793y().mo13783a(abstractC6013p) : m13802H(false).mo13783a(abstractC6013p);
                        }
                        AbstractC5996a0 abstractC5996a1 = abstractC6013p.f26912b;
                        AbstractC5996a0 abstractC5996a2 = abstractC6013p.f26913c;
                        AbstractC5996a0 abstractC5996a3 = this.f26912b;
                        AbstractC5996a0 abstractC5996a0Mo13727I = abstractC5996a1.mo13727I(abstractC5996a3);
                        AbstractC5996a0 abstractC5996a0Mo13727I2 = abstractC5996a2.mo13727I(abstractC5996a0);
                        if (abstractC5996a0Mo13727I.mo13740t()) {
                            return abstractC5996a0Mo13727I2.mo13740t() ? mo13804w() : this;
                        }
                        AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13727I.mo13724F();
                        AbstractC5996a0 abstractC5996a0Mo13727I3 = abstractC5996a0Mo13724F.mo13744x(abstractC5996a3.mo13730a(abstractC5996a3).mo13730a(abstractC5996a1)).mo13727I(abstractC5996a0Mo13727I2.mo13724F());
                        if (abstractC5996a0Mo13727I3.mo13740t()) {
                            return abstractC6005h.mo13762m();
                        }
                        AbstractC5996a0 abstractC5996a0Mo13738q = abstractC5996a0Mo13727I3.mo13744x(abstractC5996a0Mo13727I).mo13738q();
                        AbstractC5996a0 abstractC5996a0Mo13744x = abstractC5996a0Mo13727I3.mo13744x(abstractC5996a0Mo13738q).mo13744x(abstractC5996a0Mo13727I2);
                        AbstractC5996a0 abstractC5996a0Mo13727I4 = abstractC5996a0.mo13730a(abstractC5996a0).mo13744x(abstractC5996a0Mo13724F).mo13744x(abstractC5996a0Mo13727I).mo13744x(abstractC5996a0Mo13738q).mo13727I(abstractC5996a0Mo13744x);
                        AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0Mo13727I4.mo13727I(abstractC5996a0Mo13744x).mo13744x(abstractC5996a0Mo13744x.mo13730a(abstractC5996a0Mo13727I4)).mo13730a(abstractC5996a1);
                        return new C6012o(abstractC6005h, abstractC5996a0Mo13730a, abstractC5996a3.mo13727I(abstractC5996a0Mo13730a).mo13744x(abstractC5996a0Mo13727I4).mo13727I(abstractC5996a0), 0);
                    }
                }
                return abstractC6013p;
            case 1:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : m13803I(false).mo13783a(abstractC6013p);
            case 2:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 3:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 4:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 5:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 6:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 7:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 8:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 9:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 10:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 11:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 12:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            case 13:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
            default:
                if (this == abstractC6013p) {
                    return mo13804w();
                }
                if (m13813l()) {
                    return abstractC6013p;
                }
                if (abstractC6013p.m13813l()) {
                    return mo13793y();
                }
                return this.f26913c.mo13740t() ? abstractC6013p : mo13793y().mo13783a(abstractC6013p);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6012o(AbstractC6005h abstractC6005h, AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr, int i11) {
        super(abstractC6005h, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr);
        this.f26909g = i11;
    }
}
