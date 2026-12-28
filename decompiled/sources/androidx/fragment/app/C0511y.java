package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0568v0;

/* JADX INFO: renamed from: androidx.fragment.app.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0511y extends AbstractC0440f0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Fragment f2097a;

    public C0511y(Fragment fragment) {
        this.f2097a = fragment;
    }

    @Override // androidx.fragment.app.AbstractC0440f0
    /* JADX INFO: renamed from: a */
    public final void mo1266a() {
        Fragment fragment = this.f2097a;
        fragment.mSavedStateRegistryController.m11374a();
        AbstractC0568v0.m1519d(fragment);
        Bundle bundle = fragment.mSavedFragmentState;
        fragment.mSavedStateRegistryController.m11375b(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
