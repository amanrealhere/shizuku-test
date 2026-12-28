package p079d0;

import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.InterfaceC1415b2;
import p042c2.InterfaceC1456p;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: d0.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3635d0 extends AbstractC4518k implements InterfaceC1415b2, InterfaceC1456p {

    /* JADX INFO: renamed from: h2 */
    public static final C3678w0 f19605h2 = new C3678w0(5);

    /* JADX INFO: renamed from: V1 */
    public AbstractC1440j1 f19606V1;

    /* JADX INFO: renamed from: Z */
    public boolean f19607Z;

    @Override // p042c2.InterfaceC1415b2
    /* JADX INFO: renamed from: g */
    public final Object mo3081g() {
        return f19605h2;
    }

    @Override // p042c2.InterfaceC1456p
    /* JADX INFO: renamed from: g0 */
    public final void mo3094g0(AbstractC1440j1 abstractC1440j1) {
        C3638e0 c3638e0M10863v0;
        this.f19606V1 = abstractC1440j1;
        if (this.f19607Z) {
            if (!abstractC1440j1.mo3073B0().f22173Y) {
                C3638e0 c3638e0M10863v1 = m10863v0();
                if (c3638e0M10863v1 != null) {
                    c3638e0M10863v1.m10864v0(null);
                    return;
                }
                return;
            }
            AbstractC1440j1 abstractC1440j2 = this.f19606V1;
            if (abstractC1440j2 == null || !abstractC1440j2.mo3073B0().f22173Y || (c3638e0M10863v0 = m10863v0()) == null) {
                return;
            }
            c3638e0M10863v0.m10864v0(this.f19606V1);
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    /* JADX INFO: renamed from: v0 */
    public final C3638e0 m10863v0() {
        if (!this.f22173Y) {
            return null;
        }
        InterfaceC1415b2 interfaceC1415b2M3125j = AbstractC1426f.m3125j(this, C3638e0.f19614V1);
        if (interfaceC1415b2M3125j instanceof C3638e0) {
            return (C3638e0) interfaceC1415b2M3125j;
        }
        return null;
    }
}
