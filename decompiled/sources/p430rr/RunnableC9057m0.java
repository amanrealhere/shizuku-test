package p430rr;

import p20.C8114d;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9057m0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37587a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8114d f37588b;

    public /* synthetic */ RunnableC9057m0(C8114d c8114d, int i11) {
        this.f37587a = i11;
        this.f37588b = c8114d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37587a) {
            case 0:
                this.f37588b.m17204u(true);
                break;
            case 1:
                this.f37588b.m17204u(false);
                break;
            default:
                C9122v2 c9122v2 = (C9122v2) this.f37588b.f34309b;
                AbstractC12580pf.m22117n("Channel must have been shut down", c9122v2.f37826P.get());
                c9122v2.f37828R = true;
                c9122v2.m18432f0(false);
                C9122v2.m18423W(c9122v2);
                C9122v2.m18424X(c9122v2);
                break;
        }
    }
}
