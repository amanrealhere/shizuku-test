package p108e0;

import p079d0.InterfaceC3684z0;

/* JADX INFO: renamed from: e0.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4161z0 implements InterfaceC4130m0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4104d1 f21242a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4098b1 f21243b;

    public C4161z0(C4104d1 c4104d1, C4098b1 c4098b1) {
        this.f21242a = c4104d1;
        this.f21243b = c4098b1;
    }

    @Override // p108e0.InterfaceC4130m0
    /* JADX INFO: renamed from: a */
    public final float mo11559a(float f11) {
        C4104d1 c4104d1 = this.f21242a;
        long jM11548d = c4104d1.m11548d(c4104d1.m11551g(f11));
        C4104d1 c4104d2 = this.f21243b.f21013a;
        c4104d2.f21031g = 2;
        InterfaceC3684z0 interfaceC3684z0 = c4104d2.f21026b;
        return c4104d1.m11547c(c4104d1.m11550f((interfaceC3684z0 == null || !(c4104d2.f21025a.mo10868l() || c4104d2.f21025a.mo10867k())) ? C4104d1.m11545a(c4104d2, c4104d2.f21032h, jM11548d, 2) : interfaceC3684z0.mo10873d(jM11548d, c4104d2.f21031g, c4104d2.f21034j)));
    }
}
