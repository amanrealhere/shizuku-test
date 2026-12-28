package p081d2;

import android.os.Handler;
import android.view.Choreographer;
import az.C0948c;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC6422a;
import lu.C6866o;
import mu.C7328k;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: d2.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3799t0 extends AbstractC6422a {

    /* JADX INFO: renamed from: Y */
    public static final C6866o f20267Y = AbstractC11248pe.m20529b(C3767l0.f20078L);

    /* JADX INFO: renamed from: Z */
    public static final C0948c f20268Z = new C0948c(1);

    /* JADX INFO: renamed from: L */
    public boolean f20270L;

    /* JADX INFO: renamed from: M */
    public boolean f20271M;

    /* JADX INFO: renamed from: X */
    public final C3807v0 f20273X;

    /* JADX INFO: renamed from: c */
    public final Choreographer f20274c;

    /* JADX INFO: renamed from: d */
    public final Handler f20275d;

    /* JADX INFO: renamed from: e */
    public final Object f20276e = new Object();

    /* JADX INFO: renamed from: f */
    public final C7328k f20277f = new C7328k();

    /* JADX INFO: renamed from: s */
    public ArrayList f20278s = new ArrayList();

    /* JADX INFO: renamed from: H */
    public ArrayList f20269H = new ArrayList();

    /* JADX INFO: renamed from: Q */
    public final ChoreographerFrameCallbackC3795s0 f20272Q = new ChoreographerFrameCallbackC3795s0(this);

    public C3799t0(Choreographer choreographer, Handler handler) {
        this.f20274c = choreographer;
        this.f20275d = handler;
        this.f20273X = new C3807v0(choreographer, this);
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m11152i0(C3799t0 c3799t0) {
        Runnable runnable;
        boolean z9;
        do {
            synchronized (c3799t0.f20276e) {
                C7328k c7328k = c3799t0.f20277f;
                runnable = (Runnable) (c7328k.isEmpty() ? null : c7328k.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (c3799t0.f20276e) {
                    C7328k c7328k2 = c3799t0.f20277f;
                    runnable = (Runnable) (c7328k2.isEmpty() ? null : c7328k2.removeFirst());
                }
            }
            synchronized (c3799t0.f20276e) {
                if (c3799t0.f20277f.isEmpty()) {
                    z9 = false;
                    c3799t0.f20270L = false;
                } else {
                    z9 = true;
                }
            }
        } while (z9);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        synchronized (this.f20276e) {
            this.f20277f.addLast(runnable);
            if (!this.f20270L) {
                this.f20270L = true;
                this.f20275d.post(this.f20272Q);
                if (!this.f20271M) {
                    this.f20271M = true;
                    this.f20274c.postFrameCallback(this.f20272Q);
                }
            }
        }
    }
}
