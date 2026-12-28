package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.common.util.concurrent.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1732g extends AbstractFutureState.AtomicHelper {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f7352a = AtomicReferenceFieldUpdater.newUpdater(AbstractFutureState.Waiter.class, Thread.class, "a");

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater f7353b = AtomicReferenceFieldUpdater.newUpdater(AbstractFutureState.Waiter.class, AbstractFutureState.Waiter.class, "b");

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater f7354c = AtomicReferenceFieldUpdater.newUpdater(AbstractFutureState.class, AbstractFutureState.Waiter.class, "waitersField");

    /* JADX INFO: renamed from: d */
    public static final AtomicReferenceFieldUpdater f7355d = AtomicReferenceFieldUpdater.newUpdater(AbstractFutureState.class, AbstractFuture.Listener.class, "listenersField");

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f7356e = AtomicReferenceFieldUpdater.newUpdater(AbstractFutureState.class, Object.class, "valueField");

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: a */
    public final String mo3801a() {
        return "AtomicReferenceFieldUpdaterAtomicHelper";
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: b */
    public final boolean mo3802b(AbstractFutureState abstractFutureState, AbstractFuture.Listener listener, AbstractFuture.Listener listener2) {
        return f7355d.compareAndSet(abstractFutureState, listener, listener2);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: c */
    public final boolean mo3803c(AbstractFutureState abstractFutureState, Object obj, Object obj2) {
        return f7356e.compareAndSet(abstractFutureState, obj, obj2);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: d */
    public final boolean mo3804d(AbstractFutureState abstractFutureState, AbstractFutureState.Waiter waiter, AbstractFutureState.Waiter waiter2) {
        return f7354c.compareAndSet(abstractFutureState, waiter, waiter2);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: e */
    public final AbstractFuture.Listener mo3805e(AbstractFutureState abstractFutureState, AbstractFuture.Listener listener) {
        return (AbstractFuture.Listener) f7355d.getAndSet(abstractFutureState, listener);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: f */
    public final AbstractFutureState.Waiter mo3806f(AbstractFutureState abstractFutureState) {
        return (AbstractFutureState.Waiter) f7354c.getAndSet(abstractFutureState, AbstractFutureState.Waiter.f7337c);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: g */
    public final void mo3807g(AbstractFutureState.Waiter waiter, AbstractFutureState.Waiter waiter2) {
        f7353b.lazySet(waiter, waiter2);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: h */
    public final void mo3808h(AbstractFutureState.Waiter waiter, Thread thread) {
        f7352a.lazySet(waiter, thread);
    }
}
