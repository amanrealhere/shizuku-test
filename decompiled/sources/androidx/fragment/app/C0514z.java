package androidx.fragment.app;

import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0514z extends AbstractC0476o0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Fragment f2100a;

    public C0514z(Fragment fragment) {
        this.f2100a = fragment;
    }

    @Override // androidx.fragment.app.AbstractC0476o0
    /* JADX INFO: renamed from: g */
    public final View mo1352g(int i11) {
        Fragment fragment = this.f2100a;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i11);
        }
        throw new IllegalStateException("Fragment " + fragment + " does not have a view");
    }

    @Override // androidx.fragment.app.AbstractC0476o0
    /* JADX INFO: renamed from: h */
    public final boolean mo1353h() {
        return this.f2100a.mView != null;
    }
}
