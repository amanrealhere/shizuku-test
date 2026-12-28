package j20;

import h00.AbstractC5254o;
import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: renamed from: j20.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6013p {

    /* JADX INFO: renamed from: f */
    public static final AbstractC5996a0[] f26910f = new AbstractC5996a0[0];

    /* JADX INFO: renamed from: a */
    public final AbstractC6005h f26911a;

    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 f26912b;

    /* JADX INFO: renamed from: c */
    public final AbstractC5996a0 f26913c;

    /* JADX INFO: renamed from: d */
    public final AbstractC5996a0[] f26914d;

    /* JADX INFO: renamed from: e */
    public Hashtable f26915e;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC6013p(AbstractC6005h abstractC6005h, AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        AbstractC5996a0[] abstractC5996a0Arr;
        int i11 = abstractC6005h == null ? 0 : abstractC6005h.f26895f;
        if (i11 == 0 || i11 == 5) {
            abstractC5996a0Arr = f26910f;
        } else {
            AbstractC5996a0 abstractC5996a0Mo13760j = abstractC6005h.mo13760j(InterfaceC5995a.f26860y0);
            if (i11 == 1 || i11 == 2) {
                abstractC5996a0Arr = new AbstractC5996a0[]{abstractC5996a0Mo13760j};
            } else if (i11 == 3) {
                abstractC5996a0Arr = new AbstractC5996a0[]{abstractC5996a0Mo13760j, abstractC5996a0Mo13760j, abstractC5996a0Mo13760j};
            } else if (i11 != 4) {
                if (i11 != 6) {
                    throw new IllegalArgumentException("unknown coordinate system");
                }
                abstractC5996a0Arr = new AbstractC5996a0[]{abstractC5996a0Mo13760j};
            } else {
                abstractC5996a0Arr = new AbstractC5996a0[]{abstractC5996a0Mo13760j, abstractC6005h.f26891b};
            }
        }
        this(abstractC6005h, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr);
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC6013p mo13783a(AbstractC6013p abstractC6013p);

    /* JADX INFO: renamed from: b */
    public final void m13806b() {
        if (!m13814m()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract AbstractC6013p mo13784c();

    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[RETURN] */
    /* JADX INFO: renamed from: d */
    public final boolean m13807d(AbstractC6013p abstractC6013p) {
        if (abstractC6013p != null) {
            AbstractC6005h abstractC6005h = abstractC6013p.f26911a;
            AbstractC6005h abstractC6005h2 = this.f26911a;
            boolean z9 = abstractC6005h2 == null;
            boolean z11 = abstractC6005h == null;
            boolean zM13813l = m13813l();
            boolean zM13813l2 = abstractC6013p.m13813l();
            if (zM13813l || zM13813l2) {
                if (zM13813l && zM13813l2 && (z9 || z11 || abstractC6005h2.m13766i(abstractC6005h))) {
                    return true;
                }
            } else if (!z9 || !z11) {
                if (z9) {
                    abstractC6013p = abstractC6013p.m13816p();
                } else if (z11) {
                    this = m13816p();
                } else if (abstractC6005h2.m13766i(abstractC6005h)) {
                    AbstractC6013p[] abstractC6013pArr = {this, abstractC6005h2.mo13764n(abstractC6013p)};
                    abstractC6005h2.m13768p(abstractC6013pArr, 0, 2, null);
                    AbstractC6013p abstractC6013p2 = abstractC6013pArr[0];
                    abstractC6013p = abstractC6013pArr[1];
                    this = abstractC6013p2;
                }
                if (!this.f26912b.equals(abstractC6013p.f26912b) && this.mo13786i().equals(abstractC6013p.mo13786i())) {
                    return true;
                }
            } else if (!this.f26912b.equals(abstractC6013p.f26912b)) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC5996a0 m13808e() {
        m13806b();
        return mo13786i();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6013p) {
            return m13807d((AbstractC6013p) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo13785f();

    /* JADX INFO: renamed from: g */
    public final int m13809g() {
        AbstractC6005h abstractC6005h = this.f26911a;
        if (abstractC6005h == null) {
            return 0;
        }
        return abstractC6005h.f26895f;
    }

    /* JADX INFO: renamed from: h */
    public final byte[] m13810h(boolean z9) {
        int iMo13735j;
        if (m13813l()) {
            return new byte[1];
        }
        if (m13813l()) {
            iMo13735j = 1;
        } else {
            iMo13735j = this.f26912b.mo13735j() + 1;
            if (!z9) {
                iMo13735j += mo13786i().mo13735j();
            }
        }
        byte[] bArr = new byte[iMo13735j];
        if (m13813l()) {
            bArr[0] = 0;
            return bArr;
        }
        AbstractC6013p abstractC6013pM13816p = m13816p();
        AbstractC5996a0 abstractC5996a0 = abstractC6013pM13816p.f26912b;
        AbstractC5996a0 abstractC5996a0Mo13786i = abstractC6013pM13816p.mo13786i();
        if (z9) {
            bArr[0] = (byte) (abstractC6013pM13816p.mo13785f() ? 3 : 2);
            abstractC5996a0.mo13734g(1, bArr);
            return bArr;
        }
        bArr[0] = 4;
        abstractC5996a0.mo13734g(1, bArr);
        abstractC5996a0Mo13786i.mo13734g(abstractC5996a0.mo13735j() + 1, bArr);
        return bArr;
    }

    public final int hashCode() {
        AbstractC6005h abstractC6005h = this.f26911a;
        int i11 = abstractC6005h == null ? 0 : ~abstractC6005h.hashCode();
        if (m13813l()) {
            return i11;
        }
        AbstractC6013p abstractC6013pM13816p = m13816p();
        return (abstractC6013pM13816p.mo13786i().hashCode() * 257) ^ (i11 ^ (abstractC6013pM13816p.f26912b.hashCode() * 17));
    }

    /* JADX INFO: renamed from: i */
    public AbstractC5996a0 mo13786i() {
        return this.f26913c;
    }

    /* JADX INFO: renamed from: j */
    public AbstractC5996a0 m13811j() {
        AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
        if (abstractC5996a0Arr.length <= 0) {
            return null;
        }
        return abstractC5996a0Arr[0];
    }

    /* JADX INFO: renamed from: k */
    public final boolean m13812k(boolean z9, boolean z11) {
        if (m13813l()) {
            return true;
        }
        C6010m c6010m = new C6010m();
        c6010m.f26905a = z9;
        c6010m.f26906b = z11;
        c6010m.f26907c = this;
        return !((C6022y) this.f26911a.m13769q(this, "bc_validity", c6010m)).f26932a;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m13813l() {
        if (this.f26912b == null || this.f26913c == null) {
            return true;
        }
        AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
        return abstractC5996a0Arr.length > 0 && abstractC5996a0Arr[0].mo13740t();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m13814m() {
        int iM13809g = m13809g();
        return iM13809g == 0 || iM13809g == 5 || m13813l() || this.f26914d[0].mo13739s();
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC6013p m13815n(BigInteger bigInteger) {
        AbstractC6005h abstractC6005h = this.f26911a;
        if (abstractC6005h.f26897h == null) {
            abstractC6005h.f26897h = abstractC6005h.mo13757c();
        }
        return abstractC6005h.f26897h.m13743w(this, bigInteger);
    }

    /* JADX INFO: renamed from: o */
    public abstract AbstractC6013p mo13787o();

    /* JADX INFO: renamed from: p */
    public final AbstractC6013p m13816p() {
        int iM13809g;
        if (!m13813l() && (iM13809g = m13809g()) != 0 && iM13809g != 5) {
            AbstractC5996a0 abstractC5996a0M13811j = m13811j();
            if (!abstractC5996a0M13811j.mo13739s()) {
                AbstractC6005h abstractC6005h = this.f26911a;
                if (abstractC6005h == null) {
                    throw new IllegalStateException("Detached points must be in affine coordinates");
                }
                AbstractC5996a0 abstractC5996a0Mo13750r = abstractC6005h.mo13750r(AbstractC5254o.m12722b());
                return m13817q(abstractC5996a0M13811j.mo13744x(abstractC5996a0Mo13750r).mo13738q().mo13744x(abstractC5996a0Mo13750r));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC6013p m13817q(AbstractC5996a0 abstractC5996a0) {
        AbstractC5996a0 abstractC5996a0Mo13744x;
        int iM13809g = m13809g();
        AbstractC5996a0 abstractC5996a1 = this.f26913c;
        AbstractC5996a0 abstractC5996a2 = this.f26912b;
        AbstractC6005h abstractC6005h = this.f26911a;
        if (iM13809g == 1) {
            abstractC5996a0Mo13744x = abstractC5996a2.mo13744x(abstractC5996a0);
        } else if (iM13809g == 2 || iM13809g == 3 || iM13809g == 4) {
            AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0.mo13724F();
            abstractC5996a0 = abstractC5996a0Mo13724F.mo13744x(abstractC5996a0);
            abstractC5996a0Mo13744x = abstractC5996a2.mo13744x(abstractC5996a0Mo13724F);
        } else {
            if (iM13809g != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
            abstractC5996a0Mo13744x = abstractC5996a2.mo13744x(abstractC5996a0);
        }
        return abstractC6005h.mo13758e(abstractC5996a0Mo13744x, abstractC5996a1.mo13744x(abstractC5996a0));
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo13788r();

    /* JADX INFO: renamed from: s */
    public boolean mo13789s() {
        BigInteger bigInteger;
        BigInteger bigInteger2 = InterfaceC5995a.f26860y0;
        AbstractC6005h abstractC6005h = this.f26911a;
        return bigInteger2.equals(abstractC6005h.f26894e) || (bigInteger = abstractC6005h.f26893d) == null || AbstractC5996a0.m13710D(this, bigInteger).m13813l();
    }

    /* JADX INFO: renamed from: t */
    public AbstractC6013p mo13790t(AbstractC5996a0 abstractC5996a0) {
        if (m13813l()) {
            return this;
        }
        return this.f26911a.mo13759f(this.f26912b.mo13744x(abstractC5996a0), this.f26913c, this.f26914d);
    }

    public final String toString() {
        if (m13813l()) {
            return "INF";
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f26912b);
        sb2.append(',');
        sb2.append(this.f26913c);
        int i11 = 0;
        while (true) {
            AbstractC5996a0[] abstractC5996a0Arr = this.f26914d;
            if (i11 >= abstractC5996a0Arr.length) {
                sb2.append(')');
                return sb2.toString();
            }
            sb2.append(',');
            sb2.append(abstractC5996a0Arr[i11]);
            i11++;
        }
    }

    /* JADX INFO: renamed from: u */
    public AbstractC6013p mo13791u(AbstractC5996a0 abstractC5996a0) {
        if (m13813l()) {
            return this;
        }
        return this.f26911a.mo13759f(this.f26912b, this.f26913c.mo13744x(abstractC5996a0), this.f26914d);
    }

    /* JADX INFO: renamed from: v */
    public abstract AbstractC6013p mo13792v(AbstractC6013p abstractC6013p);

    /* JADX INFO: renamed from: w */
    public AbstractC6013p mo13804w() {
        return mo13794z(this);
    }

    /* JADX INFO: renamed from: x */
    public AbstractC6013p mo13805x(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        while (true) {
            i11--;
            if (i11 < 0) {
                return this;
            }
            this = this.mo13793y();
        }
    }

    /* JADX INFO: renamed from: y */
    public abstract AbstractC6013p mo13793y();

    /* JADX INFO: renamed from: z */
    public abstract AbstractC6013p mo13794z(AbstractC6013p abstractC6013p);

    public AbstractC6013p(AbstractC6005h abstractC6005h, AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        this.f26915e = null;
        this.f26911a = abstractC6005h;
        this.f26912b = abstractC5996a0;
        this.f26913c = abstractC5996a1;
        this.f26914d = abstractC5996a0Arr;
    }
}
