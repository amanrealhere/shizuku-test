package md;

import java.util.Deque;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p457t9.AbstractExecutorServiceC9772m;

/* JADX INFO: renamed from: md.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7254i extends AbstractExecutorServiceC9772m {

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal f30719b = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final ThreadPoolExecutor f30720a;

    public C7254i() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: md.o
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new RunnableC7259n(1, runnable));
            }
        });
        this.f30720a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Deque deque = (Deque) f30719b.get();
        if (deque == null || deque.size() > 1) {
            this.f30720a.execute(new RunnableC7259n(0, runnable));
            return;
        }
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }
}
