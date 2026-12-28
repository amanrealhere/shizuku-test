package p370p8;

import p476uc.C10368c;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;

/* JADX INFO: renamed from: p8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8191f implements InterfaceC10369d {

    /* JADX INFO: renamed from: a */
    public static final C8191f f34592a = new C8191f();

    /* JADX INFO: renamed from: b */
    public static final C10368c f34593b = C10368c.m19627c("requestTimeMs");

    /* JADX INFO: renamed from: c */
    public static final C10368c f34594c = C10368c.m19627c("requestUptimeMs");

    /* JADX INFO: renamed from: d */
    public static final C10368c f34595d = C10368c.m19627c("clientInfo");

    /* JADX INFO: renamed from: e */
    public static final C10368c f34596e = C10368c.m19627c("logSource");

    /* JADX INFO: renamed from: f */
    public static final C10368c f34597f = C10368c.m19627c("logSourceName");

    /* JADX INFO: renamed from: g */
    public static final C10368c f34598g = C10368c.m19627c("logEvent");

    /* JADX INFO: renamed from: h */
    public static final C10368c f34599h = C10368c.m19627c("qosTier");

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
        C8197l c8197l = (C8197l) ((AbstractC8204s) obj);
        interfaceC10370e.mo19400b(f34593b, c8197l.f34625a);
        interfaceC10370e.mo19400b(f34594c, c8197l.f34626b);
        interfaceC10370e.mo19399a(f34595d, c8197l.f34627c);
        interfaceC10370e.mo19399a(f34596e, c8197l.f34628d);
        interfaceC10370e.mo19399a(f34597f, c8197l.f34629e);
        interfaceC10370e.mo19399a(f34598g, c8197l.f34630f);
        interfaceC10370e.mo19399a(f34599h, c8197l.f34631g);
    }
}
