package com.google.common.util.concurrent;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.google.common.util.concurrent.x */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC1749x implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ThreadFactory f7377a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f7378b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AtomicLong f7379c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Boolean f7380d;

    public ThreadFactoryC1749x(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool) {
        this.f7377a = threadFactory;
        this.f7378b = str;
        this.f7379c = atomicLong;
        this.f7380d = bool;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f7377a.newThread(runnable);
        Objects.requireNonNull(threadNewThread);
        String str = this.f7378b;
        if (str != null) {
            AtomicLong atomicLong = this.f7379c;
            Objects.requireNonNull(atomicLong);
            threadNewThread.setName(String.format(Locale.ROOT, str, Long.valueOf(atomicLong.getAndIncrement())));
        }
        Boolean bool = this.f7380d;
        if (bool != null) {
            threadNewThread.setDaemon(bool.booleanValue());
        }
        return threadNewThread;
    }
}
