package p188h8;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: h8.c */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC5360c implements ThreadFactory {

    /* JADX INFO: renamed from: d */
    public static final AtomicInteger f24816d = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    public final ThreadGroup f24817a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f24818b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    public final String f24819c;

    public ThreadFactoryC5360c() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f24817a = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f24819c = "lottie-" + f24816d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f24817a, runnable, this.f24819c + this.f24818b.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
