package com.google.common.util.concurrent;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: renamed from: com.google.common.util.concurrent.p */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1741p extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: a */
    public final RunnableC1750y f7370a;

    public RunnableC1741p(RunnableC1750y runnableC1750y) {
        this.f7370a = runnableC1750y;
    }

    /* JADX INFO: renamed from: a */
    public static void m3812a(RunnableC1741p runnableC1741p, Thread thread) {
        runnableC1741p.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.f7370a.toString();
    }
}
