package p430rr;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9015g0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f37411a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9087q2 f37412b;

    public RunnableC9015g0(C9087q2 c9087q2, long j11) {
        this.f37412b = c9087q2;
        this.f37411a = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j11 = this.f37411a;
        long jAbs = Math.abs(j11);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit.toNanos(1L);
        long jAbs2 = Math.abs(j11) % timeUnit.toNanos(1L);
        StringBuilder sb2 = new StringBuilder();
        if (j11 < 0) {
            sb2.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb2.append("Deadline CallOptions was exceeded after ");
        }
        sb2.append(nanos);
        sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb2.append("s waiting for ");
        C9087q2 c9087q2 = this.f37412b;
        sb2.append(c9087q2.f37673j);
        c9087q2.m18396O(C8668t1.f36452h.m17841h(sb2.toString()), true);
    }
}
