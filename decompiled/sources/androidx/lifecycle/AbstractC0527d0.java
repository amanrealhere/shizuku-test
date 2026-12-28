package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0527d0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0536g0 f2130a;

    /* JADX INFO: renamed from: b */
    public boolean f2131b;

    /* JADX INFO: renamed from: c */
    public int f2132c = -1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0530e0 f2133d;

    public AbstractC0527d0(AbstractC0530e0 abstractC0530e0, InterfaceC0536g0 interfaceC0536g0) {
        this.f2133d = abstractC0530e0;
        this.f2130a = interfaceC0536g0;
    }

    /* JADX INFO: renamed from: a */
    public final void m1495a(boolean z9) {
        if (z9 == this.f2131b) {
            return;
        }
        this.f2131b = z9;
        int i11 = z9 ? 1 : -1;
        AbstractC0530e0 abstractC0530e0 = this.f2133d;
        int i12 = abstractC0530e0.f2137c;
        abstractC0530e0.f2137c = i11 + i12;
        if (!abstractC0530e0.f2138d) {
            abstractC0530e0.f2138d = true;
            while (true) {
                try {
                    int i13 = abstractC0530e0.f2137c;
                    if (i12 == i13) {
                        break;
                    } else {
                        i12 = i13;
                    }
                } catch (Throwable th2) {
                    abstractC0530e0.f2138d = false;
                    throw th2;
                }
            }
            abstractC0530e0.f2138d = false;
        }
        if (this.f2131b) {
            abstractC0530e0.m1500c(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m1496b() {
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1487c();
}
