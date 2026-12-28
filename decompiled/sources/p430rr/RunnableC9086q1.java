package p430rr;

import p403qr.EnumC8614c;
import p403qr.EnumC8645m;
import q00.C8473c;

/* JADX INFO: renamed from: rr.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9086q1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37669a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9127w1 f37670b;

    public /* synthetic */ RunnableC9086q1(C9127w1 c9127w1, int i11) {
        this.f37669a = i11;
        this.f37670b = c9127w1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37669a) {
            case 0:
                C9127w1 c9127w1 = this.f37670b;
                c9127w1.f37912r = null;
                c9127w1.f37904j.mo17717u(EnumC8614c.INFO, "CONNECTING after backoff");
                C9127w1.m18439f(c9127w1, EnumC8645m.CONNECTING);
                C9127w1.m18440g(c9127w1);
                break;
            case 1:
                if (this.f37670b.f37919y.f36413a == EnumC8645m.IDLE) {
                    this.f37670b.f37904j.mo17717u(EnumC8614c.INFO, "CONNECTING as requested");
                    C9127w1.m18439f(this.f37670b, EnumC8645m.CONNECTING);
                    C9127w1.m18440g(this.f37670b);
                }
                break;
            case 2:
                if (this.f37670b.f37919y.f36413a == EnumC8645m.TRANSIENT_FAILURE) {
                    C9127w1 c9127w2 = this.f37670b;
                    c9127w2.f37907m.m17848d();
                    C8473c c8473c = c9127w2.f37912r;
                    if (c8473c != null) {
                        c8473c.m17574i();
                        c9127w2.f37912r = null;
                        c9127w2.f37910p = null;
                    }
                    this.f37670b.f37904j.mo17717u(EnumC8614c.INFO, "CONNECTING; backoff interrupted");
                    C9127w1.m18439f(this.f37670b, EnumC8645m.CONNECTING);
                    C9127w1.m18440g(this.f37670b);
                    break;
                }
                break;
            default:
                C9127w1 c9127w3 = this.f37670b;
                c9127w3.f37904j.mo17717u(EnumC8614c.INFO, "Terminated");
                C9122v2 c9122v2 = ((C9115u2) c9127w3.f37898d.f35951b).f37758s;
                c9122v2.f37821K.remove(c9127w3);
                C9122v2.m18424X(c9122v2);
                break;
        }
    }
}
