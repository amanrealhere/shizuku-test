package pw;

import androidx.fragment.app.C0436e0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p448sw.C9550a;
import p448sw.C9551b;
import p448sw.C9552c;
import p448sw.C9553d;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C8327q extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: H */
    public Serializable f35218H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35219b;

    /* JADX INFO: renamed from: c */
    public int f35220c;

    /* JADX INFO: renamed from: d */
    public Serializable f35221d;

    /* JADX INFO: renamed from: e */
    public Object f35222e;

    /* JADX INFO: renamed from: f */
    public AbstractC10839p f35223f;

    /* JADX INFO: renamed from: s */
    public Serializable f35224s;

    public /* synthetic */ C8327q(int i11) {
        this.f35219b = i11;
    }

    /* JADX INFO: renamed from: i */
    public static C8327q m17446i() {
        C8327q c8327q = new C8327q(0);
        c8327q.f35221d = EnumC8331s.RETURNS_CONSTANT;
        c8327q.f35222e = Collections.EMPTY_LIST;
        c8327q.f35223f = C8345z.f35348X;
        c8327q.f35224s = EnumC8333t.AT_MOST_ONCE;
        c8327q.f35218H = EnumC8329r.CONCLUSION_CONDITION;
        return c8327q;
    }

    /* JADX INFO: renamed from: k */
    public static C8327q m17447k() {
        C8327q c8327q = new C8327q(1);
        c8327q.f35221d = C9551b.f39191s;
        C9552c c9552c = C9552c.f39199s;
        c8327q.f35222e = c9552c;
        c8327q.f35223f = c9552c;
        c8327q.f35224s = c9552c;
        c8327q.f35218H = c9552c;
        return c8327q;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        switch (this.f35219b) {
            case 0:
                C8335u c8335uM17448f = m17448f();
                if (c8335uM17448f.mo17391b()) {
                    return c8335uM17448f;
                }
                throw new C0436e0();
            default:
                C9553d c9553dM17449g = m17449g();
                c9553dM17449g.mo17391b();
                return c9553dM17449g;
        }
    }

    public final Object clone() {
        switch (this.f35219b) {
            case 0:
                C8327q c8327qM17446i = m17446i();
                c8327qM17446i.m17450m(m17448f());
                return c8327qM17446i;
            default:
                C8327q c8327qM17447k = m17447k();
                c8327qM17447k.m17451n(m17449g());
                return c8327qM17447k;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:30:0x003f  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        switch (this.f35219b) {
            case 0:
                C8335u c8335u = null;
                try {
                    try {
                        C8335u.f35271Q.getClass();
                        m17450m(new C8335u(c10819e, c10823g));
                        return this;
                    } catch (Throwable th2) {
                        th = th2;
                        if (c8335u != null) {
                            m17450m(c8335u);
                        }
                        throw th;
                    }
                } catch (C10843t e2) {
                    C8335u c8335u2 = (C8335u) e2.f43168a;
                    try {
                        throw e2;
                    } catch (Throwable th3) {
                        th = th3;
                        c8335u = c8335u2;
                        if (c8335u != null) {
                            m17450m(c8335u);
                        }
                        throw th;
                    }
                }
            default:
                C9553d c9553d = null;
                try {
                    try {
                        C9553d.f39207Q.getClass();
                        m17451n(new C9553d(c10819e, c10823g));
                        return this;
                    } catch (C10843t e11) {
                        C9553d c9553d2 = (C9553d) e11.f43168a;
                        try {
                            throw e11;
                        } catch (Throwable th4) {
                            th = th4;
                            c9553d = c9553d2;
                            if (c9553d != null) {
                                m17451n(c9553d);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (c9553d != null) {
                        m17451n(c9553d);
                    }
                    throw th;
                }
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        switch (this.f35219b) {
            case 0:
                m17450m((C8335u) abstractC10839p);
                break;
            default:
                m17451n((C9553d) abstractC10839p);
                break;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C8335u m17448f() {
        C8335u c8335u = new C8335u(this);
        int i11 = this.f35220c;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8335u.f35276c = (EnumC8331s) this.f35221d;
        if ((i11 & 2) == 2) {
            this.f35222e = Collections.unmodifiableList((List) this.f35222e);
            this.f35220c &= -3;
        }
        c8335u.f35277d = (List) this.f35222e;
        if ((i11 & 4) == 4) {
            i12 |= 2;
        }
        c8335u.f35278e = (C8345z) this.f35223f;
        if ((i11 & 8) == 8) {
            i12 |= 4;
        }
        c8335u.f35279f = (EnumC8333t) this.f35224s;
        if ((i11 & 16) == 16) {
            i12 |= 8;
        }
        c8335u.f35280s = (EnumC8329r) this.f35218H;
        c8335u.f35275b = i12;
        return c8335u;
    }

    /* JADX INFO: renamed from: g */
    public C9553d m17449g() {
        C9553d c9553d = new C9553d(this);
        int i11 = this.f35220c;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c9553d.f39212c = (C9551b) this.f35221d;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c9553d.f39213d = (C9552c) this.f35222e;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c9553d.f39214e = (C9552c) this.f35223f;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c9553d.f39215f = (C9552c) this.f35224s;
        if ((i11 & 16) == 16) {
            i12 |= 16;
        }
        c9553d.f39216s = (C9552c) this.f35218H;
        c9553d.f39211b = i12;
        return c9553d;
    }

    /* JADX INFO: renamed from: m */
    public void m17450m(C8335u c8335u) {
        C8345z c8345z;
        if (c8335u == C8335u.f35270M) {
            return;
        }
        if ((c8335u.f35275b & 1) == 1) {
            EnumC8331s enumC8331s = c8335u.f35276c;
            enumC8331s.getClass();
            this.f35220c = 1 | this.f35220c;
            this.f35221d = enumC8331s;
        }
        if (!c8335u.f35277d.isEmpty()) {
            if (((List) this.f35222e).isEmpty()) {
                this.f35222e = c8335u.f35277d;
                this.f35220c &= -3;
            } else {
                if ((this.f35220c & 2) != 2) {
                    this.f35222e = new ArrayList((List) this.f35222e);
                    this.f35220c |= 2;
                }
                ((List) this.f35222e).addAll(c8335u.f35277d);
            }
        }
        if ((c8335u.f35275b & 2) == 2) {
            C8345z c8345z2 = c8335u.f35278e;
            if ((this.f35220c & 4) != 4 || (c8345z = (C8345z) this.f35223f) == C8345z.f35348X) {
                this.f35223f = c8345z2;
            } else {
                C8341x c8341xM17467g = C8341x.m17467g();
                c8341xM17467g.m17469i(c8345z);
                c8341xM17467g.m17469i(c8345z2);
                this.f35223f = c8341xM17467g.m17468f();
            }
            this.f35220c |= 4;
        }
        if ((c8335u.f35275b & 4) == 4) {
            EnumC8333t enumC8333t = c8335u.f35279f;
            enumC8333t.getClass();
            this.f35220c |= 8;
            this.f35224s = enumC8333t;
        }
        if ((c8335u.f35275b & 8) == 8) {
            EnumC8329r enumC8329r = c8335u.f35280s;
            enumC8329r.getClass();
            this.f35220c |= 16;
            this.f35218H = enumC8329r;
        }
        this.f43155a = this.f43155a.m20157f(c8335u.f35274a);
    }

    /* JADX INFO: renamed from: n */
    public void m17451n(C9553d c9553d) {
        C9552c c9552c;
        C9552c c9552c2;
        C9552c c9552c3;
        C9552c c9552c4;
        C9551b c9551b;
        if (c9553d == C9553d.f39206M) {
            return;
        }
        if ((c9553d.f39211b & 1) == 1) {
            C9551b c9551b2 = c9553d.f39212c;
            if ((this.f35220c & 1) != 1 || (c9551b = (C9551b) this.f35221d) == C9551b.f39191s) {
                this.f35221d = c9551b2;
            } else {
                C9550a c9550a = new C9550a(0);
                c9550a.m18701i(c9551b);
                c9550a.m18701i(c9551b2);
                this.f35221d = c9550a.m18699f();
            }
            this.f35220c |= 1;
        }
        if ((c9553d.f39211b & 2) == 2) {
            C9552c c9552c5 = c9553d.f39213d;
            if ((this.f35220c & 2) != 2 || (c9552c4 = (C9552c) this.f35222e) == C9552c.f39199s) {
                this.f35222e = c9552c5;
            } else {
                C9550a c9550aM18703i = C9552c.m18703i(c9552c4);
                c9550aM18703i.m18702k(c9552c5);
                this.f35222e = c9550aM18703i.m18700g();
            }
            this.f35220c |= 2;
        }
        if (c9553d.m18704i()) {
            C9552c c9552c6 = c9553d.f39214e;
            if ((this.f35220c & 4) != 4 || (c9552c3 = (C9552c) this.f35223f) == C9552c.f39199s) {
                this.f35223f = c9552c6;
            } else {
                C9550a c9550aM18703i2 = C9552c.m18703i(c9552c3);
                c9550aM18703i2.m18702k(c9552c6);
                this.f35223f = c9550aM18703i2.m18700g();
            }
            this.f35220c |= 4;
        }
        if ((c9553d.f39211b & 8) == 8) {
            C9552c c9552c7 = c9553d.f39215f;
            if ((this.f35220c & 8) != 8 || (c9552c2 = (C9552c) this.f35224s) == C9552c.f39199s) {
                this.f35224s = c9552c7;
            } else {
                C9550a c9550aM18703i3 = C9552c.m18703i(c9552c2);
                c9550aM18703i3.m18702k(c9552c7);
                this.f35224s = c9550aM18703i3.m18700g();
            }
            this.f35220c |= 8;
        }
        if ((c9553d.f39211b & 16) == 16) {
            C9552c c9552c8 = c9553d.f39216s;
            if ((this.f35220c & 16) != 16 || (c9552c = (C9552c) this.f35218H) == C9552c.f39199s) {
                this.f35218H = c9552c8;
            } else {
                C9550a c9550aM18703i4 = C9552c.m18703i(c9552c);
                c9550aM18703i4.m18702k(c9552c8);
                this.f35218H = c9550aM18703i4.m18700g();
            }
            this.f35220c |= 16;
        }
        this.f43155a = this.f43155a.m20157f(c9553d.f39210a);
    }
}
