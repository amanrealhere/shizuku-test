package p403qr;

/* JADX INFO: renamed from: qr.y1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC8683y1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final Runnable f36488a;

    /* JADX INFO: renamed from: b */
    public boolean f36489b;

    /* JADX INFO: renamed from: c */
    public boolean f36490c;

    public RunnableC8683y1(Runnable runnable) {
        this.f36488a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f36489b) {
            return;
        }
        this.f36490c = true;
        this.f36488a.run();
    }
}
