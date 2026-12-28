package lt;

import java.io.Closeable;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import mt.AbstractC7309c;
import mt.C7308b;
import p257k3.AbstractC6317a;
import p326nt.InterfaceC7650g;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC10964ae;
import p522w9.AbstractC10983be;
import p522w9.AbstractC11059fe;
import p522w9.AbstractC11210ne;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: lt.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6850h implements Closeable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7650g f29814a;

    /* JADX INFO: renamed from: b */
    public C7308b f29815b;

    /* JADX INFO: renamed from: c */
    public ByteBuffer f29816c;

    /* JADX INFO: renamed from: d */
    public int f29817d;

    /* JADX INFO: renamed from: e */
    public int f29818e;

    /* JADX INFO: renamed from: f */
    public long f29819f;

    /* JADX INFO: renamed from: s */
    public boolean f29820s;

    public AbstractC6850h(C7308b head, long j11, InterfaceC7650g pool) {
        AbstractC6405j.m14278f(head, "head");
        AbstractC6405j.m14278f(pool, "pool");
        this.f29814a = pool;
        this.f29815b = head;
        this.f29816c = head.f29794a;
        int i11 = head.f29795b;
        this.f29817d = i11;
        int i12 = head.f29796c;
        this.f29818e = i12;
        this.f29819f = j11 - ((long) (i12 - i11));
    }

    /* JADX INFO: renamed from: a */
    public final void m15041a(int i11) throws EOFException {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Negative discard is not allowed: ").toString());
        }
        int i12 = 0;
        int i13 = i11;
        while (i13 != 0) {
            C7308b c7308bM15045j = m15045j();
            if (this.f29818e - this.f29817d < 1) {
                c7308bM15045j = m15047r(1, c7308bM15045j);
            }
            if (c7308bM15045j == null) {
                break;
            }
            int iMin = Math.min(c7308bM15045j.f29796c - c7308bM15045j.f29795b, i13);
            c7308bM15045j.m15022c(iMin);
            this.f29817d += iMin;
            if (c7308bM15045j.f29796c - c7308bM15045j.f29795b == 0) {
                m15049t(c7308bM15045j);
            }
            i13 -= iMin;
            i12 += iMin;
        }
        if (i12 != i11) {
            throw new EOFException(AbstractC8471a.m17546g(i11, "Unable to discard ", " bytes due to end of packet"));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m15048s();
        if (this.f29820s) {
            return;
        }
        this.f29820s = true;
    }

    /* JADX INFO: renamed from: d */
    public final C7308b m15042d(C7308b current) {
        AbstractC6405j.m14278f(current, "current");
        C7308b c7308b = C7308b.f30891l;
        while (current != c7308b) {
            C7308b c7308bM15622g = current.m15622g();
            current.m15626k(this.f29814a);
            if (c7308bM15622g == null) {
                m15051y(c7308b);
                m15050x(0L);
                current = c7308b;
            } else {
                if (c7308bM15622g.f29796c > c7308bM15622g.f29795b) {
                    m15051y(c7308bM15622g);
                    m15050x(this.f29819f - ((long) (c7308bM15622g.f29796c - c7308bM15622g.f29795b)));
                    return c7308bM15622g;
                }
                current = c7308bM15622g;
            }
        }
        if (this.f29820s) {
            return null;
        }
        this.f29820s = true;
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m15043e(C7308b c7308b) {
        if (this.f29820s && c7308b.m15624i() == null) {
            this.f29817d = c7308b.f29795b;
            this.f29818e = c7308b.f29796c;
            m15050x(0L);
            return;
        }
        int i11 = c7308b.f29796c - c7308b.f29795b;
        int iMin = Math.min(i11, 8 - (c7308b.f29799f - c7308b.f29798e));
        InterfaceC7650g interfaceC7650g = this.f29814a;
        if (i11 > iMin) {
            C7308b c7308b2 = (C7308b) interfaceC7650g.mo13350k();
            C7308b c7308b3 = (C7308b) interfaceC7650g.mo13350k();
            c7308b2.m15025f();
            c7308b3.m15025f();
            c7308b2.m15628m(c7308b3);
            c7308b3.m15628m(c7308b.m15622g());
            AbstractC10964ae.m20329a(c7308b2, c7308b, i11 - iMin);
            AbstractC10964ae.m20329a(c7308b3, c7308b, iMin);
            m15051y(c7308b2);
            m15050x(AbstractC11059fe.m20383a(c7308b3));
        } else {
            C7308b c7308b4 = (C7308b) interfaceC7650g.mo13350k();
            c7308b4.m15025f();
            c7308b4.m15628m(c7308b.m15622g());
            AbstractC10964ae.m20329a(c7308b4, c7308b, i11);
            m15051y(c7308b4);
        }
        c7308b.m15626k(interfaceC7650g);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15044h() {
        if (this.f29818e - this.f29817d != 0 || this.f29819f != 0) {
            return false;
        }
        boolean z9 = this.f29820s;
        if (!z9 && !z9) {
            this.f29820s = true;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final C7308b m15045j() {
        C7308b c7308b = this.f29815b;
        int i11 = this.f29817d;
        if (i11 < 0 || i11 > c7308b.f29796c) {
            int i12 = c7308b.f29795b;
            AbstractC10983be.m20344b(i11 - i12, c7308b.f29796c - i12);
            throw null;
        }
        if (c7308b.f29795b != i11) {
            c7308b.f29795b = i11;
        }
        return c7308b;
    }

    /* JADX INFO: renamed from: l */
    public final long m15046l() {
        return ((long) (this.f29818e - this.f29817d)) + this.f29819f;
    }

    /* JADX INFO: renamed from: r */
    public final C7308b m15047r(int i11, C7308b c7308b) {
        while (true) {
            int i12 = this.f29818e - this.f29817d;
            if (i12 >= i11) {
                break;
            }
            C7308b c7308bM15624i = c7308b.m15624i();
            if (c7308bM15624i == null) {
                if (this.f29820s) {
                    return null;
                }
                this.f29820s = true;
                return null;
            }
            if (i12 == 0) {
                if (c7308b != C7308b.f30891l) {
                    m15049t(c7308b);
                }
                c7308b = c7308bM15624i;
            } else {
                int iM20329a = AbstractC10964ae.m20329a(c7308b, c7308bM15624i, i11 - i12);
                this.f29818e = c7308b.f29796c;
                m15050x(this.f29819f - ((long) iM20329a));
                int i13 = c7308bM15624i.f29796c;
                int i14 = c7308bM15624i.f29795b;
                if (i13 <= i14) {
                    c7308b.m15622g();
                    c7308b.m15628m(c7308bM15624i.m15622g());
                    c7308bM15624i.m15626k(this.f29814a);
                } else {
                    if (iM20329a < 0) {
                        throw new IllegalArgumentException(AbstractC8471a.m17545f(iM20329a, "startGap shouldn't be negative: ").toString());
                    }
                    if (i14 >= iM20329a) {
                        c7308bM15624i.f29797d = iM20329a;
                    } else {
                        if (i14 != i13) {
                            StringBuilder sbM19444j = AbstractC10177l0.m19444j(iM20329a, "Unable to reserve ", " start gap: there are already ");
                            sbM19444j.append(c7308bM15624i.f29796c - c7308bM15624i.f29795b);
                            sbM19444j.append(" content bytes starting at offset ");
                            sbM19444j.append(c7308bM15624i.f29795b);
                            throw new IllegalStateException(sbM19444j.toString());
                        }
                        if (iM20329a > c7308bM15624i.f29798e) {
                            int i15 = c7308bM15624i.f29799f;
                            if (iM20329a > i15) {
                                throw new IllegalArgumentException(AbstractC6317a.m14163g(iM20329a, i15, "Start gap ", " is bigger than the capacity "));
                            }
                            StringBuilder sbM19444j2 = AbstractC10177l0.m19444j(iM20329a, "Unable to reserve ", " start gap: there are already ");
                            sbM19444j2.append(i15 - c7308bM15624i.f29798e);
                            sbM19444j2.append(" bytes reserved in the end");
                            throw new IllegalStateException(sbM19444j2.toString());
                        }
                        c7308bM15624i.f29796c = iM20329a;
                        c7308bM15624i.f29795b = iM20329a;
                        c7308bM15624i.f29797d = iM20329a;
                    }
                }
                if (c7308b.f29796c - c7308b.f29795b >= i11) {
                    break;
                }
                if (i11 > 8) {
                    throw new IllegalStateException(AbstractC8471a.m17546g(i11, "minSize of ", " is too big (should be less than 8)"));
                }
            }
        }
        return c7308b;
    }

    public final byte readByte() {
        int i11 = this.f29817d;
        int i12 = i11 + 1;
        int i13 = this.f29818e;
        if (i12 < i13) {
            this.f29817d = i12;
            return this.f29816c.get(i11);
        }
        if (i11 >= i13) {
            C7308b c7308bM15045j = m15045j();
            if (this.f29818e - this.f29817d < 1) {
                c7308bM15045j = m15047r(1, c7308bM15045j);
            }
            if (c7308bM15045j == null) {
                AbstractC11210ne.m20505a(1);
                throw null;
            }
            byte bM15023d = c7308bM15045j.m15023d();
            AbstractC7309c.m15630a(this, c7308bM15045j);
            return bM15023d;
        }
        byte b9 = this.f29816c.get(i11);
        this.f29817d = i11;
        C7308b c7308b = this.f29815b;
        if (i11 < 0 || i11 > c7308b.f29796c) {
            int i14 = c7308b.f29795b;
            AbstractC10983be.m20344b(i11 - i14, c7308b.f29796c - i14);
            throw null;
        }
        if (c7308b.f29795b != i11) {
            c7308b.f29795b = i11;
        }
        m15042d(c7308b);
        return b9;
    }

    /* JADX INFO: renamed from: s */
    public final void m15048s() {
        C7308b c7308bM15045j = m15045j();
        C7308b c7308b = C7308b.f30891l;
        if (c7308bM15045j != c7308b) {
            m15051y(c7308b);
            m15050x(0L);
            InterfaceC7650g pool = this.f29814a;
            AbstractC6405j.m14278f(pool, "pool");
            while (c7308bM15045j != null) {
                C7308b c7308bM15622g = c7308bM15045j.m15622g();
                c7308bM15045j.m15626k(pool);
                c7308bM15045j = c7308bM15622g;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m15049t(C7308b c7308b) {
        C7308b c7308bM15622g = c7308b.m15622g();
        if (c7308bM15622g == null) {
            c7308bM15622g = C7308b.f30891l;
        }
        m15051y(c7308bM15622g);
        m15050x(this.f29819f - ((long) (c7308bM15622g.f29796c - c7308bM15622g.f29795b)));
        c7308b.m15626k(this.f29814a);
    }

    /* JADX INFO: renamed from: x */
    public final void m15050x(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "tailRemaining shouldn't be negative: ").toString());
        }
        this.f29819f = j11;
    }

    /* JADX INFO: renamed from: y */
    public final void m15051y(C7308b c7308b) {
        this.f29815b = c7308b;
        this.f29816c = c7308b.f29794a;
        this.f29817d = c7308b.f29795b;
        this.f29818e = c7308b.f29796c;
    }
}
