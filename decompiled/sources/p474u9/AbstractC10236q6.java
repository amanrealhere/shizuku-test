package p474u9;

import android.view.MotionEvent;

/* JADX INFO: renamed from: u9.q6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10236q6 {
    /* JADX INFO: renamed from: a */
    public static boolean m19496a(MotionEvent motionEvent, int i11) {
        return (motionEvent.getSource() & i11) == i11;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19497b(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(4098)) {
            int toolType = motionEvent.getToolType(0);
            if ((motionEvent.getButtonState() & 1) == 0 || (toolType != 3 && (toolType != 1 || !motionEvent.isFromSource(8194)))) {
                return false;
            }
        }
        return true;
    }
}
