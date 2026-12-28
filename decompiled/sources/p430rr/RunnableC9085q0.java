package p430rr;

/* JADX INFO: renamed from: rr.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9085q0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37667a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9064n0 f37668b;

    public /* synthetic */ RunnableC9085q0(C9064n0 c9064n0, int i11) {
        this.f37667a = i11;
        this.f37668b = c9064n0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37667a) {
            case 0:
                this.f37668b.f37603d.mo18305e();
                break;
            case 1:
                this.f37668b.m18385o();
                break;
            case 2:
                this.f37668b.f37603d.flush();
                break;
            default:
                this.f37668b.f37603d.mo18276h();
                break;
        }
    }
}
