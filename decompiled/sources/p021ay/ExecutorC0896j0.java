package p021ay;

import java.util.concurrent.Executor;
import kotlinx.coroutines.AbstractC6422a;
import p405qu.C8703g;

/* JADX INFO: renamed from: ay.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC0896j0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final AbstractC6422a f3946a;

    public ExecutorC0896j0(AbstractC6422a abstractC6422a) {
        this.f3946a = abstractC6422a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC6422a abstractC6422a = this.f3946a;
        C8703g c8703g = C8703g.f36530a;
        if (abstractC6422a.mo10800g0(c8703g)) {
            abstractC6422a.mo2478D(c8703g, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f3946a.toString();
    }
}
