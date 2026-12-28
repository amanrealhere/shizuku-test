package p021ay;

import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ay.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C0892i implements InterfaceC0895j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3942a;

    /* JADX INFO: renamed from: b */
    public final Object f3943b;

    public /* synthetic */ C0892i(int i11, Object obj) {
        this.f3942a = i11;
        this.f3943b = obj;
    }

    @Override // p021ay.InterfaceC0895j
    /* JADX INFO: renamed from: a */
    public final void mo2341a(Throwable th2) {
        switch (this.f3942a) {
            case 0:
                ((ScheduledFuture) this.f3943b).cancel(false);
                break;
            case 1:
                ((Function1) this.f3943b).invoke(th2);
                break;
            default:
                ((InterfaceC0905m0) this.f3943b).dispose();
                break;
        }
    }

    public final String toString() {
        switch (this.f3942a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f3943b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((Function1) this.f3943b).getClass().getSimpleName() + '@' + AbstractC0878d0.m2378t(this) + ']';
            default:
                return "DisposeOnCancel[" + ((InterfaceC0905m0) this.f3943b) + ']';
        }
    }
}
