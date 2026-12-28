package pw;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8305g extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35013b;

    /* JADX INFO: renamed from: c */
    public int f35014c;

    /* JADX INFO: renamed from: d */
    public List f35015d;

    /* JADX INFO: renamed from: e */
    public int f35016e;

    public /* synthetic */ C8305g(int i11) {
        this.f35013b = i11;
    }

    /* JADX INFO: renamed from: i */
    public static C8305g m17411i() {
        C8305g c8305g = new C8305g(1);
        c8305g.f35015d = Collections.EMPTY_LIST;
        c8305g.f35016e = -1;
        return c8305g;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        switch (this.f35013b) {
            case 0:
                C8308h c8308hM17412f = m17412f();
                if (c8308hM17412f.mo17391b()) {
                    return c8308hM17412f;
                }
                throw new C0436e0();
            default:
                C8346z0 c8346z0M17413g = m17413g();
                if (c8346z0M17413g.mo17391b()) {
                    return c8346z0M17413g;
                }
                throw new C0436e0();
        }
    }

    public final Object clone() {
        switch (this.f35013b) {
            case 0:
                C8305g c8305g = new C8305g(0);
                c8305g.f35015d = Collections.EMPTY_LIST;
                c8305g.m17414k(m17412f());
                return c8305g;
            default:
                C8305g c8305gM17411i = m17411i();
                c8305gM17411i.m17415m(m17413g());
                return c8305gM17411i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:30:0x003d  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        switch (this.f35013b) {
            case 0:
                C8308h c8308h = null;
                try {
                    try {
                        m17414k((C8308h) C8308h.f35028H.mo17376a(c10819e, c10823g));
                        return this;
                    } catch (Throwable th2) {
                        th = th2;
                        if (c8308h != null) {
                            m17414k(c8308h);
                        }
                        throw th;
                    }
                } catch (C10843t e2) {
                    C8308h c8308h2 = (C8308h) e2.f43168a;
                    try {
                        throw e2;
                    } catch (Throwable th3) {
                        th = th3;
                        c8308h = c8308h2;
                        if (c8308h != null) {
                            m17414k(c8308h);
                        }
                        throw th;
                    }
                }
            default:
                C8346z0 c8346z0 = null;
                try {
                    try {
                        C8346z0.f35361H.getClass();
                        m17415m(new C8346z0(c10819e, c10823g));
                        return this;
                    } catch (C10843t e11) {
                        C8346z0 c8346z1 = (C8346z0) e11.f43168a;
                        try {
                            throw e11;
                        } catch (Throwable th4) {
                            th = th4;
                            c8346z0 = c8346z1;
                            if (c8346z0 != null) {
                                m17415m(c8346z0);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (c8346z0 != null) {
                        m17415m(c8346z0);
                    }
                    throw th;
                }
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        switch (this.f35013b) {
            case 0:
                m17414k((C8308h) abstractC10839p);
                break;
            default:
                m17415m((C8346z0) abstractC10839p);
                break;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C8308h m17412f() {
        C8308h c8308h = new C8308h(this);
        int i11 = this.f35014c;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8308h.f35032c = this.f35016e;
        if ((i11 & 2) == 2) {
            this.f35015d = Collections.unmodifiableList(this.f35015d);
            this.f35014c &= -3;
        }
        c8308h.f35033d = this.f35015d;
        c8308h.f35031b = i12;
        return c8308h;
    }

    /* JADX INFO: renamed from: g */
    public C8346z0 m17413g() {
        C8346z0 c8346z0 = new C8346z0(this);
        int i11 = this.f35014c;
        if ((i11 & 1) == 1) {
            this.f35015d = Collections.unmodifiableList(this.f35015d);
            this.f35014c &= -2;
        }
        c8346z0.f35365c = this.f35015d;
        int i12 = (i11 & 2) != 2 ? 0 : 1;
        c8346z0.f35366d = this.f35016e;
        c8346z0.f35364b = i12;
        return c8346z0;
    }

    /* JADX INFO: renamed from: k */
    public void m17414k(C8308h c8308h) {
        if (c8308h == C8308h.f35029s) {
            return;
        }
        if ((c8308h.f35031b & 1) == 1) {
            int i11 = c8308h.f35032c;
            this.f35014c = 1 | this.f35014c;
            this.f35016e = i11;
        }
        if (!c8308h.f35033d.isEmpty()) {
            if (this.f35015d.isEmpty()) {
                this.f35015d = c8308h.f35033d;
                this.f35014c &= -3;
            } else {
                if ((this.f35014c & 2) != 2) {
                    this.f35015d = new ArrayList(this.f35015d);
                    this.f35014c |= 2;
                }
                this.f35015d.addAll(c8308h.f35033d);
            }
        }
        this.f43155a = this.f43155a.m20157f(c8308h.f35030a);
    }

    /* JADX INFO: renamed from: m */
    public void m17415m(C8346z0 c8346z0) {
        if (c8346z0 == C8346z0.f35362s) {
            return;
        }
        if (!c8346z0.f35365c.isEmpty()) {
            if (this.f35015d.isEmpty()) {
                this.f35015d = c8346z0.f35365c;
                this.f35014c &= -2;
            } else {
                if ((this.f35014c & 1) != 1) {
                    this.f35015d = new ArrayList(this.f35015d);
                    this.f35014c |= 1;
                }
                this.f35015d.addAll(c8346z0.f35365c);
            }
        }
        if ((c8346z0.f35364b & 1) == 1) {
            int i11 = c8346z0.f35366d;
            this.f35014c |= 2;
            this.f35016e = i11;
        }
        this.f43155a = this.f43155a.m20157f(c8346z0.f35363a);
    }
}
