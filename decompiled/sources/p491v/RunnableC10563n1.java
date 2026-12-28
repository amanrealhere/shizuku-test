package p491v;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: v.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC10563n1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42186a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractViewOnTouchListenerC10568o1 f42187b;

    public /* synthetic */ RunnableC10563n1(AbstractViewOnTouchListenerC10568o1 abstractViewOnTouchListenerC10568o1, int i11) {
        this.f42186a = i11;
        this.f42187b = abstractViewOnTouchListenerC10568o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42186a) {
            case 0:
                ViewParent parent = this.f42187b.f42252d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                AbstractViewOnTouchListenerC10568o1 abstractViewOnTouchListenerC10568o1 = this.f42187b;
                abstractViewOnTouchListenerC10568o1.m19854a();
                View view = abstractViewOnTouchListenerC10568o1.f42252d;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC10568o1.mo19193c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    abstractViewOnTouchListenerC10568o1.f42255s = true;
                    break;
                }
                break;
        }
    }
}
