package p430rr;

import java.util.logging.Level;
import java.util.logging.Logger;
import p578y9.AbstractC12580pf;
import p609zb.AbstractC13087n;

/* JADX INFO: renamed from: rr.e2 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9003e2 implements Runnable {

    /* JADX INFO: renamed from: b */
    public static final Logger f37384b = Logger.getLogger(RunnableC9003e2.class.getName());

    /* JADX INFO: renamed from: a */
    public final Runnable f37385a;

    public RunnableC9003e2(Runnable runnable) {
        AbstractC12580pf.m22112i(runnable, "task");
        this.f37385a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f37385a;
        try {
            runnable.run();
        } catch (Throwable th2) {
            f37384b.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
            AbstractC13087n.m22561a(th2);
            throw new AssertionError(th2);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.f37385a + ")";
    }
}
