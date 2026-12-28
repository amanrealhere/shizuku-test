package p430rr;

import p403qr.EnumC8614c;
import p403qr.EnumC8645m;

/* JADX INFO: renamed from: rr.h2 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9024h2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37443a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9122v2 f37444b;

    public /* synthetic */ RunnableC9024h2(C9122v2 c9122v2, int i11) {
        this.f37443a = i11;
        this.f37444b = c9122v2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37443a) {
            case 0:
                this.f37444b.m18427Z(true);
                break;
            case 1:
                C9122v2 c9122v2 = this.f37444b;
                if (!c9122v2.f37826P.get() && c9122v2.f37819I != null) {
                    c9122v2.m18427Z(false);
                    C9122v2.m18425Y(c9122v2);
                    break;
                }
                break;
            case 2:
                C9122v2 c9122v3 = this.f37444b;
                if (!c9122v3.f37826P.get()) {
                    if (c9122v3.f37818H) {
                        c9122v3.f37865x.m17848d();
                        if (c9122v3.f37818H) {
                            c9122v3.f37817G.mo17699D();
                        }
                    }
                    for (C9127w1 c9127w1 : c9122v3.f37821K) {
                        c9127w1.f37907m.execute(new RunnableC9086q1(c9127w1, 2));
                    }
                    break;
                }
                break;
            case 3:
                C9122v2 c9122v4 = this.f37444b;
                c9122v4.f37834X.mo17717u(EnumC8614c.INFO, "Entering SHUTDOWN state");
                c9122v4.f37813C.m11532a(EnumC8645m.SHUTDOWN);
                break;
            case 4:
                C9122v2 c9122v5 = this.f37444b;
                if (!c9122v5.f37827Q) {
                    c9122v5.f37827Q = true;
                    C9122v2.m18423W(c9122v5);
                    break;
                }
                break;
            default:
                C9122v2 c9122v6 = this.f37444b;
                if (c9122v6.f37819I != null) {
                    C9122v2.m18425Y(c9122v6);
                    break;
                }
                break;
        }
    }
}
