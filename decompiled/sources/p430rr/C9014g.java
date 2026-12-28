package p430rr;

import p403qr.AbstractC8618d;
import p403qr.AbstractC8658q0;
import p403qr.C8606a;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.C8649n0;
import p403qr.C8668t1;
import p403qr.EnumC8614c;
import p403qr.EnumC8645m;

/* JADX INFO: renamed from: rr.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9014g extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f37407j;

    /* JADX INFO: renamed from: k */
    public AbstractC8618d f37408k;

    /* JADX INFO: renamed from: l */
    public AbstractC8658q0 f37409l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C9021h f37410m;

    public C9014g(C9021h c9021h, AbstractC8618d abstractC8618d) {
        this.f37410m = c9021h;
        this.f37407j = abstractC8618d;
        AbstractC8658q0 abstractC8658q0 = c9021h.f37422l;
        this.f37409l = abstractC8658q0;
        this.f37408k = abstractC8658q0.mo13235x(abstractC8618d);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: G */
    public final void mo17701G() {
        this.f37408k.mo17701G();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        this.f37408k.mo17702I();
        this.f37408k = null;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: f */
    public final C8668t1 mo17707f(C8649n0 c8649n0) {
        C9020g5 c9020g5 = (C9020g5) c8649n0.f36417c;
        if (c9020g5 == null) {
            c9020g5 = new C9020g5(this.f37410m.f37422l, null);
        }
        Object obj = c9020g5.f37420b;
        AbstractC8658q0 abstractC8658q0 = c9020g5.f37419a;
        AbstractC8658q0 abstractC8658q1 = this.f37409l;
        AbstractC8618d abstractC8618d = this.f37407j;
        if (abstractC8658q1 == null || !abstractC8658q0.mo13233O().equals(this.f37409l.mo13233O())) {
            abstractC8618d.mo17706N(EnumC8645m.CONNECTING, new C8643l0(C8646m0.f36403g));
            this.f37408k.mo17702I();
            this.f37409l = abstractC8658q0;
            AbstractC8618d abstractC8618d2 = this.f37408k;
            this.f37408k = abstractC8658q0.mo13235x(abstractC8618d);
            abstractC8618d.mo17711l().mo17718v(EnumC8614c.INFO, "Load balancer changed from {0} to {1}", abstractC8618d2.getClass().getSimpleName(), this.f37408k.getClass().getSimpleName());
        }
        if (obj != null) {
            abstractC8618d.mo17711l().mo17718v(EnumC8614c.DEBUG, "Load-balancing config: {0}", obj);
        }
        AbstractC8618d abstractC8618d3 = this.f37408k;
        C8606a c8606a = C8606a.f36290b;
        return abstractC8618d3.mo17707f(new C8649n0(c8649n0.f36415a, c8649n0.f36416b, obj));
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: r */
    public final void mo17716r(C8668t1 c8668t1) {
        this.f37408k.mo17716r(c8668t1);
    }
}
