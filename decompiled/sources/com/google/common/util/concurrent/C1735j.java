package com.google.common.util.concurrent;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1735j extends AbstractFutureState.AtomicHelper {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f7357a;

    /* JADX INFO: renamed from: b */
    public static final long f7358b;

    /* JADX INFO: renamed from: c */
    public static final long f7359c;

    /* JADX INFO: renamed from: d */
    public static final long f7360d;

    /* JADX INFO: renamed from: e */
    public static final long f7361e;

    /* JADX INFO: renamed from: f */
    public static final long f7362f;

    static {
        Unsafe unsafeM3810i;
        try {
            try {
                unsafeM3810i = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeM3810i = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new C1734i());
                } catch (Exception unused2) {
                    unsafeM3810i = m3810i();
                    Unsafe unsafe = unsafeM3810i;
                }
            }
            try {
                f7359c = unsafeM3810i.objectFieldOffset(AbstractFutureState.class.getDeclaredField("waitersField"));
                f7358b = unsafeM3810i.objectFieldOffset(AbstractFutureState.class.getDeclaredField("listenersField"));
                f7360d = unsafeM3810i.objectFieldOffset(AbstractFutureState.class.getDeclaredField("valueField"));
                f7361e = unsafeM3810i.objectFieldOffset(AbstractFutureState.Waiter.class.getDeclaredField("a"));
                f7362f = unsafeM3810i.objectFieldOffset(AbstractFutureState.Waiter.class.getDeclaredField("b"));
                f7357a = unsafeM3810i;
            } catch (NoSuchFieldException e2) {
                throw new RuntimeException(e2);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11);
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Unsafe m3810i() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: a */
    public final String mo3801a() {
        return "UnsafeAtomicHelper";
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: b */
    public final boolean mo3802b(AbstractFutureState abstractFutureState, AbstractFuture.Listener listener, AbstractFuture.Listener listener2) {
        return f7357a.compareAndSwapObject(abstractFutureState, f7358b, listener, listener2);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: c */
    public final boolean mo3803c(AbstractFutureState abstractFutureState, Object obj, Object obj2) {
        return f7357a.compareAndSwapObject(abstractFutureState, f7360d, obj, obj2);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: d */
    public final boolean mo3804d(AbstractFutureState abstractFutureState, AbstractFutureState.Waiter waiter, AbstractFutureState.Waiter waiter2) {
        return f7357a.compareAndSwapObject(abstractFutureState, f7359c, waiter, waiter2);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: e */
    public final AbstractFuture.Listener mo3805e(AbstractFutureState abstractFutureState, AbstractFuture.Listener listener) {
        AbstractFuture.Listener listener2;
        do {
            listener2 = abstractFutureState.listenersField;
            if (listener == listener2) {
                break;
            }
        } while (!mo3802b(abstractFutureState, listener2, listener));
        return listener2;
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: f */
    public final AbstractFutureState.Waiter mo3806f(AbstractFutureState abstractFutureState) {
        AbstractFutureState.Waiter waiter;
        AbstractFutureState.Waiter waiter2 = AbstractFutureState.Waiter.f7337c;
        do {
            waiter = abstractFutureState.waitersField;
            if (waiter2 == waiter) {
                break;
            }
        } while (!mo3804d(abstractFutureState, waiter, waiter2));
        return waiter;
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: g */
    public final void mo3807g(AbstractFutureState.Waiter waiter, AbstractFutureState.Waiter waiter2) {
        f7357a.putObject(waiter, f7362f, waiter2);
    }

    @Override // com.google.common.util.concurrent.AbstractFutureState.AtomicHelper
    /* JADX INFO: renamed from: h */
    public final void mo3808h(AbstractFutureState.Waiter waiter, Thread thread) {
        f7357a.putObject(waiter, f7361e, thread);
    }
}
