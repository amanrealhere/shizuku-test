package p515w;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: w.b */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC10890b implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f43424a = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("arch_disk_io_" + this.f43424a.getAndIncrement());
        return thread;
    }
}
