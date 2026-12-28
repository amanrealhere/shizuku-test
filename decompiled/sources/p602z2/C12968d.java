package p602z2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p578y9.AbstractC12705we;

/* JADX INFO: renamed from: z2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12968d extends AbstractC12705we {

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceFieldUpdater f47958a;

    /* JADX INFO: renamed from: b */
    public final AtomicReferenceFieldUpdater f47959b;

    /* JADX INFO: renamed from: c */
    public final AtomicReferenceFieldUpdater f47960c;

    /* JADX INFO: renamed from: d */
    public final AtomicReferenceFieldUpdater f47961d;

    /* JADX INFO: renamed from: e */
    public final AtomicReferenceFieldUpdater f47962e;

    public C12968d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f47958a = atomicReferenceFieldUpdater;
        this.f47959b = atomicReferenceFieldUpdater2;
        this.f47960c = atomicReferenceFieldUpdater3;
        this.f47961d = atomicReferenceFieldUpdater4;
        this.f47962e = atomicReferenceFieldUpdater5;
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: a */
    public final boolean mo22215a(AbstractC12971g abstractC12971g, C12967c c12967c, C12967c c12967c2) {
        return this.f47961d.compareAndSet(abstractC12971g, c12967c, c12967c2);
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: b */
    public final boolean mo22216b(AbstractC12971g abstractC12971g, Object obj, Object obj2) {
        return this.f47962e.compareAndSet(abstractC12971g, obj, obj2);
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: c */
    public final boolean mo22217c(AbstractC12971g abstractC12971g, C12970f c12970f, C12970f c12970f2) {
        return this.f47960c.compareAndSet(abstractC12971g, c12970f, c12970f2);
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: d */
    public final void mo22218d(C12970f c12970f, C12970f c12970f2) {
        this.f47959b.lazySet(c12970f, c12970f2);
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: e */
    public final void mo22219e(C12970f c12970f, Thread thread) {
        this.f47958a.lazySet(c12970f, thread);
    }
}
