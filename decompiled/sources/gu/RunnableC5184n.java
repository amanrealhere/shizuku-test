package gu;

import au.C0783c;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p522w9.AbstractC10980bb;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: gu.n */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC5184n extends AtomicReferenceArray implements Runnable, Callable, InterfaceC12092a {

    /* JADX INFO: renamed from: b */
    public static final Object f24216b = new Object();

    /* JADX INFO: renamed from: c */
    public static final Object f24217c = new Object();

    /* JADX INFO: renamed from: d */
    public static final Object f24218d = new Object();

    /* JADX INFO: renamed from: e */
    public static final Object f24219e = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f24220a;

    public RunnableC5184n(Runnable runnable, C0783c c0783c) {
        super(3);
        this.f24220a = runnable;
        lazySet(0, c0783c);
    }

    /* JADX INFO: renamed from: a */
    public final void m12637a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f24219e) {
                return;
            }
            if (obj == f24217c) {
                future.cancel(false);
                return;
            } else if (obj == f24218d) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = f24219e;
            if (obj6 == obj || obj6 == (obj4 = f24217c) || obj6 == (obj5 = f24218d)) {
                break;
            }
            boolean z9 = get(2) != Thread.currentThread();
            if (z9) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 == null) {
                    break;
                }
                ((Future) obj6).cancel(z9);
                break;
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f24216b) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((C0783c) obj2).m2313b(this);
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2 = f24218d;
        Object obj3 = f24217c;
        Object obj4 = f24216b;
        Object obj5 = f24219e;
        lazySet(2, Thread.currentThread());
        try {
            this.f24220a.run();
        } catch (Throwable th2) {
            try {
                AbstractC10980bb.m20340b(th2);
            } finally {
                lazySet(2, null);
                Object obj6 = get(0);
                if (obj6 != obj4 && compareAndSet(0, obj6, obj5) && obj6 != null) {
                    ((C0783c) obj6).m2313b(this);
                }
                do {
                    obj = get(1);
                    if (obj == obj3 || obj == obj2) {
                        break;
                    }
                } while (!compareAndSet(1, obj, obj5));
            }
        }
        lazySet(2, null);
        Object obj7 = get(0);
        if (obj7 != obj4 && compareAndSet(0, obj7, obj5) && obj7 != null) {
            ((C0783c) obj7).m2313b(this);
        }
        while (r2 != obj3 && r2 != obj2 && !compareAndSet(1, get(1), obj5)) {
        }
    }
}
