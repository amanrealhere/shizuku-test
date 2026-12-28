package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.fragment.app.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0488r0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0477o1 f2059a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LayoutInflaterFactory2C0492s0 f2060b;

    public ViewOnAttachStateChangeListenerC0488r0(LayoutInflaterFactory2C0492s0 layoutInflaterFactory2C0492s0, C0477o1 c0477o1) {
        this.f2060b = layoutInflaterFactory2C0492s0;
        this.f2059a = c0477o1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        C0477o1 c0477o1 = this.f2059a;
        Fragment fragment = c0477o1.f2024c;
        c0477o1.m1399k();
        C0479p.m1407j((ViewGroup) fragment.mView.getParent(), this.f2060b.f2065a).m1416i();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
