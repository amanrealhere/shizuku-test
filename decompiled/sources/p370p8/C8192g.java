package p370p8;

import p476uc.C10368c;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;

/* JADX INFO: renamed from: p8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8192g implements InterfaceC10369d {

    /* JADX INFO: renamed from: a */
    public static final C8192g f34600a = new C8192g();

    /* JADX INFO: renamed from: b */
    public static final C10368c f34601b = C10368c.m19627c("networkType");

    /* JADX INFO: renamed from: c */
    public static final C10368c f34602c = C10368c.m19627c("mobileSubtype");

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
        C8199n c8199n = (C8199n) ((AbstractC8207v) obj);
        interfaceC10370e.mo19399a(f34601b, c8199n.f34633a);
        interfaceC10370e.mo19399a(f34602c, c8199n.f34634b);
    }
}
