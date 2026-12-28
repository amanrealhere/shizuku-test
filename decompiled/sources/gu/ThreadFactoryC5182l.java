package gu;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: gu.l */
/* JADX INFO: loaded from: classes2.dex */
public final class ThreadFactoryC5182l extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final String f24209a;

    /* JADX INFO: renamed from: b */
    public final int f24210b;

    /* JADX INFO: renamed from: c */
    public final boolean f24211c;

    public ThreadFactoryC5182l(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f24209a + '-' + incrementAndGet();
        Thread c5181k = this.f24211c ? new C5181k(runnable, str) : new Thread(runnable, str);
        c5181k.setPriority(this.f24210b);
        c5181k.setDaemon(true);
        return c5181k;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return AbstractC0073a.m167s(new StringBuilder("RxThreadFactory["), this.f24209a, "]");
    }

    public ThreadFactoryC5182l(String str, int i11, boolean z9) {
        this.f24209a = str;
        this.f24210b = i11;
        this.f24211c = z9;
    }
}
