package p594yr;

import androidx.fragment.app.C0468m0;
import java.util.List;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.C8635i1;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.C8649n0;
import p403qr.C8661r0;
import p403qr.C8668t1;
import p403qr.EnumC8645m;
import p430rr.AbstractC9027h5;
import p430rr.C9020g5;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C12855f extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final C12851c f47566j;

    /* JADX INFO: renamed from: k */
    public final AbstractC8618d f47567k;

    /* JADX INFO: renamed from: l */
    public AbstractC8618d f47568l;

    /* JADX INFO: renamed from: m */
    public AbstractC8618d f47569m;

    /* JADX INFO: renamed from: n */
    public AbstractC8618d f47570n;

    /* JADX INFO: renamed from: o */
    public AbstractC8618d f47571o;

    /* JADX INFO: renamed from: p */
    public EnumC8645m f47572p;

    /* JADX INFO: renamed from: q */
    public AbstractC8652o0 f47573q;

    /* JADX INFO: renamed from: r */
    public boolean f47574r;

    public C12855f(AbstractC8618d abstractC8618d) {
        C12851c c12851c = new C12851c(this);
        this.f47566j = c12851c;
        this.f47569m = c12851c;
        this.f47571o = c12851c;
        this.f47567k = abstractC8618d;
    }

    /* JADX INFO: renamed from: O */
    public static C8635i1 m22353O(List list) {
        C8661r0 c8661r0M17827a = C8661r0.m17827a();
        List listM18341s = AbstractC9027h5.m18341s(list);
        if (listM18341s == null || listM18341s.isEmpty()) {
            return new C8635i1(C8668t1.f36457m.m17841h("No child LB config specified"));
        }
        C8635i1 c8635i1M18340r = AbstractC9027h5.m18340r(listM18341s, c8661r0M17827a);
        C8668t1 c8668t1 = c8635i1M18340r.f36383a;
        if (c8668t1 != null) {
            return new C8635i1(C8668t1.f36457m.m17840g(c8668t1.f36462c).m17841h(c8668t1.f36461b).m17838b("Failed to select child config"));
        }
        C9020g5 c9020g5 = (C9020g5) c8635i1M18340r.f36384b;
        return new C8635i1(new C12854e(c9020g5.f37419a, c9020g5.f37420b));
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: G */
    public final void mo17701G() {
        AbstractC8618d abstractC8618d = this.f47571o;
        if (abstractC8618d == this.f47566j) {
            abstractC8618d = this.f47569m;
        }
        abstractC8618d.mo17701G();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        this.f47571o.mo17702I();
        this.f47569m.mo17702I();
    }

    /* JADX INFO: renamed from: P */
    public final void m22354P() {
        this.f47567k.mo17706N(this.f47572p, this.f47573q);
        this.f47569m.mo17702I();
        this.f47569m = this.f47571o;
        this.f47568l = this.f47570n;
        this.f47571o = this.f47566j;
        this.f47570n = null;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: f */
    public final C8668t1 mo17707f(C8649n0 c8649n0) {
        C12854e c12854e = (C12854e) c8649n0.f36417c;
        AbstractC8618d abstractC8618d = c12854e.f47564a;
        AbstractC12580pf.m22112i(abstractC8618d, "newBalancerFactory");
        boolean zEquals = abstractC8618d.equals(this.f47570n);
        C12851c c12851c = this.f47566j;
        if (!zEquals) {
            this.f47571o.mo17702I();
            this.f47571o = c12851c;
            this.f47570n = null;
            this.f47572p = EnumC8645m.CONNECTING;
            this.f47573q = new C8643l0(C8646m0.f36403g);
            if (!abstractC8618d.equals(this.f47568l)) {
                C12853d c12853d = new C12853d(this);
                AbstractC8618d abstractC8618dMo13235x = abstractC8618d.mo13235x(c12853d);
                c12853d.f47562k = abstractC8618dMo13235x;
                this.f47571o = abstractC8618dMo13235x;
                this.f47570n = abstractC8618d;
                if (!this.f47574r) {
                    m22354P();
                }
            }
        }
        AbstractC8618d abstractC8618d2 = this.f47571o;
        if (abstractC8618d2 == c12851c) {
            abstractC8618d2 = this.f47569m;
        }
        C7238b c7238bM17817a = c8649n0.m17817a();
        c7238bM17817a.f30699d = c12854e.f47565b;
        return abstractC8618d2.mo17707f(c7238bM17817a.m15558j());
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: r */
    public final void mo17716r(C8668t1 c8668t1) {
        AbstractC8618d abstractC8618d = this.f47571o;
        if (abstractC8618d == this.f47566j) {
            abstractC8618d = this.f47569m;
        }
        abstractC8618d.mo17716r(c8668t1);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        AbstractC8618d abstractC8618d = this.f47571o;
        if (abstractC8618d == this.f47566j) {
            abstractC8618d = this.f47569m;
        }
        c0468m0M22073b.m1372j(abstractC8618d, "delegate");
        return c0468m0M22073b.toString();
    }
}
