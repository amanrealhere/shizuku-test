package p430rr;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.b5 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC8985b5 implements Executor {

    /* JADX INFO: renamed from: c */
    public static final Logger f37345c = Logger.getLogger(ExecutorC8985b5.class.getName());

    /* JADX INFO: renamed from: a */
    public boolean f37346a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f37347b;

    /* JADX INFO: renamed from: a */
    public final void m18272a() {
        while (true) {
            Runnable runnable = (Runnable) this.f37347b.poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th2) {
                f37345c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC12580pf.m22112i(runnable, "'task' must not be null.");
        if (this.f37346a) {
            if (this.f37347b == null) {
                this.f37347b = new ArrayDeque(4);
            }
            this.f37347b.add(runnable);
            return;
        }
        this.f37346a = true;
        try {
            runnable.run();
            if (this.f37347b != null) {
                m18272a();
            }
            this.f37346a = false;
        } catch (Throwable th2) {
            try {
                f37345c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
            } finally {
                if (this.f37347b != null) {
                    m18272a();
                }
                this.f37346a = false;
            }
        }
    }
}
