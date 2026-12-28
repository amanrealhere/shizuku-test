package p430rr;

import java.util.concurrent.atomic.AtomicBoolean;
import mh.RunnableC7272e;
import p403qr.AbstractC8652o0;
import p403qr.C8646m0;

/* JADX INFO: renamed from: rr.y3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9141y3 extends AbstractC8652o0 {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f37987a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9147z3 f37988b;

    public C9141y3(C9147z3 c9147z3) {
        this.f37988b = c9147z3;
    }

    @Override // p403qr.AbstractC8652o0
    /* JADX INFO: renamed from: a */
    public final C8646m0 mo17808a(C8977a4 c8977a4) {
        if (this.f37987a.compareAndSet(false, true)) {
            C9147z3 c9147z3 = this.f37988b;
            c9147z3.f38003j.mo17715p().execute(new RunnableC7272e(19, c9147z3));
        }
        return C8646m0.m17813b("pick_first: requesting connection");
    }
}
