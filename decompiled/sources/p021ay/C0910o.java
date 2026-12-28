package p021ay;

import ec.C4223b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p203hy.AbstractC5516a;
import p203hy.C5521f;

/* JADX INFO: renamed from: ay.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C0910o extends AbstractC0876c1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3963e;

    /* JADX INFO: renamed from: f */
    public final C0904m f3964f;

    public /* synthetic */ C0910o(C0904m c0904m, int i11) {
        this.f3963e = i11;
        this.f3964f = c0904m;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: j */
    public final boolean mo2336j() {
        switch (this.f3963e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: k */
    public final void mo2337k(Throwable th2) {
        switch (this.f3963e) {
            case 0:
                C0891h1 c0891h1M2340i = m2340i();
                C0904m c0904m = this.f3964f;
                Throwable thMo2385n = c0904m.mo2385n(c0891h1M2340i);
                if (c0904m.m2463u()) {
                    C5521f c5521f = (C5521f) c0904m.f3957d;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5521f.f25368H;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(c5521f);
                        C4223b c4223b = AbstractC5516a.f25357c;
                        if (AbstractC6405j.m14274b(obj, c4223b)) {
                            if (atomicReferenceFieldUpdater.compareAndSet(c5521f, c4223b, thMo2385n)) {
                                break;
                            }
                        } else if (obj instanceof Throwable) {
                            break;
                        } else if (atomicReferenceFieldUpdater.compareAndSet(c5521f, obj, null)) {
                        }
                    }
                }
                c0904m.mo2443w(thMo2385n);
                if (!c0904m.m2463u()) {
                    c0904m.m2456l();
                }
                break;
            default:
                this.f3964f.resumeWith(Unit.f28134a);
                break;
        }
    }
}
