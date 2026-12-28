package p172g9;

import ba.C1085a;
import p088d9.C3971a;
import p116e9.InterfaceC4216h;

/* JADX INFO: renamed from: g9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5105h implements InterfaceC5096b {

    /* JADX INFO: renamed from: b */
    public static C5105h f24002b;

    /* JADX INFO: renamed from: c */
    public static final C5106i f24003c = new C5106i(0, 0, 0, false, false);

    /* JADX INFO: renamed from: a */
    public Object f24004a;

    public /* synthetic */ C5105h(Object obj) {
        this.f24004a = obj;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C5105h m12580b() {
        try {
            if (f24002b == null) {
                f24002b = new C5105h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f24002b;
    }

    @Override // p172g9.InterfaceC5096b
    /* JADX INFO: renamed from: a */
    public void mo11359a(C3971a c3971a) {
        C1085a c1085a = (C1085a) this.f24004a;
        if (c3971a.f20681b == 0) {
            c1085a.mo3601h(null, c1085a.f6850w);
            return;
        }
        C5105h c5105h = c1085a.f6842o;
        if (c5105h != null) {
            ((InterfaceC4216h) c5105h.f24004a).mo11685m(c3971a);
        }
    }
}
