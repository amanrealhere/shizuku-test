package p430rr;

import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.j4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9040j4 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        throw C8668t1.m17836e(th2).m17841h("Uncaught exception in the SynchronizationContext. Re-thrown.").m17837a();
    }
}
