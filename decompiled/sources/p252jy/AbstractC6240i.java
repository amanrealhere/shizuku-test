package p252jy;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* JADX INFO: renamed from: jy.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6240i extends ExecutorCoroutineDispatcher {

    /* JADX INFO: renamed from: c */
    public ExecutorC6235d f27672c;

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        ExecutorC6235d.m14065e(this.f27672c, runnable, 6);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: f0 */
    public final void mo13059f0(CoroutineContext coroutineContext, Runnable runnable) {
        ExecutorC6235d.m14065e(this.f27672c, runnable, 2);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    /* JADX INFO: renamed from: i0 */
    public final Executor mo2479i0() {
        return this.f27672c;
    }
}
