package p370p8;

import p476uc.C10368c;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;

/* JADX INFO: renamed from: p8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C8190e implements InterfaceC10369d {

    /* JADX INFO: renamed from: a */
    public static final C8190e f34584a = new C8190e();

    /* JADX INFO: renamed from: b */
    public static final C10368c f34585b = C10368c.m19627c("eventTimeMs");

    /* JADX INFO: renamed from: c */
    public static final C10368c f34586c = C10368c.m19627c("eventCode");

    /* JADX INFO: renamed from: d */
    public static final C10368c f34587d = C10368c.m19627c("eventUptimeMs");

    /* JADX INFO: renamed from: e */
    public static final C10368c f34588e = C10368c.m19627c("sourceExtension");

    /* JADX INFO: renamed from: f */
    public static final C10368c f34589f = C10368c.m19627c("sourceExtensionJsonProto3");

    /* JADX INFO: renamed from: g */
    public static final C10368c f34590g = C10368c.m19627c("timezoneOffsetSeconds");

    /* JADX INFO: renamed from: h */
    public static final C10368c f34591h = C10368c.m19627c("networkConnectionInfo");

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
        C8196k c8196k = (C8196k) ((AbstractC8203r) obj);
        interfaceC10370e.mo19400b(f34585b, c8196k.f34618a);
        interfaceC10370e.mo19399a(f34586c, c8196k.f34619b);
        interfaceC10370e.mo19400b(f34587d, c8196k.f34620c);
        interfaceC10370e.mo19399a(f34588e, c8196k.f34621d);
        interfaceC10370e.mo19399a(f34589f, c8196k.f34622e);
        interfaceC10370e.mo19400b(f34590g, c8196k.f34623f);
        interfaceC10370e.mo19399a(f34591h, c8196k.f34624g);
    }
}
