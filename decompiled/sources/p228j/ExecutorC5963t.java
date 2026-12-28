package p228j;

import ca.C1610h;
import ca.C1615m;
import ca.ExecutorC1613k;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p008a7.RunnableC0129f;
import p115e8.C4208e;
import tm.C9809a;

/* JADX INFO: renamed from: j.t */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC5963t implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26779a;

    /* JADX INFO: renamed from: b */
    public final Object f26780b;

    /* JADX INFO: renamed from: c */
    public final Object f26781c;

    /* JADX INFO: renamed from: d */
    public final Object f26782d;

    /* JADX INFO: renamed from: e */
    public Object f26783e;

    public /* synthetic */ ExecutorC5963t(Executor executor, C9809a c9809a, C4208e c4208e, C1610h c1610h) {
        this.f26779a = 1;
        this.f26780b = executor;
        this.f26781c = c9809a;
        this.f26782d = c4208e;
        this.f26783e = c1610h;
    }

    /* JADX INFO: renamed from: a */
    public void m13670a() {
        synchronized (this.f26780b) {
            try {
                Runnable runnable = (Runnable) ((ArrayDeque) this.f26781c).poll();
                this.f26783e = runnable;
                if (runnable != null) {
                    ((ExecutorC1613k) this.f26782d).execute(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f26779a) {
            case 0:
                synchronized (this.f26780b) {
                    try {
                        ((ArrayDeque) this.f26781c).add(new RunnableC0129f(28, this, runnable));
                        if (((Runnable) this.f26783e) == null) {
                            m13670a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                try {
                    ((Executor) this.f26780b).execute(runnable);
                    return;
                } catch (RuntimeException e2) {
                    if (((C1615m) ((C9809a) this.f26781c).f40245b).m3460e()) {
                        ((C4208e) this.f26782d).m11657M();
                    } else {
                        ((C1610h) this.f26783e).f6535a.m3462g(e2);
                    }
                    throw e2;
                }
        }
    }

    public ExecutorC5963t(ExecutorC1613k executorC1613k) {
        this.f26779a = 0;
        this.f26780b = new Object();
        this.f26781c = new ArrayDeque();
        this.f26782d = executorC1613k;
    }
}
