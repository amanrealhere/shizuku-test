package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1727b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final AbstractFuture f7347a;

    /* JADX INFO: renamed from: b */
    public final ListenableFuture f7348b;

    public RunnableC1727b(AbstractFuture abstractFuture, ListenableFuture listenableFuture) {
        this.f7347a = abstractFuture;
        this.f7348b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractFuture abstractFuture = this.f7347a;
        if (abstractFuture.value() == this && AbstractFutureState.casValue(abstractFuture, this, AbstractFuture.m3797f(this.f7348b))) {
            AbstractFuture.m3795d(abstractFuture, false);
        }
    }
}
