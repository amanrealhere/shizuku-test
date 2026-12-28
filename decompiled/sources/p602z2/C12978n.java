package p602z2;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import p021ay.C0884f0;

/* JADX INFO: renamed from: z2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C12978n implements ListenableFuture, Continuation {

    /* JADX INFO: renamed from: a */
    public final C0884f0 f47980a;

    /* JADX INFO: renamed from: b */
    public final C12977m f47981b = new C12977m();

    public C12978n(C0884f0 c0884f0) {
        this.f47980a = c0884f0;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f47981b.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        boolean zCancel = this.f47981b.cancel(z9);
        if (zCancel) {
            this.f47980a.mo2419e(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f47981b.get();
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return C12979o.f47983b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f47981b.f47970a instanceof C12965a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f47981b.isDone();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM14262a = Result.m14262a(obj);
        C12977m c12977m = this.f47981b;
        if (thM14262a == null) {
            c12977m.m22516i(obj);
        } else if (thM14262a instanceof CancellationException) {
            c12977m.cancel(false);
        } else {
            c12977m.m22513h(thM14262a);
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) {
        return this.f47981b.get(j11, timeUnit);
    }
}
