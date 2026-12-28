package p236j7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p522w9.AbstractC11356vb;

/* JADX INFO: renamed from: j7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6111e extends AbstractC11356vb {

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceFieldUpdater f27209a;

    /* JADX INFO: renamed from: b */
    public final AtomicReferenceFieldUpdater f27210b;

    /* JADX INFO: renamed from: c */
    public final AtomicReferenceFieldUpdater f27211c;

    /* JADX INFO: renamed from: d */
    public final AtomicReferenceFieldUpdater f27212d;

    /* JADX INFO: renamed from: e */
    public final AtomicReferenceFieldUpdater f27213e;

    public C6111e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f27209a = atomicReferenceFieldUpdater;
        this.f27210b = atomicReferenceFieldUpdater2;
        this.f27211c = atomicReferenceFieldUpdater3;
        this.f27212d = atomicReferenceFieldUpdater4;
        this.f27213e = atomicReferenceFieldUpdater5;
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: a */
    public final boolean mo13882a(AbstractC6114h abstractC6114h, C6110d c6110d, C6110d c6110d2) {
        return this.f27212d.compareAndSet(abstractC6114h, c6110d, c6110d2);
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: b */
    public final boolean mo13883b(AbstractC6114h abstractC6114h, Object obj, Object obj2) {
        return this.f27213e.compareAndSet(abstractC6114h, obj, obj2);
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: c */
    public final boolean mo13884c(AbstractC6114h abstractC6114h, C6113g c6113g, C6113g c6113g2) {
        return this.f27211c.compareAndSet(abstractC6114h, c6113g, c6113g2);
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: d */
    public final void mo13885d(C6113g c6113g, C6113g c6113g2) {
        this.f27210b.lazySet(c6113g, c6113g2);
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: e */
    public final void mo13886e(C6113g c6113g, Thread thread) {
        this.f27209a.lazySet(c6113g, thread);
    }
}
