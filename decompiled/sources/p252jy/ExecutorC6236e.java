package p252jy;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import p203hy.AbstractC5516a;
import p203hy.AbstractC5534s;
import p405qu.C8703g;

/* JADX INFO: renamed from: jy.e */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC6236e extends ExecutorCoroutineDispatcher implements Executor {

    /* JADX INFO: renamed from: c */
    public static final ExecutorC6236e f27668c = new ExecutorC6236e();

    /* JADX INFO: renamed from: d */
    public static final AbstractC6422a f27669d;

    static {
        C6244m c6244m = C6244m.f27682c;
        int i11 = AbstractC5534s.f25398a;
        if (64 >= i11) {
            i11 = 64;
        }
        f27669d = c6244m.mo2470h0(AbstractC5516a.m13052j(i11, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        f27669d.mo2478D(coroutineContext, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo2478D(C8703g.f36530a, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: f0 */
    public final void mo13059f0(CoroutineContext coroutineContext, Runnable runnable) {
        f27669d.mo13059f0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: h0 */
    public final AbstractC6422a mo2470h0(int i11) {
        return C6244m.f27682c.mo2470h0(1);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    /* JADX INFO: renamed from: i0 */
    public final Executor mo2479i0() {
        return this;
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    public final String toString() {
        return "Dispatchers.IO";
    }
}
