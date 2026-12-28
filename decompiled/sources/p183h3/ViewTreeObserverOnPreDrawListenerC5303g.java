package p183h3;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p546xa.C12006v;

/* JADX INFO: renamed from: h3.g */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC5303g implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f24569b;

    public /* synthetic */ ViewTreeObserverOnPreDrawListenerC5303g(ViewGroup viewGroup, int i11) {
        this.f24568a = i11;
        this.f24569b = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.f24568a) {
            case 0:
                ((CoordinatorLayout) this.f24569b).m804j(0);
                break;
            case 1:
                C12006v c12006v = (C12006v) this.f24569b;
                c12006v.f45707C2 = false;
                if (c12006v.getViewTreeObserver().isAlive()) {
                    c12006v.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                break;
            default:
                ((Toolbar) this.f24569b).getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return true;
    }
}
