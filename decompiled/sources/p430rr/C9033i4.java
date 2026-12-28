package p430rr;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import p403qr.ExecutorC8686z1;
import p609zb.C13083j;

/* JADX INFO: renamed from: rr.i4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9033i4 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f37477a;

    /* JADX INFO: renamed from: b */
    public final ExecutorC8686z1 f37478b;

    /* JADX INFO: renamed from: c */
    public final RunnableC9024h2 f37479c;

    /* JADX INFO: renamed from: d */
    public final C13083j f37480d;

    /* JADX INFO: renamed from: e */
    public long f37481e;

    /* JADX INFO: renamed from: f */
    public boolean f37482f;

    /* JADX INFO: renamed from: g */
    public ScheduledFuture f37483g;

    public C9033i4(RunnableC9024h2 runnableC9024h2, ExecutorC8686z1 executorC8686z1, ScheduledExecutorService scheduledExecutorService, C13083j c13083j) {
        this.f37479c = runnableC9024h2;
        this.f37478b = executorC8686z1;
        this.f37477a = scheduledExecutorService;
        this.f37480d = c13083j;
        c13083j.m22560b();
    }
}
