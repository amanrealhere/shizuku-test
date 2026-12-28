package p039c;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import p015ak.RunnableC0272g;

/* JADX INFO: renamed from: c.h */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC1246h implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* JADX INFO: renamed from: a */
    public final long f5186a = SystemClock.uptimeMillis() + ((long) 10000);

    /* JADX INFO: renamed from: b */
    public Runnable f5187b;

    /* JADX INFO: renamed from: c */
    public boolean f5188c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractActivityC1250l f5189d;

    public ViewTreeObserverOnDrawListenerC1246h(AbstractActivityC1250l abstractActivityC1250l) {
        this.f5189d = abstractActivityC1250l;
    }

    /* JADX INFO: renamed from: a */
    public final void m2970a(View view) {
        if (this.f5188c) {
            return;
        }
        this.f5188c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC6405j.m14278f(runnable, "runnable");
        this.f5187b = runnable;
        View decorView = this.f5189d.getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "window.decorView");
        if (!this.f5188c) {
            decorView.postOnAnimation(new RunnableC0272g(4, this));
        } else if (AbstractC6405j.m14274b(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z9;
        Runnable runnable = this.f5187b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f5186a) {
                this.f5188c = false;
                this.f5189d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f5187b = null;
        C1257s c1257s = (C1257s) this.f5189d.f5223s.getValue();
        synchronized (c1257s.f5227b) {
            z9 = c1257s.f5228c;
        }
        if (z9) {
            this.f5188c = false;
            this.f5189d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5189d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
