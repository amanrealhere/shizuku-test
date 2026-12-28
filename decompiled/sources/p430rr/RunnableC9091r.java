package p430rr;

import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p040c0.C1308v0;
import p403qr.AbstractC8630h;
import p403qr.C8660r;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.r */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9091r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final boolean f37693a;

    /* JADX INFO: renamed from: b */
    public final boolean f37694b;

    /* JADX INFO: renamed from: c */
    public final long f37695c;

    /* JADX INFO: renamed from: d */
    public volatile ScheduledFuture f37696d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f37697e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9119v f37698f;

    public RunnableC9091r(C9119v c9119v, C8660r c8660r, boolean z9) {
        this.f37698f = c9119v;
        this.f37693a = z9;
        if (c8660r == null) {
            this.f37694b = false;
            this.f37695c = 0L;
        } else {
            this.f37694b = true;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            this.f37695c = c8660r.m17826c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final C8668t1 m18401a() {
        long j11 = this.f37695c;
        long jAbs = Math.abs(j11);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit.toNanos(1L);
        long jAbs2 = Math.abs(j11) % timeUnit.toNanos(1L);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f37693a ? "Context" : "CallOptions");
        sb2.append(" deadline exceeded after ");
        if (j11 < 0) {
            sb2.append('-');
        }
        sb2.append(nanos);
        Locale locale = Locale.US;
        sb2.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
        sb2.append("s. ");
        C9119v c9119v = this.f37698f;
        Long l11 = (Long) c9119v.f37772q.m17684a(AbstractC8630h.f36366a);
        sb2.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(l11 == null ? 0.0d : l11.longValue() / C9119v.f37764y)));
        if (c9119v.f37773r != null) {
            C1308v0 c1308v0 = new C1308v0(1);
            c9119v.f37773r.mo18280l(c1308v0);
            sb2.append(" ");
            sb2.append(c1308v0);
        }
        return C8668t1.f36452h.m17841h(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    public final void m18402b() {
        this.f37697e = true;
        ScheduledFuture scheduledFuture = this.f37696d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f37698f.f37769n.getClass();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f37698f.f37773r.mo18275g(m18401a());
    }
}
