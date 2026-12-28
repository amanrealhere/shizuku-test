package p021ay;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ay.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0944z0 extends AbstractC0876c1 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4002f = AtomicIntegerFieldUpdater.newUpdater(C0944z0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* JADX INFO: renamed from: e */
    public final Function1 f4003e;

    public C0944z0(Function1 function1) {
        this.f4003e = function1;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: j */
    public final boolean mo2336j() {
        return true;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: k */
    public final void mo2337k(Throwable th2) {
        if (f4002f.compareAndSet(this, 0, 1)) {
            this.f4003e.invoke(th2);
        }
    }
}
