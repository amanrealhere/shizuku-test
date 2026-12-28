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
import p511vw.C10844u;

/* JADX INFO: renamed from: pw.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8306g0 extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public List f35017H;

    /* JADX INFO: renamed from: d */
    public int f35018d;

    /* JADX INFO: renamed from: e */
    public C8324o0 f35019e;

    /* JADX INFO: renamed from: f */
    public C8322n0 f35020f;

    /* JADX INFO: renamed from: s */
    public C8303f0 f35021s;

    /* JADX INFO: renamed from: i */
    public static C8306g0 m17416i() {
        C8306g0 c8306g0 = new C8306g0();
        c8306g0.f35019e = C8324o0.f35202e;
        c8306g0.f35020f = C8322n0.f35193e;
        c8306g0.f35021s = C8303f0.f34990Q;
        c8306g0.f35017H = Collections.EMPTY_LIST;
        return c8306g0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8309h0 c8309h0M17417g = m17417g();
        if (c8309h0M17417g.mo17391b()) {
            return c8309h0M17417g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8306g0 c8306g0M17416i = m17416i();
        c8306g0M17416i.m17418k(m17417g());
        return c8306g0M17416i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8309h0 c8309h0 = null;
        try {
            try {
                C8309h0.f35037Q.getClass();
                m17418k(new C8309h0(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8309h0 c8309h1 = (C8309h0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8309h0 = c8309h1;
                    if (c8309h0 != null) {
                        m17418k(c8309h0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8309h0 != null) {
                m17418k(c8309h0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17418k((C8309h0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8309h0 m17417g() {
        C8309h0 c8309h0 = new C8309h0(this);
        int i11 = this.f35018d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8309h0.f35042d = this.f35019e;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8309h0.f35043e = this.f35020f;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8309h0.f35044f = this.f35021s;
        if ((i11 & 8) == 8) {
            this.f35017H = Collections.unmodifiableList(this.f35017H);
            this.f35018d &= -9;
        }
        c8309h0.f35045s = this.f35017H;
        c8309h0.f35041c = i12;
        return c8309h0;
    }

    /* JADX INFO: renamed from: k */
    public final void m17418k(C8309h0 c8309h0) {
        C8303f0 c8303f0;
        C8322n0 c8322n0;
        C8324o0 c8324o0;
        if (c8309h0 == C8309h0.f35036M) {
            return;
        }
        if ((c8309h0.f35041c & 1) == 1) {
            C8324o0 c8324o1 = c8309h0.f35042d;
            if ((this.f35018d & 1) != 1 || (c8324o0 = this.f35019e) == C8324o0.f35202e) {
                this.f35019e = c8324o1;
            } else {
                C8323o c8323o = new C8323o(3);
                c8323o.f35201d = C10844u.f43169b;
                c8323o.m17440o(c8324o0);
                c8323o.m17440o(c8324o1);
                this.f35019e = c8323o.m17436i();
            }
            this.f35018d |= 1;
        }
        if ((c8309h0.f35041c & 2) == 2) {
            C8322n0 c8322n1 = c8309h0.f35043e;
            if ((this.f35018d & 2) != 2 || (c8322n0 = this.f35020f) == C8322n0.f35193e) {
                this.f35020f = c8322n1;
            } else {
                C8323o c8323o2 = new C8323o(1);
                c8323o2.f35201d = Collections.EMPTY_LIST;
                c8323o2.m17439n(c8322n0);
                c8323o2.m17439n(c8322n1);
                this.f35020f = c8323o2.m17435g();
            }
            this.f35018d |= 2;
        }
        if ((c8309h0.f35041c & 4) == 4) {
            C8303f0 c8303f1 = c8309h0.f35044f;
            if ((this.f35018d & 4) != 4 || (c8303f0 = this.f35021s) == C8303f0.f34990Q) {
                this.f35021s = c8303f1;
            } else {
                C8300e0 c8300e0M17408i = C8300e0.m17408i();
                c8300e0M17408i.m17410k(c8303f0);
                c8300e0M17408i.m17410k(c8303f1);
                this.f35021s = c8300e0M17408i.m17409g();
            }
            this.f35018d |= 4;
        }
        if (!c8309h0.f35045s.isEmpty()) {
            if (this.f35017H.isEmpty()) {
                this.f35017H = c8309h0.f35045s;
                this.f35018d &= -9;
            } else {
                if ((this.f35018d & 8) != 8) {
                    this.f35017H = new ArrayList(this.f35017H);
                    this.f35018d |= 8;
                }
                this.f35017H.addAll(c8309h0.f35045s);
            }
        }
        m20208f(c8309h0);
        this.f43155a = this.f43155a.m20157f(c8309h0.f35040b);
    }
}
