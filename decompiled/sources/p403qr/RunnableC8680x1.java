package p403qr;

import p004a3.AbstractC0073a;
import p005a4.RunnableC0104p;

/* JADX INFO: renamed from: qr.x1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC8680x1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC8683y1 f36482a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC0104p f36483b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f36484c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ExecutorC8686z1 f36485d;

    public RunnableC8680x1(ExecutorC8686z1 executorC8686z1, RunnableC8683y1 runnableC8683y1, RunnableC0104p runnableC0104p, long j11) {
        this.f36485d = executorC8686z1;
        this.f36482a = runnableC8683y1;
        this.f36483b = runnableC0104p;
        this.f36484c = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f36485d.execute(this.f36482a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f36483b.toString());
        sb2.append("(scheduled in SynchronizationContext with delay of ");
        return AbstractC0073a.m157i(this.f36484c, ")", sb2);
    }
}
