package p210i4;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: i4.m */
/* JADX INFO: loaded from: classes.dex */
public final class C5639m extends WeakReference {

    /* JADX INFO: renamed from: a */
    public final C5637k f25719a;

    /* JADX INFO: renamed from: b */
    public Object f25720b;

    public C5639m(AbstractC5638l abstractC5638l, C5637k c5637k, ReferenceQueue referenceQueue) {
        super(abstractC5638l, referenceQueue);
        this.f25719a = c5637k;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13169a() {
        boolean z9;
        Object obj = this.f25720b;
        if (obj != null) {
            C5637k c5637k = this.f25719a;
            c5637k.getClass();
            AbstractC5627a abstractC5627a = (AbstractC5627a) obj;
            synchronized (abstractC5627a) {
                try {
                    C5633g c5633g = abstractC5627a.f25690a;
                    if (c5633g != null) {
                        synchronized (c5633g) {
                            try {
                                if (c5633g.f25697d == 0) {
                                    c5633g.f25694a.remove(c5637k);
                                } else {
                                    int iLastIndexOf = c5633g.f25694a.lastIndexOf(c5637k);
                                    if (iLastIndexOf >= 0) {
                                        c5633g.m13157f(iLastIndexOf);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            z9 = true;
        } else {
            z9 = false;
        }
        this.f25720b = null;
        return z9;
    }
}
