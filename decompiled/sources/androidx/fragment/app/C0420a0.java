package androidx.fragment.app;

import android.view.View;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0567v;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: renamed from: androidx.fragment.app.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0420a0 implements InterfaceC0567v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Fragment f1797a;

    public C0420a0(Fragment fragment) {
        this.f1797a = fragment;
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        View view;
        if (enumC0553o != EnumC0553o.ON_STOP || (view = this.f1797a.mView) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}
