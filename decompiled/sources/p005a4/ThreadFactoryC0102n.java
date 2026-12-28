package p005a4;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: a4.n */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC0102n implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f276a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f276a) {
            case 0:
                return new C0101m(runnable);
            default:
                Thread thread = new Thread(runnable);
                thread.setPriority(1);
                thread.setDaemon(true);
                return thread;
        }
    }
}
