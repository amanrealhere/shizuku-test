package p030b7;

import android.os.Handler;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0080h;
import p008a7.C0143m;
import p008a7.RunnableC0129f;
import tm.C9809a;

/* JADX INFO: renamed from: b7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1077d {

    /* JADX INFO: renamed from: a */
    public final C9809a f4831a;

    /* JADX INFO: renamed from: b */
    public final C0080h f4832b;

    /* JADX INFO: renamed from: c */
    public final long f4833c;

    /* JADX INFO: renamed from: d */
    public final Object f4834d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f4835e;

    public C1077d(C9809a runnableScheduler, C0080h c0080h) {
        AbstractC6405j.m14278f(runnableScheduler, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.f4831a = runnableScheduler;
        this.f4832b = c0080h;
        this.f4833c = millis;
        this.f4834d = new Object();
        this.f4835e = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m2682a(C0143m token) {
        Runnable runnable;
        AbstractC6405j.m14278f(token, "token");
        synchronized (this.f4834d) {
            runnable = (Runnable) this.f4835e.remove(token);
        }
        if (runnable != null) {
            ((Handler) this.f4831a.f40245b).removeCallbacks(runnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2683b(C0143m token) {
        AbstractC6405j.m14278f(token, "token");
        RunnableC0129f runnableC0129f = new RunnableC0129f(5, this, token);
        synchronized (this.f4834d) {
        }
        C9809a c9809a = this.f4831a;
        ((Handler) c9809a.f40245b).postDelayed(runnableC0129f, this.f4833c);
    }
}
