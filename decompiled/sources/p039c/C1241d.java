package p039c;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0567v;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.AbstractC6405j;
import p085d6.C3939e;

/* JADX INFO: renamed from: c.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1241d implements InterfaceC0567v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5177a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5178b;

    public /* synthetic */ C1241d(int i11, Object obj) {
        this.f5177a = i11;
        this.f5178b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        Window window;
        View viewPeekDecorView;
        int i11 = this.f5177a;
        Object obj = this.f5178b;
        switch (i11) {
            case 0:
                AbstractActivityC1250l abstractActivityC1250l = (AbstractActivityC1250l) obj;
                if (enumC0553o == EnumC0553o.ON_STOP && (window = abstractActivityC1250l.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                AbstractActivityC1250l abstractActivityC1250l2 = (AbstractActivityC1250l) obj;
                if (enumC0553o == EnumC0553o.ON_DESTROY) {
                    abstractActivityC1250l2.f5214b.f20989b = null;
                    if (!abstractActivityC1250l2.isChangingConfigurations()) {
                        abstractActivityC1250l2.getViewModelStore().m1503a();
                    }
                    ViewTreeObserverOnDrawListenerC1246h viewTreeObserverOnDrawListenerC1246h = abstractActivityC1250l2.f5218f;
                    AbstractActivityC1250l abstractActivityC1250l3 = viewTreeObserverOnDrawListenerC1246h.f5189d;
                    abstractActivityC1250l3.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC1246h);
                    abstractActivityC1250l3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC1246h);
                }
                break;
            default:
                C3939e this$0 = (C3939e) obj;
                AbstractC6405j.m14278f(this$0, "this$0");
                if (enumC0553o == EnumC0553o.ON_START) {
                    this$0.f20546f = true;
                } else if (enumC0553o == EnumC0553o.ON_STOP) {
                    this$0.f20546f = false;
                }
                break;
        }
    }
}
