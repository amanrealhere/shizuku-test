package p602z2;

import p578y9.AbstractC12705we;

/* JADX INFO: renamed from: z2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C12969e extends AbstractC12705we {
    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: a */
    public final boolean mo22215a(AbstractC12971g abstractC12971g, C12967c c12967c, C12967c c12967c2) {
        synchronized (abstractC12971g) {
            try {
                if (abstractC12971g.f47971b != c12967c) {
                    return false;
                }
                abstractC12971g.f47971b = c12967c2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: b */
    public final boolean mo22216b(AbstractC12971g abstractC12971g, Object obj, Object obj2) {
        synchronized (abstractC12971g) {
            try {
                if (abstractC12971g.f47970a != obj) {
                    return false;
                }
                abstractC12971g.f47970a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: c */
    public final boolean mo22217c(AbstractC12971g abstractC12971g, C12970f c12970f, C12970f c12970f2) {
        synchronized (abstractC12971g) {
            try {
                if (abstractC12971g.f47972c != c12970f) {
                    return false;
                }
                abstractC12971g.f47972c = c12970f2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: d */
    public final void mo22218d(C12970f c12970f, C12970f c12970f2) {
        c12970f.f47965b = c12970f2;
    }

    @Override // p578y9.AbstractC12705we
    /* JADX INFO: renamed from: e */
    public final void mo22219e(C12970f c12970f, Thread thread) {
        c12970f.f47964a = thread;
    }
}
