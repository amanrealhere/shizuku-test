package androidx.room;

import android.content.Context;
import android.content.Intent;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7313b0;
import p004a3.C0080h;
import p106dy.EnumC4052c;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;

/* JADX INFO: renamed from: androidx.room.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0674s {

    /* JADX INFO: renamed from: a */
    public final String f3281a;

    /* JADX INFO: renamed from: b */
    public final InvalidationTracker f3282b;

    /* JADX INFO: renamed from: c */
    public final Context f3283c;

    /* JADX INFO: renamed from: d */
    public final CoroutineScope f3284d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f3285e;

    /* JADX INFO: renamed from: f */
    public int f3286f;

    /* JADX INFO: renamed from: g */
    public InterfaceC0653k f3287g;

    /* JADX INFO: renamed from: h */
    public final C4371d1 f3288h;

    /* JADX INFO: renamed from: i */
    public final C0080h f3289i;

    /* JADX INFO: renamed from: j */
    public final BinderC0670q f3290j;

    /* JADX INFO: renamed from: k */
    public final ServiceConnectionC0672r f3291k;

    public C0674s(Context context, String name, InvalidationTracker invalidationTracker) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(name, "name");
        this.f3281a = name;
        this.f3282b = invalidationTracker;
        this.f3283c = context.getApplicationContext();
        this.f3284d = invalidationTracker.f3101a.getCoroutineScope();
        this.f3285e = new AtomicBoolean(true);
        this.f3288h = AbstractC4374e1.m11834a(0, 0, EnumC4052c.SUSPEND);
        this.f3289i = new C0080h(6, this, invalidationTracker.f3102b, false);
        this.f3290j = new BinderC0670q(this);
        this.f3291k = new ServiceConnectionC0672r(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m2092a(Intent serviceIntent) {
        AbstractC6405j.m14278f(serviceIntent, "serviceIntent");
        if (this.f3285e.compareAndSet(true, false)) {
            this.f3283c.bindService(serviceIntent, this.f3291k, 1);
            C0080h observer = this.f3289i;
            AbstractC6405j.m14278f(observer, "observer");
            InvalidationTracker invalidationTracker = this.f3282b;
            LinkedHashMap linkedHashMap = invalidationTracker.f3104d;
            C0667o1 c0667o1 = invalidationTracker.f3103c;
            Pair pairM2085g = c0667o1.m2085g((String[]) observer.f202b);
            String[] strArr = (String[]) pairM2085g.f28131a;
            int[] iArr = (int[]) pairM2085g.f28132b;
            C0686y c0686y = new C0686y(observer, iArr, strArr);
            ReentrantLock reentrantLock = invalidationTracker.f3105e;
            reentrantLock.lock();
            try {
                C0686y c0686y2 = linkedHashMap.containsKey(observer) ? (C0686y) AbstractC7313b0.m15637d(observer, linkedHashMap) : (C0686y) linkedHashMap.put(observer, c0686y);
                reentrantLock.unlock();
                if (c0686y2 == null) {
                    c0667o1.f3269h.m2094a(iArr);
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }
}
