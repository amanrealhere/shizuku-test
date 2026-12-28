package p430rr;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p359ow.C8056e;
import p578y9.AbstractC12580pf;
import p609zb.C13083j;

/* JADX INFO: renamed from: rr.d2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8996d2 {

    /* JADX INFO: renamed from: k */
    public static final long f37367k = TimeUnit.SECONDS.toNanos(10);

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f37368a;

    /* JADX INFO: renamed from: b */
    public final C13083j f37369b;

    /* JADX INFO: renamed from: c */
    public final C8056e f37370c;

    /* JADX INFO: renamed from: d */
    public EnumC8989c2 f37371d;

    /* JADX INFO: renamed from: e */
    public ScheduledFuture f37372e;

    /* JADX INFO: renamed from: f */
    public ScheduledFuture f37373f;

    /* JADX INFO: renamed from: g */
    public final RunnableC9003e2 f37374g;

    /* JADX INFO: renamed from: h */
    public final RunnableC9003e2 f37375h;

    /* JADX INFO: renamed from: i */
    public final long f37376i;

    /* JADX INFO: renamed from: j */
    public final long f37377j;

    static {
        TimeUnit.MILLISECONDS.toNanos(10L);
    }

    public C8996d2(C8056e c8056e, ScheduledExecutorService scheduledExecutorService, long j11, long j12) {
        C13083j c13083j = new C13083j();
        this.f37371d = EnumC8989c2.IDLE;
        this.f37374g = new RunnableC9003e2(new RunnableC8975a2(this, 0));
        this.f37375h = new RunnableC9003e2(new RunnableC8975a2(this, 1));
        this.f37370c = c8056e;
        AbstractC12580pf.m22112i(scheduledExecutorService, "scheduler");
        this.f37368a = scheduledExecutorService;
        this.f37369b = c13083j;
        this.f37376i = j11;
        this.f37377j = j12;
        c13083j.f48262a = false;
        c13083j.m22560b();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m18300a() {
        try {
            C13083j c13083j = this.f37369b;
            c13083j.f48262a = false;
            c13083j.m22560b();
            EnumC8989c2 enumC8989c2 = this.f37371d;
            EnumC8989c2 enumC8989c3 = EnumC8989c2.PING_SCHEDULED;
            if (enumC8989c2 == enumC8989c3) {
                this.f37371d = EnumC8989c2.PING_DELAYED;
            } else if (enumC8989c2 == EnumC8989c2.PING_SENT || enumC8989c2 == EnumC8989c2.IDLE_AND_PING_SENT) {
                ScheduledFuture scheduledFuture = this.f37372e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.f37371d == EnumC8989c2.IDLE_AND_PING_SENT) {
                    this.f37371d = EnumC8989c2.IDLE;
                } else {
                    this.f37371d = enumC8989c3;
                    AbstractC12580pf.m22117n("There should be no outstanding pingFuture", this.f37373f == null);
                    this.f37373f = this.f37368a.schedule(this.f37375h, this.f37376i, TimeUnit.NANOSECONDS);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m18301b() {
        try {
            EnumC8989c2 enumC8989c2 = this.f37371d;
            if (enumC8989c2 == EnumC8989c2.IDLE) {
                this.f37371d = EnumC8989c2.PING_SCHEDULED;
                if (this.f37373f == null) {
                    ScheduledExecutorService scheduledExecutorService = this.f37368a;
                    RunnableC9003e2 runnableC9003e2 = this.f37375h;
                    long j11 = this.f37376i;
                    C13083j c13083j = this.f37369b;
                    this.f37373f = scheduledExecutorService.schedule(runnableC9003e2, j11 - c13083j.m22559a(), TimeUnit.NANOSECONDS);
                }
            } else if (enumC8989c2 == EnumC8989c2.IDLE_AND_PING_SENT) {
                this.f37371d = EnumC8989c2.PING_SENT;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
