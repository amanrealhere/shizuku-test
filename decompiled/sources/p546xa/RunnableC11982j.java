package p546xa;

/* JADX INFO: renamed from: xa.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC11982j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45596a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12006v f45597b;

    public /* synthetic */ RunnableC11982j(C12006v c12006v, int i11) {
        this.f45596a = i11;
        this.f45597b = c12006v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f45596a;
        C12006v c12006v = this.f45597b;
        switch (i11) {
            case 0:
                c12006v.getClass();
                break;
            case 1:
                c12006v.m21457x();
                break;
            default:
                c12006v.f45737a3 = Float.NaN;
                break;
        }
    }
}
