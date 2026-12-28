package p606z6;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: z6.q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC13056q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48215a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicBoolean f48216b;

    public /* synthetic */ RunnableC13056q(AtomicBoolean atomicBoolean, int i11) {
        this.f48215a = i11;
        this.f48216b = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f48215a;
        AtomicBoolean atomicBoolean = this.f48216b;
        switch (i11) {
            case 0:
                atomicBoolean.set(true);
                break;
            default:
                atomicBoolean.set(true);
                break;
        }
    }
}
