package p491v;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: v.x1 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC10613x1 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10618y1 f42364a;

    public ViewOnTouchListenerC10613x1(C10618y1 c10618y1) {
        this.f42364a = c10618y1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C10618y1 c10618y1 = this.f42364a;
        RunnableC10603v1 runnableC10603v1 = c10618y1.f42398j2;
        Handler handler = c10618y1.f42402n2;
        C10499b0 c10499b0 = c10618y1.f42406r2;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if (action == 0 && c10499b0 != null && c10499b0.isShowing() && x2 >= 0 && x2 < c10499b0.getWidth() && y6 >= 0 && y6 < c10499b0.getHeight()) {
            handler.postDelayed(runnableC10603v1, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(runnableC10603v1);
        return false;
    }
}
