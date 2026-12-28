package ca;

import a10.C0009b;
import p115e8.C4206c;
import p172g9.AbstractC5116s;
import tm.C9809a;

/* JADX INFO: renamed from: ca.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1610h {

    /* JADX INFO: renamed from: a */
    public final C1615m f6535a = new C1615m();

    public C1610h() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3454a(Exception exc) {
        C1615m c1615m = this.f6535a;
        c1615m.getClass();
        AbstractC5116s.m12596f(exc, "Exception must not be null");
        synchronized (c1615m.f6545a) {
            try {
                if (c1615m.f6547c) {
                    return false;
                }
                c1615m.f6547c = true;
                c1615m.f6550f = exc;
                c1615m.f6546b.m13934n(c1615m);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C1610h(C9809a c9809a) {
        C4206c c4206c = new C4206c(3, this);
        c9809a.getClass();
        ((C1615m) c9809a.f40245b).m3457b(AbstractC1611i.f6536a, new C0009b(5, c4206c));
    }
}
