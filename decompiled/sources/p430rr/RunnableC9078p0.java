package p430rr;

/* JADX INFO: renamed from: rr.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9078p0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37652a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f37653b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9064n0 f37654c;

    public /* synthetic */ RunnableC9078p0(C9064n0 c9064n0, int i11, int i12) {
        this.f37652a = i12;
        this.f37654c = c9064n0;
        this.f37653b = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37652a) {
            case 0:
                this.f37654c.f37603d.mo18302a(this.f37653b);
                break;
            case 1:
                this.f37654c.f37603d.mo18277i(this.f37653b);
                break;
            default:
                this.f37654c.f37603d.mo18274f(this.f37653b);
                break;
        }
    }
}
