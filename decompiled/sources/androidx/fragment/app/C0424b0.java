package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.InterfaceC0536g0;
import androidx.lifecycle.LifecycleOwner;
import p133f.InterfaceC4452i;
import p569y.InterfaceC12187a;

/* JADX INFO: renamed from: androidx.fragment.app.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0424b0 implements InterfaceC12187a, InterfaceC0536g0 {

    /* JADX INFO: renamed from: a */
    public final Object f1816a;

    public /* synthetic */ C0424b0(Object obj) {
        this.f1816a = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0536g0
    /* JADX INFO: renamed from: a */
    public void mo1263a(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        DialogInterfaceOnCancelListenerC0499u dialogInterfaceOnCancelListenerC0499u = (DialogInterfaceOnCancelListenerC0499u) this.f1816a;
        if (lifecycleOwner == null || !dialogInterfaceOnCancelListenerC0499u.mShowsDialog) {
            return;
        }
        View viewRequireView = dialogInterfaceOnCancelListenerC0499u.requireView();
        if (viewRequireView.getParent() != null) {
            throw new IllegalStateException("DialogFragment can not be attached to a container view");
        }
        if (dialogInterfaceOnCancelListenerC0499u.mDialog != null) {
            if (AbstractC0441f1.m1276J(3)) {
                Log.d("SeslDialogFragment", "DialogFragment " + this + " setting the content view on " + dialogInterfaceOnCancelListenerC0499u.mDialog);
            }
            dialogInterfaceOnCancelListenerC0499u.mDialog.setContentView(viewRequireView);
        }
    }

    @Override // p569y.InterfaceC12187a
    public Object apply(Object obj) {
        Fragment fragment = (Fragment) this.f1816a;
        Object obj2 = fragment.mHost;
        return obj2 instanceof InterfaceC4452i ? ((InterfaceC4452i) obj2).mo1349c() : fragment.requireActivity().f5206L;
    }

    /* JADX INFO: renamed from: b */
    public void m1264b() {
        ((C0460k0) this.f1816a).f2048d.m1290O();
    }
}
