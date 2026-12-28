package p021ay;

import kotlin.jvm.functions.Function1;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: ay.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0908n0 extends AbstractC0876c1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3961e;

    /* JADX INFO: renamed from: f */
    public final Object f3962f;

    public /* synthetic */ C0908n0(int i11, Object obj) {
        this.f3961e = i11;
        this.f3962f = obj;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: j */
    public final boolean mo2336j() {
        switch (this.f3961e) {
        }
        return false;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: k */
    public final void mo2337k(Throwable th2) {
        switch (this.f3961e) {
            case 0:
                ((InterfaceC0905m0) this.f3962f).dispose();
                break;
            case 1:
                ((Function1) this.f3962f).invoke(th2);
                break;
            default:
                C0879d1 c0879d1 = (C0879d1) this.f3962f;
                Object obj = C0891h1.f3940a.get(m2340i());
                if (!(obj instanceof C0928u)) {
                    c0879d1.resumeWith(AbstractC0878d0.m2353K(obj));
                } else {
                    c0879d1.resumeWith(AbstractC11267qe.m20541a(((C0928u) obj).f3985a));
                }
                break;
        }
    }
}
