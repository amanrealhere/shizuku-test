package pw;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10833l;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8300e0 extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public C8346z0 f34976H;

    /* JADX INFO: renamed from: L */
    public C8307g1 f34977L;

    /* JADX INFO: renamed from: d */
    public int f34978d;

    /* JADX INFO: renamed from: e */
    public List f34979e;

    /* JADX INFO: renamed from: f */
    public List f34980f;

    /* JADX INFO: renamed from: s */
    public List f34981s;

    /* JADX INFO: renamed from: i */
    public static C8300e0 m17408i() {
        C8300e0 c8300e0 = new C8300e0();
        List list = Collections.EMPTY_LIST;
        c8300e0.f34979e = list;
        c8300e0.f34980f = list;
        c8300e0.f34981s = list;
        c8300e0.f34976H = C8346z0.f35362s;
        c8300e0.f34977L = C8307g1.f35022e;
        return c8300e0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8303f0 c8303f0M17409g = m17409g();
        if (c8303f0M17409g.mo17391b()) {
            return c8303f0M17409g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8300e0 c8300e0M17408i = m17408i();
        c8300e0M17408i.m17410k(m17409g());
        return c8300e0M17408i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8303f0 c8303f0 = null;
        try {
            try {
                C8303f0.f34991X.getClass();
                m17410k(new C8303f0(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8303f0 c8303f1 = (C8303f0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8303f0 = c8303f1;
                    if (c8303f0 != null) {
                        m17410k(c8303f0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8303f0 != null) {
                m17410k(c8303f0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17410k((C8303f0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8303f0 m17409g() {
        C8303f0 c8303f0 = new C8303f0(this);
        int i11 = this.f34978d;
        if ((i11 & 1) == 1) {
            this.f34979e = Collections.unmodifiableList(this.f34979e);
            this.f34978d &= -2;
        }
        c8303f0.f34997d = this.f34979e;
        if ((this.f34978d & 2) == 2) {
            this.f34980f = Collections.unmodifiableList(this.f34980f);
            this.f34978d &= -3;
        }
        c8303f0.f34998e = this.f34980f;
        if ((this.f34978d & 4) == 4) {
            this.f34981s = Collections.unmodifiableList(this.f34981s);
            this.f34978d &= -5;
        }
        c8303f0.f34999f = this.f34981s;
        int i12 = (i11 & 8) != 8 ? 0 : 1;
        c8303f0.f35000s = this.f34976H;
        if ((i11 & 16) == 16) {
            i12 |= 2;
        }
        c8303f0.f34992H = this.f34977L;
        c8303f0.f34996c = i12;
        return c8303f0;
    }

    /* JADX INFO: renamed from: k */
    public final void m17410k(C8303f0 c8303f0) {
        C8307g1 c8307g1;
        C8346z0 c8346z0;
        if (c8303f0 == C8303f0.f34990Q) {
            return;
        }
        if (!c8303f0.f34997d.isEmpty()) {
            if (this.f34979e.isEmpty()) {
                this.f34979e = c8303f0.f34997d;
                this.f34978d &= -2;
            } else {
                if ((this.f34978d & 1) != 1) {
                    this.f34979e = new ArrayList(this.f34979e);
                    this.f34978d |= 1;
                }
                this.f34979e.addAll(c8303f0.f34997d);
            }
        }
        if (!c8303f0.f34998e.isEmpty()) {
            if (this.f34980f.isEmpty()) {
                this.f34980f = c8303f0.f34998e;
                this.f34978d &= -3;
            } else {
                if ((this.f34978d & 2) != 2) {
                    this.f34980f = new ArrayList(this.f34980f);
                    this.f34978d |= 2;
                }
                this.f34980f.addAll(c8303f0.f34998e);
            }
        }
        if (!c8303f0.f34999f.isEmpty()) {
            if (this.f34981s.isEmpty()) {
                this.f34981s = c8303f0.f34999f;
                this.f34978d &= -5;
            } else {
                if ((this.f34978d & 4) != 4) {
                    this.f34981s = new ArrayList(this.f34981s);
                    this.f34978d |= 4;
                }
                this.f34981s.addAll(c8303f0.f34999f);
            }
        }
        if ((c8303f0.f34996c & 1) == 1) {
            C8346z0 c8346z1 = c8303f0.f35000s;
            if ((this.f34978d & 8) != 8 || (c8346z0 = this.f34976H) == C8346z0.f35362s) {
                this.f34976H = c8346z1;
            } else {
                C8305g c8305gM17470i = C8346z0.m17470i(c8346z0);
                c8305gM17470i.m17415m(c8346z1);
                this.f34976H = c8305gM17470i.m17413g();
            }
            this.f34978d |= 8;
        }
        if ((c8303f0.f34996c & 2) == 2) {
            C8307g1 c8307g2 = c8303f0.f34992H;
            if ((this.f34978d & 16) != 16 || (c8307g1 = this.f34977L) == C8307g1.f35022e) {
                this.f34977L = c8307g2;
            } else {
                C8323o c8323o = new C8323o(2);
                c8323o.f35201d = Collections.EMPTY_LIST;
                c8323o.m17441p(c8307g1);
                c8323o.m17441p(c8307g2);
                this.f34977L = c8323o.m17437k();
            }
            this.f34978d |= 16;
        }
        m20208f(c8303f0);
        this.f43155a = this.f43155a.m20157f(c8303f0.f34995b);
    }
}
