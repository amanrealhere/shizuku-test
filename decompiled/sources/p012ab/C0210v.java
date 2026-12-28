package p012ab;

import android.view.GestureDetector;
import android.view.MotionEvent;
import bb.AbstractC1093b;
import bb.C1094c;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ab.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0210v extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0214z f600a;

    public C0210v(C0214z c0214z) {
        this.f600a = c0214z;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e2) {
        AbstractC6405j.m14278f(e2, "e");
        return this.f600a.f647o2.f4897j2;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e2) {
        AbstractC6405j.m14278f(e2, "e");
        C0214z c0214z = this.f600a;
        AbstractC1093b abstractC1093b = c0214z.f647o2;
        if ((abstractC1093b instanceof C1094c) && abstractC1093b.f4897j2) {
            c0214z.m489d(false);
        }
        return super.onSingleTapConfirmed(e2);
    }
}
