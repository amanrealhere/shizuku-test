package p021ay;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p203hy.AbstractC5516a;
import p203hy.C5531p;
import p545x9.AbstractC11698d8;

/* JADX INFO: renamed from: ay.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0890h0 extends C5531p {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3939e = AtomicIntegerFieldUpdater.newUpdater(C0890h0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // p203hy.C5531p, p021ay.C0891h1
    /* JADX INFO: renamed from: m */
    public final void mo2392m(Object obj) {
        mo2396n(obj);
    }

    @Override // p203hy.C5531p, p021ay.C0891h1
    /* JADX INFO: renamed from: n */
    public final void mo2396n(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f3939e;
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                AbstractC5516a.m13050h(AbstractC0878d0.m2347E(obj), AbstractC11698d8.m20977b(this.f25394d));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
