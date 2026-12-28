package p021ay;

/* JADX INFO: renamed from: ay.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0917q0 extends AbstractRunnableC0920r0 {

    /* JADX INFO: renamed from: c */
    public final Runnable f3969c;

    public C0917q0(Runnable runnable, long j11) {
        super(j11);
        this.f3969c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3969c.run();
    }

    @Override // p021ay.AbstractRunnableC0920r0
    public final String toString() {
        return super.toString() + this.f3969c;
    }
}
