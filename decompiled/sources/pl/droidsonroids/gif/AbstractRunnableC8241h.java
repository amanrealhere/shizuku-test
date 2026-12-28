package pl.droidsonroids.gif;

/* JADX INFO: renamed from: pl.droidsonroids.gif.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC8241h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C8236c f34774a;

    public AbstractRunnableC8241h(C8236c c8236c) {
        this.f34774a = c8236c;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo17345a();

    @Override // java.lang.Runnable
    public final void run() {
        boolean z9;
        try {
            GifInfoHandle gifInfoHandle = this.f34774a.f34771s;
            synchronized (gifInfoHandle) {
                z9 = gifInfoHandle.f34750a == 0;
            }
            if (z9) {
                return;
            }
            mo17345a();
        } catch (Throwable th2) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th2);
            }
            throw th2;
        }
    }
}
