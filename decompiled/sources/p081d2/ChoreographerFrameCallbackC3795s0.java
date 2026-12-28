package p081d2;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: renamed from: d2.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC3795s0 implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3799t0 f20253a;

    public ChoreographerFrameCallbackC3795s0(C3799t0 c3799t0) {
        this.f20253a = c3799t0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        this.f20253a.f20275d.removeCallbacks(this);
        C3799t0.m11152i0(this.f20253a);
        C3799t0 c3799t0 = this.f20253a;
        synchronized (c3799t0.f20276e) {
            if (c3799t0.f20271M) {
                c3799t0.f20271M = false;
                ArrayList arrayList = c3799t0.f20278s;
                c3799t0.f20278s = c3799t0.f20269H;
                c3799t0.f20269H = arrayList;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((Choreographer.FrameCallback) arrayList.get(i11)).doFrame(j11);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3799t0.m11152i0(this.f20253a);
        C3799t0 c3799t0 = this.f20253a;
        synchronized (c3799t0.f20276e) {
            if (c3799t0.f20278s.isEmpty()) {
                c3799t0.f20274c.removeFrameCallback(this);
                c3799t0.f20271M = false;
            }
        }
    }
}
