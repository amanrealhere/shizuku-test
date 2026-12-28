package p606z6;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import p187h7.C5349r;

/* JADX INFO: renamed from: z6.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13041i0 extends AbstractC13053o0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13041i0(Class cls, long j11) {
        super(cls);
        TimeUnit repeatIntervalTimeUnit = TimeUnit.MILLISECONDS;
        AbstractC6405j.m14278f(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        this.f48209c.m12823d(repeatIntervalTimeUnit.toMillis(j11));
    }

    @Override // p606z6.AbstractC13053o0
    /* JADX INFO: renamed from: b */
    public final AbstractC13055p0 mo22530b() {
        if (this.f48207a && this.f48209c.f24779j.f48166d) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
        C5349r c5349r = this.f48209c;
        if (c5349r.f24786q) {
            throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
        }
        return new C13043j0(this.f48208b, c5349r, this.f48210d);
    }

    @Override // p606z6.AbstractC13053o0
    /* JADX INFO: renamed from: c */
    public final AbstractC13053o0 mo22531c() {
        return this;
    }
}
