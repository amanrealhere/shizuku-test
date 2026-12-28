package p236j7;

import p522w9.AbstractC11356vb;

/* JADX INFO: renamed from: j7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6112f extends AbstractC11356vb {
    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: a */
    public final boolean mo13882a(AbstractC6114h abstractC6114h, C6110d c6110d, C6110d c6110d2) {
        synchronized (abstractC6114h) {
            try {
                if (abstractC6114h.f27222b != c6110d) {
                    return false;
                }
                abstractC6114h.f27222b = c6110d2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: b */
    public final boolean mo13883b(AbstractC6114h abstractC6114h, Object obj, Object obj2) {
        synchronized (abstractC6114h) {
            try {
                if (abstractC6114h.f27221a != obj) {
                    return false;
                }
                abstractC6114h.f27221a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: c */
    public final boolean mo13884c(AbstractC6114h abstractC6114h, C6113g c6113g, C6113g c6113g2) {
        synchronized (abstractC6114h) {
            try {
                if (abstractC6114h.f27223c != c6113g) {
                    return false;
                }
                abstractC6114h.f27223c = c6113g2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: d */
    public final void mo13885d(C6113g c6113g, C6113g c6113g2) {
        c6113g.f27216b = c6113g2;
    }

    @Override // p522w9.AbstractC11356vb
    /* JADX INFO: renamed from: e */
    public final void mo13886e(C6113g c6113g, Thread thread) {
        c6113g.f27215a = thread;
    }
}
