package p430rr;

import java.util.LinkedHashSet;

/* JADX INFO: renamed from: rr.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9022h0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37423a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9087q2 f37424b;

    public /* synthetic */ RunnableC9022h0(C9087q2 c9087q2, int i11) {
        this.f37423a = i11;
        this.f37424b = c9087q2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37423a) {
            case 0:
                this.f37424b.f37680q.mo12615q();
                break;
            default:
                C9087q2 c9087q2 = this.f37424b;
                C9094r2 c9094r2 = c9087q2.f37688y;
                C9094r2 c9094r3 = c9087q2.f37688y;
                LinkedHashSet linkedHashSet = c9094r2.f37708m.f37822L;
                if (linkedHashSet != null) {
                    linkedHashSet.remove(c9087q2);
                    if (c9094r3.f37708m.f37822L.isEmpty()) {
                        C9122v2 c9122v2 = c9094r3.f37708m;
                        c9122v2.f37849k0.m2710T0(c9122v2.f37823M, false);
                        C9122v2 c9122v3 = c9094r3.f37708m;
                        c9122v3.f37822L = null;
                        if (c9122v3.f37826P.get()) {
                            c9094r3.f37708m.f37825O.m2248d0(C9122v2.f37805q0);
                        }
                    }
                }
                break;
        }
    }
}
