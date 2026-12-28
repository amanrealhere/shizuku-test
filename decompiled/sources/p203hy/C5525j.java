package p203hy;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: hy.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5525j {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25383a = AtomicReferenceFieldUpdater.newUpdater(C5525j.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new C5527l(8, false);

    /* JADX INFO: renamed from: a */
    public final boolean m13066a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f25383a;
            C5527l c5527l = (C5527l) atomicReferenceFieldUpdater.get(this);
            int iM13069a = c5527l.m13069a(runnable);
            if (iM13069a == 0) {
                return true;
            }
            if (iM13069a == 1) {
                atomicReferenceFieldUpdater.compareAndSet(this, c5527l, c5527l.m13071c());
            } else if (iM13069a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m13067b() {
        C5527l c5527l = (C5527l) f25383a.get(this);
        c5527l.getClass();
        long j11 = C5527l.f25386f.get(c5527l);
        return 1073741823 & (((int) ((j11 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j11)));
    }

    /* JADX INFO: renamed from: c */
    public final Object m13068c() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f25383a;
            C5527l c5527l = (C5527l) atomicReferenceFieldUpdater.get(this);
            Object objM13072d = c5527l.m13072d();
            if (objM13072d != C5527l.f25387g) {
                return objM13072d;
            }
            atomicReferenceFieldUpdater.compareAndSet(this, c5527l, c5527l.m13071c());
        }
    }
}
