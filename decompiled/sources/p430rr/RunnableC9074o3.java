package p430rr;

/* JADX INFO: renamed from: rr.o3 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9074o3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9123v3 f37643b;

    public /* synthetic */ RunnableC9074o3(C9123v3 c9123v3, int i11) {
        this.f37642a = i11;
        this.f37643b = c9123v3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37642a) {
            case 0:
                C9123v3 c9123v3 = this.f37643b;
                c9123v3.f37882v = null;
                c9123v3.f37873m.f24284b = 0;
                c9123v3.mo17701G();
                break;
            default:
                C9123v3 c9123v4 = this.f37643b;
                c9123v4.f37876p = null;
                if (c9123v4.f37873m.m12667f()) {
                    c9123v4.mo17701G();
                }
                break;
        }
    }
}
