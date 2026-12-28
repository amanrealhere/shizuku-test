package p606z6;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: z6.c */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC13028c implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f48157a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f48158b;

    public ThreadFactoryC13028c(boolean z9) {
        this.f48158b = z9;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AbstractC6405j.m14278f(runnable, "runnable");
        StringBuilder sbM170v = AbstractC0073a.m170v(this.f48158b ? "WM.task-" : "androidx.work-");
        sbM170v.append(this.f48157a.incrementAndGet());
        return new Thread(runnable, sbM170v.toString());
    }
}
