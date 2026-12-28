package p602z2;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: z2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C12975k implements ListenableFuture {

    /* JADX INFO: renamed from: a */
    public final WeakReference f47978a;

    /* JADX INFO: renamed from: b */
    public final C12974j f47979b = new C12974j(this);

    public C12975k(C12972h c12972h) {
        this.f47978a = new WeakReference(c12972h);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f47979b.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        C12972h c12972h = (C12972h) this.f47978a.get();
        boolean zCancel = this.f47979b.cancel(z9);
        if (zCancel && c12972h != null) {
            c12972h.f47973a = null;
            c12972h.f47974b = null;
            c12972h.f47975c.m22516i(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f47979b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f47979b.f47970a instanceof C12965a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f47979b.isDone();
    }

    public final String toString() {
        return this.f47979b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) {
        return this.f47979b.get(j11, timeUnit);
    }
}
