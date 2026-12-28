package p081d2;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AbstractC6405j;
import p450t0.C9653k1;
import p542x6.C11625i;

/* JADX INFO: renamed from: d2.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC3765k2 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20072a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f20073b;

    /* JADX INFO: renamed from: c */
    public final Object f20074c;

    public ViewOnAttachStateChangeListenerC3765k2(C11625i sidecarCompat, Activity activity) {
        AbstractC6405j.m14278f(sidecarCompat, "sidecarCompat");
        this.f20073b = sidecarCompat;
        this.f20074c = new WeakReference(activity);
    }

    /* JADX INFO: renamed from: a */
    private final void m11105a(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f20072a) {
            case 0:
                break;
            default:
                AbstractC6405j.m14278f(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f20074c).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((C11625i) this.f20073b).m20929c(iBinder, activity);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f20072a) {
            case 0:
                ((View) this.f20073b).removeOnAttachStateChangeListener(this);
                ((C9653k1) this.f20074c).m18814s();
                break;
            default:
                AbstractC6405j.m14278f(view, "view");
                break;
        }
    }

    public ViewOnAttachStateChangeListenerC3765k2(View view, C9653k1 c9653k1) {
        this.f20073b = view;
        this.f20074c = c9653k1;
    }
}
