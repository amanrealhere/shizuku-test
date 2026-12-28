package androidx.fragment.app;

import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0495t extends AbstractC0476o0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0514z f2069a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0499u f2070b;

    public C0495t(DialogInterfaceOnCancelListenerC0499u dialogInterfaceOnCancelListenerC0499u, C0514z c0514z) {
        this.f2070b = dialogInterfaceOnCancelListenerC0499u;
        this.f2069a = c0514z;
    }

    @Override // androidx.fragment.app.AbstractC0476o0
    /* JADX INFO: renamed from: g */
    public final View mo1352g(int i11) {
        C0514z c0514z = this.f2069a;
        return c0514z.mo1353h() ? c0514z.mo1352g(i11) : this.f2070b.onFindViewById(i11);
    }

    @Override // androidx.fragment.app.AbstractC0476o0
    /* JADX INFO: renamed from: h */
    public final boolean mo1353h() {
        return this.f2069a.mo1353h() || this.f2070b.onHasView();
    }
}
