package p430rr;

import p403qr.C8668t1;
import sr.C9498p;

/* JADX INFO: renamed from: rr.m1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9058m1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37589a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8982b2 f37590b;

    public RunnableC9058m1(C8982b2 c8982b2, long j11) {
        this.f37590b = c8982b2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37589a) {
            case 0:
                this.f37590b.getClass();
                break;
            default:
                ((C9498p) this.f37590b.f37333a.f34116b).m18655r(C8668t1.f36457m.m17841h("Keepalive failed. The connection is likely gone"));
                break;
        }
    }

    public RunnableC9058m1(C8982b2 c8982b2, C8668t1 c8668t1) {
        this.f37590b = c8982b2;
    }
}
