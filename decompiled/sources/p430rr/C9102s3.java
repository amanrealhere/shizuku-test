package p430rr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import mh.RunnableC7272e;
import p403qr.AbstractC8652o0;
import p403qr.C8646m0;
import p403qr.ExecutorC8686z1;

/* JADX INFO: renamed from: rr.s3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9102s3 extends AbstractC8652o0 {

    /* JADX INFO: renamed from: a */
    public final C9123v3 f37721a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f37722b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9123v3 f37723c;

    public C9102s3(C9123v3 c9123v3, C9123v3 c9123v4) {
        this.f37723c = c9123v3;
        this.f37721a = c9123v4;
    }

    @Override // p403qr.AbstractC8652o0
    /* JADX INFO: renamed from: a */
    public final C8646m0 mo17808a(C8977a4 c8977a4) {
        if (this.f37722b.compareAndSet(false, true)) {
            ExecutorC8686z1 executorC8686z1Mo17715p = this.f37723c.f37871k.mo17715p();
            C9123v3 c9123v3 = this.f37721a;
            Objects.requireNonNull(c9123v3);
            executorC8686z1Mo17715p.execute(new RunnableC7272e(18, c9123v3));
        }
        return C8646m0.m17813b("pick_first: requesting connection");
    }
}
