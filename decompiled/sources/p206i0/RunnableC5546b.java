package p206i0;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import p450t0.InterfaceC9656l1;
import p492v0.C10629d;

/* JADX INFO: renamed from: i0.b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5546b implements InterfaceC5571n0, InterfaceC9656l1, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: s */
    public static long f25424s;

    /* JADX INFO: renamed from: a */
    public final View f25425a;

    /* JADX INFO: renamed from: c */
    public boolean f25427c;

    /* JADX INFO: renamed from: e */
    public boolean f25429e;

    /* JADX INFO: renamed from: f */
    public long f25430f;

    /* JADX INFO: renamed from: b */
    public final C10629d f25426b = new C10629d(new C5567l0[16]);

    /* JADX INFO: renamed from: d */
    public final Choreographer f25428d = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public RunnableC5546b(View view) {
        float refreshRate;
        this.f25425a = view;
        if (f25424s == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f25424s = (long) (1000000000 / refreshRate);
        }
    }

    @Override // p206i0.InterfaceC5571n0
    /* JADX INFO: renamed from: a */
    public final void mo13090a(C5567l0 c5567l0) {
        this.f25426b.m19930b(c5567l0);
        if (this.f25427c) {
            return;
        }
        this.f25427c = true;
        this.f25425a.post(this);
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: b */
    public final void mo3034b() {
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: c */
    public final void mo3035c() {
        this.f25429e = false;
        this.f25425a.removeCallbacks(this);
        this.f25428d.removeFrameCallback(this);
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: d */
    public final void mo3036d() {
        this.f25429e = true;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        if (this.f25429e) {
            this.f25430f = j11;
            this.f25425a.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10629d c10629d = this.f25426b;
        if (c10629d.m19939l() || !this.f25427c || !this.f25429e || this.f25425a.getWindowVisibility() != 0) {
            this.f25427c = false;
            return;
        }
        C5544a c5544a = new C5544a(this.f25430f + f25424s);
        boolean z9 = false;
        while (c10629d.m19940m() && !z9) {
            if (c5544a.m13088a() <= 0 || ((C5567l0) c10629d.f42455a[0]).m13093a(c5544a)) {
                z9 = true;
            } else {
                c10629d.m19942o(0);
            }
        }
        if (z9) {
            this.f25428d.postFrameCallback(this);
        } else {
            this.f25427c = false;
        }
    }
}
