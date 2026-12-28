package cr;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import p015ak.C0270e;
import p195hi.C5422b;

/* JADX INFO: renamed from: cr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3526c implements AutoCloseable {

    /* JADX INFO: renamed from: c */
    public volatile C0270e f19302c;

    /* JADX INFO: renamed from: d */
    public volatile C5422b f19303d;

    /* JADX INFO: renamed from: f */
    public Exception f19305f;

    /* JADX INFO: renamed from: a */
    public final ArrayBlockingQueue f19300a = new ArrayBlockingQueue(1000);

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f19301b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public final Object f19304e = new Object();

    /* JADX INFO: renamed from: s */
    public final Object f19306s = new Object();

    /* JADX INFO: renamed from: H */
    public final long f19298H = System.currentTimeMillis();

    /* JADX INFO: renamed from: L */
    public volatile long f19299L = System.currentTimeMillis();

    /* JADX INFO: renamed from: a */
    public final void m10766a(Exception exc) {
        ArrayBlockingQueue arrayBlockingQueue = this.f19300a;
        try {
            arrayBlockingQueue.put(new C3524a(null, exc, 1));
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            arrayBlockingQueue.clear();
            arrayBlockingQueue.offer(new C3524a(null, exc, 1));
        } catch (Exception e2) {
            arrayBlockingQueue.clear();
            arrayBlockingQueue.offer(new C3524a(null, new IllegalStateException("Failed to enqueue stream error", e2), 1));
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f19301b.compareAndSet(false, true)) {
            this.f19300a.clear();
            this.f19300a.offer(new C3524a(null, null, 3));
            C0270e c0270e = this.f19302c;
            if (c0270e != null) {
                c0270e.invoke();
            }
            synchronized (this.f19306s) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10767d(Exception exc) {
        C5422b c5422b;
        if (this.f19301b.compareAndSet(false, true)) {
            try {
                synchronized (this.f19304e) {
                    c5422b = this.f19303d;
                    if (c5422b == null) {
                        this.f19305f = exc;
                        c5422b = null;
                    }
                }
                if (c5422b != null) {
                    c5422b.invoke(exc);
                }
                m10766a(exc);
                synchronized (this.f19306s) {
                }
            } catch (Throwable th2) {
                synchronized (this.f19306s) {
                    throw th2;
                }
            }
        }
    }
}
