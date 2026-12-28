package p430rr;

import java.util.logging.Level;
import java.util.logging.Logger;
import p403qr.C8628g0;

/* JADX INFO: renamed from: rr.i2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9031i2 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9122v2 f37473a;

    public C9031i2(C9122v2 c9122v2) {
        this.f37473a = c9122v2;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        Logger logger = C9122v2.f37803o0;
        Level level = Level.SEVERE;
        StringBuilder sb2 = new StringBuilder("[");
        C9122v2 c9122v2 = this.f37473a;
        C8628g0 c8628g0 = c9122v2.f37846j;
        sb2.append(c8628g0);
        sb2.append("] Uncaught exception in the SynchronizationContext. Panic!");
        logger.log(level, sb2.toString(), th2);
        try {
            c9122v2.m18429c0(th2);
        } catch (Throwable th3) {
            logger.log(level, "[" + c8628g0 + "] Uncaught exception while panicking", th3);
        }
    }
}
