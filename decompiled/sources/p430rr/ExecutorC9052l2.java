package p430rr;

import java.util.concurrent.Executor;
import p578y9.AbstractC12580pf;
import p578y9.AbstractC12598qf;

/* JADX INFO: renamed from: rr.l2 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC9052l2 implements Executor {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9053l3 f37582a;

    /* JADX INFO: renamed from: b */
    public Executor f37583b;

    public ExecutorC9052l2(InterfaceC9053l3 interfaceC9053l3) {
        AbstractC12580pf.m22112i(interfaceC9053l3, "executorPool");
        this.f37582a = interfaceC9053l3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m18379a() {
        Executor executor = this.f37583b;
        if (executor != null) {
            this.f37582a.mo12373d(executor);
            this.f37583b = null;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor;
        synchronized (this) {
            try {
                if (this.f37583b == null) {
                    Executor executor2 = (Executor) this.f37582a.mo12372a();
                    Executor executor3 = this.f37583b;
                    if (executor2 == null) {
                        throw new NullPointerException(AbstractC12598qf.m22132a("%s.getObject()", executor3));
                    }
                    this.f37583b = executor2;
                }
                executor = this.f37583b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executor.execute(runnable);
    }
}
