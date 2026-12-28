package p203hy;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: hy.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5517b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25362a = AtomicReferenceFieldUpdater.newUpdater(AbstractC5517b.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25363b = AtomicReferenceFieldUpdater.newUpdater(AbstractC5517b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC5517b(AbstractC5532q abstractC5532q) {
        this._prev$volatile = abstractC5532q;
    }

    /* JADX INFO: renamed from: b */
    public final void m13055b() {
        f25363b.set(this, null);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC5517b m13056c() {
        Object obj = f25362a.get(this);
        if (obj == AbstractC5516a.f25355a) {
            return null;
        }
        return (AbstractC5517b) obj;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo13057d();

    /* JADX INFO: renamed from: e */
    public final void m13058e() {
        Object obj;
        AbstractC5517b abstractC5517bM13056c;
        if (m13056c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f25363b;
            AbstractC5517b abstractC5517b = (AbstractC5517b) atomicReferenceFieldUpdater.get(this);
            while (abstractC5517b != null && abstractC5517b.mo13057d()) {
                abstractC5517b = (AbstractC5517b) atomicReferenceFieldUpdater.get(abstractC5517b);
            }
            AbstractC5517b abstractC5517bM13056c2 = m13056c();
            AbstractC6405j.m14275c(abstractC5517bM13056c2);
            while (abstractC5517bM13056c2.mo13057d() && (abstractC5517bM13056c = abstractC5517bM13056c2.m13056c()) != null) {
                abstractC5517bM13056c2 = abstractC5517bM13056c;
            }
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC5517bM13056c2);
            } while (!atomicReferenceFieldUpdater.compareAndSet(abstractC5517bM13056c2, obj, ((AbstractC5517b) obj) == null ? null : abstractC5517b));
            if (abstractC5517b != null) {
                f25362a.set(abstractC5517b, abstractC5517bM13056c2);
            }
            if (!abstractC5517bM13056c2.mo13057d() || abstractC5517bM13056c2.m13056c() == null) {
                if (abstractC5517b == null || !abstractC5517b.mo13057d()) {
                    return;
                }
            }
        }
    }
}
