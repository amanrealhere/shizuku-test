package p083d4;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: d4.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC3877g0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f20445a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC3894m f20446b;

    public ViewOnApplyWindowInsetsListenerC3877g0(View view, InterfaceC3894m interfaceC3894m) {
        this.f20445a = view;
        this.f20446b = interfaceC3894m;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return this.f20446b.mo49s(view, C3896m1.m11308f(view, windowInsets)).m11313e();
    }
}
