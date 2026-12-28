package p430rr;

import java.util.concurrent.TimeUnit;
import p609zb.C13083j;

/* JADX INFO: renamed from: rr.h4 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9026h4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37463a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9033i4 f37464b;

    public /* synthetic */ RunnableC9026h4(C9033i4 c9033i4, int i11) {
        this.f37463a = i11;
        this.f37464b = c9033i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37463a) {
            case 0:
                C9033i4 c9033i4 = this.f37464b;
                if (!c9033i4.f37482f) {
                    c9033i4.f37483g = null;
                } else {
                    C13083j c13083j = c9033i4.f37480d;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long jM22559a = c9033i4.f37481e - c13083j.m22559a();
                    if (jM22559a <= 0) {
                        c9033i4.f37482f = false;
                        c9033i4.f37483g = null;
                        c9033i4.f37479c.run();
                    } else {
                        c9033i4.f37483g = c9033i4.f37477a.schedule(new RunnableC9026h4(c9033i4, 1), jM22559a, timeUnit);
                    }
                }
                break;
            default:
                C9033i4 c9033i5 = this.f37464b;
                c9033i5.f37478b.execute(new RunnableC9026h4(c9033i5, 0));
                break;
        }
    }
}
