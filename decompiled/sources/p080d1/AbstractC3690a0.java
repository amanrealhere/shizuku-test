package p080d1;

import p450t0.C9633e;

/* JADX INFO: renamed from: d1.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3690a0 implements InterfaceC3720z {

    /* JADX INFO: renamed from: a */
    public final C9633e f19793a = new C9633e(0);

    /* JADX INFO: renamed from: b */
    public final boolean m10916b(int i11) {
        return (this.f19793a.get() & i11) != 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m10917c(int i11) {
        C9633e c9633e;
        int i12;
        do {
            c9633e = this.f19793a;
            i12 = c9633e.get();
            if ((i12 & i11) != 0) {
                return;
            }
        } while (!c9633e.compareAndSet(i12, i12 | i11));
    }
}
