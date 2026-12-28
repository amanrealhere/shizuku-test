package p299m1;

import p081d2.C3790r;
import p364p1.C8100b;
import p364p1.C8101c;

/* JADX INFO: renamed from: m1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7045e implements InterfaceC7069u {

    /* JADX INFO: renamed from: a */
    public final C3790r f30155a;

    /* JADX INFO: renamed from: b */
    public final Object f30156b = new Object();

    public C7045e(C3790r c3790r) {
        this.f30155a = c3790r;
    }

    @Override // p299m1.InterfaceC7069u
    /* JADX INFO: renamed from: a */
    public final void mo15285a(C8100b c8100b) {
        synchronized (this.f30156b) {
            if (!c8100b.f34245r) {
                c8100b.f34245r = true;
                c8100b.m17182b();
            }
        }
    }

    @Override // p299m1.InterfaceC7069u
    /* JADX INFO: renamed from: b */
    public final C8100b mo15286b() {
        C8100b c8100b;
        synchronized (this.f30156b) {
            AbstractC7043d.m15261a(this.f30155a);
            c8100b = new C8100b(new C8101c());
        }
        return c8100b;
    }
}
