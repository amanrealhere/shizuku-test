package p021ay;

import p203hy.C5523h;

/* JADX INFO: renamed from: ay.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0882e1 extends AbstractC0876c1 {

    /* JADX INFO: renamed from: H */
    public final Object f3920H;

    /* JADX INFO: renamed from: e */
    public final C0891h1 f3921e;

    /* JADX INFO: renamed from: f */
    public final C0885f1 f3922f;

    /* JADX INFO: renamed from: s */
    public final C0916q f3923s;

    public C0882e1(C0891h1 c0891h1, C0885f1 c0885f1, C0916q c0916q, Object obj) {
        this.f3921e = c0891h1;
        this.f3922f = c0885f1;
        this.f3923s = c0916q;
        this.f3920H = obj;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: j */
    public final boolean mo2336j() {
        return false;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: k */
    public final void mo2337k(Throwable th2) {
        C0916q c0916q = this.f3923s;
        C0916q c0916qM2397g0 = C0891h1.m2397g0(c0916q);
        C0891h1 c0891h1 = this.f3921e;
        C0885f1 c0885f1 = this.f3922f;
        Object obj = this.f3920H;
        if (c0916qM2397g0 == null || !c0891h1.m2430p0(c0885f1, c0916qM2397g0, obj)) {
            c0885f1.f3930a.m13062c(new C5523h(2), 2);
            C0916q c0916qM2397g1 = C0891h1.m2397g0(c0916q);
            if (c0916qM2397g1 == null || !c0891h1.m2430p0(c0885f1, c0916qM2397g1, obj)) {
                c0891h1.mo2392m(c0891h1.m2406K(c0885f1, obj));
            }
        }
    }
}
