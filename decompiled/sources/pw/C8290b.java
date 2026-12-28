package pw;

import androidx.fragment.app.C0436e0;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.C10846w;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8290b extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f34897b;

    /* JADX INFO: renamed from: c */
    public int f34898c;

    /* JADX INFO: renamed from: d */
    public int f34899d;

    /* JADX INFO: renamed from: e */
    public Object f34900e;

    public /* synthetic */ C8290b(int i11) {
        this.f34897b = i11;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        switch (this.f34897b) {
            case 0:
                C8302f c8302fM17386f = m17386f();
                if (c8302fM17386f.mo17391b()) {
                    return c8302fM17386f;
                }
                throw new C0436e0();
            default:
                C8317l c8317lM17387g = m17387g();
                if (c8317lM17387g.mo17391b()) {
                    return c8317lM17387g;
                }
                throw new C0436e0();
        }
    }

    public final Object clone() {
        switch (this.f34897b) {
            case 0:
                C8290b c8290b = new C8290b(0);
                c8290b.f34900e = C8299e.f34959h2;
                c8290b.m17388i(m17386f());
                return c8290b;
            default:
                C8290b c8290b2 = new C8290b(1);
                c8290b2.f34900e = AbstractC10817d.f43128a;
                c8290b2.m17389k(m17387g());
                return c8290b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:30:0x003f  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        switch (this.f34897b) {
            case 0:
                C8302f c8302f = null;
                try {
                    try {
                        C8302f.f34982H.getClass();
                        m17388i(new C8302f(c10819e, c10823g));
                        return this;
                    } catch (Throwable th2) {
                        th = th2;
                        if (c8302f != null) {
                            m17388i(c8302f);
                        }
                        throw th;
                    }
                } catch (C10843t e2) {
                    C8302f c8302f2 = (C8302f) e2.f43168a;
                    try {
                        throw e2;
                    } catch (Throwable th3) {
                        th = th3;
                        c8302f = c8302f2;
                        if (c8302f != null) {
                            m17388i(c8302f);
                        }
                        throw th;
                    }
                }
            default:
                C8317l c8317l = null;
                try {
                    try {
                        C8317l.f35159H.getClass();
                        m17389k(new C8317l(c10819e));
                        return this;
                    } catch (C10843t e11) {
                        C8317l c8317l2 = (C8317l) e11.f43168a;
                        try {
                            throw e11;
                        } catch (Throwable th4) {
                            th = th4;
                            c8317l = c8317l2;
                            if (c8317l != null) {
                                m17389k(c8317l);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (c8317l != null) {
                        m17389k(c8317l);
                    }
                    throw th;
                }
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        switch (this.f34897b) {
            case 0:
                m17388i((C8302f) abstractC10839p);
                break;
            default:
                m17389k((C8317l) abstractC10839p);
                break;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C8302f m17386f() {
        C8302f c8302f = new C8302f(this);
        int i11 = this.f34898c;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8302f.f34986c = this.f34899d;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8302f.f34987d = (C8299e) this.f34900e;
        c8302f.f34985b = i12;
        return c8302f;
    }

    /* JADX INFO: renamed from: g */
    public C8317l m17387g() {
        C8317l c8317l = new C8317l(this);
        int i11 = this.f34898c;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8317l.f35163c = this.f34899d;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8317l.f35164d = (C10846w) this.f34900e;
        c8317l.f35162b = i12;
        return c8317l;
    }

    /* JADX INFO: renamed from: i */
    public void m17388i(C8302f c8302f) {
        C8299e c8299e;
        if (c8302f == C8302f.f34983s) {
            return;
        }
        int i11 = c8302f.f34985b;
        if ((i11 & 1) == 1) {
            int i12 = c8302f.f34986c;
            this.f34898c = 1 | this.f34898c;
            this.f34899d = i12;
        }
        if ((i11 & 2) == 2) {
            C8299e c8299e2 = c8302f.f34987d;
            if ((this.f34898c & 2) != 2 || (c8299e = (C8299e) this.f34900e) == C8299e.f34959h2) {
                this.f34900e = c8299e2;
            } else {
                C8293c c8293cM17406j = C8299e.m17406j(c8299e);
                c8293cM17406j.m17400i(c8299e2);
                this.f34900e = c8293cM17406j.m17399f();
            }
            this.f34898c |= 2;
        }
        this.f43155a = this.f43155a.m20157f(c8302f.f34984a);
    }

    /* JADX INFO: renamed from: k */
    public void m17389k(C8317l c8317l) {
        if (c8317l == C8317l.f35160s) {
            return;
        }
        int i11 = c8317l.f35162b;
        if ((i11 & 1) == 1) {
            int i12 = c8317l.f35163c;
            this.f34898c = 1 | this.f34898c;
            this.f34899d = i12;
        }
        if ((i11 & 2) == 2) {
            C10846w c10846w = c8317l.f35164d;
            c10846w.getClass();
            this.f34898c = 2 | this.f34898c;
            this.f34900e = c10846w;
        }
        this.f43155a = this.f43155a.m20157f(c8317l.f35161a);
    }
}
