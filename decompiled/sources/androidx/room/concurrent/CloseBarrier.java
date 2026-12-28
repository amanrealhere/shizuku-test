package androidx.room.concurrent;

import androidx.room.C0648i0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class CloseBarrier {

    /* JADX INFO: renamed from: a */
    public final C0648i0 f3136a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f3137b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f3138c = new AtomicBoolean(false);

    public CloseBarrier(C0648i0 c0648i0) {
        this.f3136a = c0648i0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2064a() {
        synchronized (this) {
            if (this.f3138c.get()) {
                return false;
            }
            this.f3137b.incrementAndGet();
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2065b() {
        synchronized (this) {
            this.f3137b.decrementAndGet();
            if (this.f3137b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }
}
