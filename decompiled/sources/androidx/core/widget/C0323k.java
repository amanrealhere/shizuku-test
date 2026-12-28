package androidx.core.widget;

import p083d4.InterfaceC3867d;

/* JADX INFO: renamed from: androidx.core.widget.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0323k implements InterfaceC3867d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NestedScrollView f1577a;

    public C0323k(NestedScrollView nestedScrollView) {
        this.f1577a = nestedScrollView;
    }

    @Override // p083d4.InterfaceC3867d
    /* JADX INFO: renamed from: b */
    public final boolean mo878b(float f11) {
        if (f11 == 0.0f) {
            return false;
        }
        mo880g();
        this.f1577a.fling((int) f11);
        return true;
    }

    @Override // p083d4.InterfaceC3867d
    /* JADX INFO: renamed from: f */
    public final float mo879f() {
        return -this.f1577a.getVerticalScrollFactorCompat();
    }

    @Override // p083d4.InterfaceC3867d
    /* JADX INFO: renamed from: g */
    public final void mo880g() {
        this.f1577a.mScroller.abortAnimation();
    }
}
