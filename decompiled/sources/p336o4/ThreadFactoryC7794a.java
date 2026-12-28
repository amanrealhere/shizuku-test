package p336o4;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: o4.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC7794a implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f32588a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f32588a);
        thread.setPriority(10);
        return thread;
    }
}
