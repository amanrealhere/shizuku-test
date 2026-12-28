package p594yr;

import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.C8606a;
import p403qr.C8646m0;
import p430rr.C8977a4;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C12856g extends AbstractC8652o0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47575a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8652o0 f47576b;

    public /* synthetic */ C12856g(AbstractC8652o0 abstractC8652o0, int i11) {
        this.f47575a = i11;
        this.f47576b = abstractC8652o0;
    }

    @Override // p403qr.AbstractC8652o0
    /* JADX INFO: renamed from: a */
    public final C8646m0 mo17808a(C8977a4 c8977a4) {
        switch (this.f47575a) {
            case 0:
                C8646m0 c8646m0Mo17808a = this.f47576b.mo17808a(c8977a4);
                AbstractC8618d abstractC8618d = c8646m0Mo17808a.f36404a;
                if (!(abstractC8618d instanceof C12857h)) {
                    return c8646m0Mo17808a;
                }
                AbstractC8618d abstractC8618d2 = ((C12857h) abstractC8618d).f47577j;
                AbstractC12580pf.m22112i(abstractC8618d2, "subchannel");
                return new C8646m0(abstractC8618d2, c8646m0Mo17808a.f36405b, c8646m0Mo17808a.f36406c, c8646m0Mo17808a.f36407d, c8646m0Mo17808a.f36408e, c8646m0Mo17808a.f36409f);
            default:
                C8646m0 c8646m0Mo17808a2 = this.f47576b.mo17808a(c8977a4);
                AbstractC8618d abstractC8618d3 = c8646m0Mo17808a2.f36404a;
                if (abstractC8618d3 == null) {
                    return c8646m0Mo17808a2;
                }
                C8606a attributes = abstractC8618d3.getAttributes();
                C12861l c12861l = (C12861l) attributes.f36291a.get(C12871v.f47629s);
                if (abstractC8618d3 instanceof C12870u) {
                    abstractC8618d3 = ((C12870u) abstractC8618d3).f47622j;
                }
                AbstractC8618d abstractC8618d4 = abstractC8618d3;
                AbstractC12580pf.m22112i(abstractC8618d4, "subchannel");
                C8646m0 c8646m0 = new C8646m0(abstractC8618d4, c8646m0Mo17808a2.f36405b, c8646m0Mo17808a2.f36406c, c8646m0Mo17808a2.f36407d, c8646m0Mo17808a2.f36408e, c8646m0Mo17808a2.f36409f);
                return new C8646m0(abstractC8618d4, new C12869t(c12861l, c8646m0Mo17808a2.f36405b), c8646m0.f36406c, c8646m0.f36407d, c8646m0.f36408e, c8646m0.f36409f);
        }
    }
}
