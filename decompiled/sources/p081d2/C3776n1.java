package p081d2;

import android.view.MotionEvent;

/* JADX INFO: renamed from: d2.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3776n1 {

    /* JADX INFO: renamed from: a */
    public static final C3776n1 f20123a = new C3776n1();

    /* JADX INFO: renamed from: a */
    public final boolean m11108a(MotionEvent motionEvent, int i11) {
        float rawX = motionEvent.getRawX(i11);
        if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
            return false;
        }
        float rawY = motionEvent.getRawY(i11);
        return (Float.isInfinite(rawY) || Float.isNaN(rawY)) ? false : true;
    }
}
