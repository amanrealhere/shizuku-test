package p382q0;

import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p042c2.AbstractC1426f;
import p042c2.InterfaceC1444l;
import p042c2.InterfaceC1483y;
import p135f1.AbstractC4518k;
import p163g0.C4947c0;
import p494v2.C10644e;

/* JADX INFO: renamed from: q0.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8448u0 extends AbstractC4518k implements InterfaceC1444l, InterfaceC1483y {
    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        float f11 = ((C10644e) AbstractC1426f.m3124i(this, AbstractC8440s0.f35815a)).f42520a;
        float f12 = 0;
        if (f11 < f12) {
            f11 = f12;
        }
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(j11);
        boolean z9 = this.f22173Y && !Float.isNaN(f11) && Float.compare(f11, f12) > 0;
        int iMo119T = Float.isNaN(f11) ? 0 : interfaceC0039k0.mo119T(f11);
        int iMax = z9 ? Math.max(abstractC0055s0Mo94z.f104a, iMo119T) : abstractC0055s0Mo94z.f104a;
        int iMax2 = z9 ? Math.max(abstractC0055s0Mo94z.f105b, iMo119T) : abstractC0055s0Mo94z.f105b;
        return interfaceC0039k0.mo109U(iMax, iMax2, C7340w.f30922a, new C4947c0(iMax, abstractC0055s0Mo94z, iMax2));
    }
}
