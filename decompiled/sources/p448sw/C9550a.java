package p448sw;

import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: sw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9550a extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f39186b;

    /* JADX INFO: renamed from: c */
    public int f39187c;

    /* JADX INFO: renamed from: d */
    public int f39188d;

    /* JADX INFO: renamed from: e */
    public int f39189e;

    public /* synthetic */ C9550a(int i11) {
        this.f39186b = i11;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        switch (this.f39186b) {
            case 0:
                C9551b c9551bM18699f = m18699f();
                c9551bM18699f.mo17391b();
                return c9551bM18699f;
            default:
                C9552c c9552cM18700g = m18700g();
                c9552cM18700g.mo17391b();
                return c9552cM18700g;
        }
    }

    public final Object clone() {
        switch (this.f39186b) {
            case 0:
                C9550a c9550a = new C9550a(0);
                c9550a.m18701i(m18699f());
                return c9550a;
            default:
                C9550a c9550a2 = new C9550a(1);
                c9550a2.m18702k(m18700g());
                return c9550a2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:30:0x003f  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        switch (this.f39186b) {
            case 0:
                C9551b c9551b = null;
                try {
                    try {
                        C9551b.f39190H.getClass();
                        m18701i(new C9551b(c10819e));
                        return this;
                    } catch (Throwable th2) {
                        th = th2;
                        if (c9551b != null) {
                            m18701i(c9551b);
                        }
                        throw th;
                    }
                } catch (C10843t e2) {
                    C9551b c9551b2 = (C9551b) e2.f43168a;
                    try {
                        throw e2;
                    } catch (Throwable th3) {
                        th = th3;
                        c9551b = c9551b2;
                        if (c9551b != null) {
                            m18701i(c9551b);
                        }
                        throw th;
                    }
                }
            default:
                C9552c c9552c = null;
                try {
                    try {
                        C9552c.f39198H.getClass();
                        m18702k(new C9552c(c10819e));
                        return this;
                    } catch (C10843t e11) {
                        C9552c c9552c2 = (C9552c) e11.f43168a;
                        try {
                            throw e11;
                        } catch (Throwable th4) {
                            th = th4;
                            c9552c = c9552c2;
                            if (c9552c != null) {
                                m18702k(c9552c);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (c9552c != null) {
                        m18702k(c9552c);
                    }
                    throw th;
                }
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        switch (this.f39186b) {
            case 0:
                m18701i((C9551b) abstractC10839p);
                break;
            default:
                m18702k((C9552c) abstractC10839p);
                break;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C9551b m18699f() {
        C9551b c9551b = new C9551b(this);
        int i11 = this.f39187c;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c9551b.f39194c = this.f39188d;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c9551b.f39195d = this.f39189e;
        c9551b.f39193b = i12;
        return c9551b;
    }

    /* JADX INFO: renamed from: g */
    public C9552c m18700g() {
        C9552c c9552c = new C9552c(this);
        int i11 = this.f39187c;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c9552c.f39202c = this.f39188d;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c9552c.f39203d = this.f39189e;
        c9552c.f39201b = i12;
        return c9552c;
    }

    /* JADX INFO: renamed from: i */
    public void m18701i(C9551b c9551b) {
        if (c9551b == C9551b.f39191s) {
            return;
        }
        int i11 = c9551b.f39193b;
        if ((i11 & 1) == 1) {
            int i12 = c9551b.f39194c;
            this.f39187c = 1 | this.f39187c;
            this.f39188d = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c9551b.f39195d;
            this.f39187c = 2 | this.f39187c;
            this.f39189e = i13;
        }
        this.f43155a = this.f43155a.m20157f(c9551b.f39192a);
    }

    /* JADX INFO: renamed from: k */
    public void m18702k(C9552c c9552c) {
        if (c9552c == C9552c.f39199s) {
            return;
        }
        int i11 = c9552c.f39201b;
        if ((i11 & 1) == 1) {
            int i12 = c9552c.f39202c;
            this.f39187c = 1 | this.f39187c;
            this.f39188d = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c9552c.f39203d;
            this.f39187c = 2 | this.f39187c;
            this.f39189e = i13;
        }
        this.f43155a = this.f43155a.m20157f(c9552c.f39200a);
    }
}
