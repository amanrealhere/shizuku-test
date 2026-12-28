package p021ay;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: ay.b1 */
/* JADX INFO: loaded from: classes2.dex */
public class C0873b1 extends C0891h1 implements InterfaceC0922s {

    /* JADX INFO: renamed from: c */
    public final boolean f3899c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0873b1(Job job) {
        super(true);
        boolean z9 = true;
        m2414Z(job);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0891h1.f3941b;
        InterfaceC0913p interfaceC0913p = (InterfaceC0913p) atomicReferenceFieldUpdater.get(this);
        C0916q c0916q = interfaceC0913p instanceof C0916q ? (C0916q) interfaceC0913p : null;
        if (c0916q == null) {
            z9 = false;
            break;
        }
        C0891h1 c0891h1M2340i = c0916q.m2340i();
        while (!c0891h1M2340i.mo2333Q()) {
            InterfaceC0913p interfaceC0913p2 = (InterfaceC0913p) atomicReferenceFieldUpdater.get(c0891h1M2340i);
            C0916q c0916q2 = interfaceC0913p2 instanceof C0916q ? (C0916q) interfaceC0913p2 : null;
            if (c0916q2 == null) {
                z9 = false;
                break;
            }
            c0891h1M2340i = c0916q2.m2340i();
        }
        this.f3899c = z9;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: Q */
    public final boolean mo2333Q() {
        return this.f3899c;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: R */
    public final boolean mo2334R() {
        return true;
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m2335q0() {
        return m2418d0(Unit.f28134a);
    }
}
