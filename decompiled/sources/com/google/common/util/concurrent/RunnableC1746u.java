package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.u */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1746u extends AbstractC1731f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final Runnable f7375a;

    public RunnableC1746u(Runnable runnable) {
        runnable.getClass();
        this.f7375a = runnable;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        return "task=[" + this.f7375a + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7375a.run();
        } catch (Throwable th2) {
            setException(th2);
            throw th2;
        }
    }
}
