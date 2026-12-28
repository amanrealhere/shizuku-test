package p083d4;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: d4.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3909s0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f20487a;

    public C3909s0(View view) {
        this.f20487a = new WeakReference(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m11330a(float f11) {
        View view = (View) this.f20487a.get();
        if (view != null) {
            view.animate().alpha(f11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11331b() {
        View view = (View) this.f20487a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11332c(long j11) {
        View view = (View) this.f20487a.get();
        if (view != null) {
            view.animate().setDuration(j11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11333d(InterfaceC3911t0 interfaceC3911t0) {
        View view = (View) this.f20487a.get();
        if (view != null) {
            if (interfaceC3911t0 != null) {
                view.animate().setListener(new C3908s(1, interfaceC3911t0, view, false));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11334e(long j11) {
        View view = (View) this.f20487a.get();
        if (view != null) {
            view.animate().setStartDelay(j11);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11335f(float f11) {
        View view = (View) this.f20487a.get();
        if (view != null) {
            view.animate().translationY(f11);
        }
    }
}
