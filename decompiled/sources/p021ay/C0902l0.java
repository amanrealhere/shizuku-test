package p021ay;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: ay.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0902l0 implements InterfaceC0905m0 {

    /* JADX INFO: renamed from: a */
    public final ScheduledFuture f3952a;

    public C0902l0(ScheduledFuture scheduledFuture) {
        this.f3952a = scheduledFuture;
    }

    @Override // p021ay.InterfaceC0905m0
    public final void dispose() {
        this.f3952a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f3952a + ']';
    }
}
