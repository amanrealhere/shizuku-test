package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1733h extends AbstractFutureState.AtomicHelper {
    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: a */
    public final String mo3801a() {
        return "SynchronizedHelper";
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: b */
    public final boolean mo3802b(AbstractFutureState abstractFutureState, AbstractFuture.Listener listener, AbstractFuture.Listener listener2) {
        synchronized (abstractFutureState) {
            try {
                if (abstractFutureState.listenersField != listener) {
                    return false;
                }
                abstractFutureState.listenersField = listener2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: c */
    public final boolean mo3803c(AbstractFutureState abstractFutureState, Object obj, Object obj2) {
        synchronized (abstractFutureState) {
            try {
                if (abstractFutureState.valueField != obj) {
                    return false;
                }
                abstractFutureState.valueField = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: d */
    public final boolean mo3804d(AbstractFutureState abstractFutureState, AbstractFutureState.Waiter waiter, AbstractFutureState.Waiter waiter2) {
        synchronized (abstractFutureState) {
            try {
                if (abstractFutureState.waitersField != waiter) {
                    return false;
                }
                abstractFutureState.waitersField = waiter2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: e */
    public final AbstractFuture.Listener mo3805e(AbstractFutureState abstractFutureState, AbstractFuture.Listener listener) {
        AbstractFuture.Listener listener2;
        synchronized (abstractFutureState) {
            try {
                listener2 = abstractFutureState.listenersField;
                if (listener2 != listener) {
                    abstractFutureState.listenersField = listener;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listener2;
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: f */
    public final AbstractFutureState.Waiter mo3806f(AbstractFutureState abstractFutureState) {
        AbstractFutureState.Waiter waiter;
        AbstractFutureState.Waiter waiter2 = AbstractFutureState.Waiter.f7337c;
        synchronized (abstractFutureState) {
            try {
                waiter = abstractFutureState.waitersField;
                if (waiter != waiter2) {
                    abstractFutureState.waitersField = waiter2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return waiter;
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: g */
    public final void mo3807g(AbstractFutureState.Waiter waiter, AbstractFutureState.Waiter waiter2) {
        waiter.f7339b = waiter2;
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: h */
    public final void mo3808h(AbstractFutureState.Waiter waiter, Thread thread) {
        waiter.f7338a = thread;
    }
}
