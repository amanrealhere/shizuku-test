package p522w9;

import p474u9.AbstractC10177l0;
import p476uc.C10368c;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w9.g5 */
/* JADX INFO: loaded from: classes.dex */
public final class C11069g5 implements InterfaceC10369d {

    /* JADX INFO: renamed from: a */
    public static final C11069g5 f43859a = new C11069g5();

    /* JADX INFO: renamed from: b */
    public static final C10368c f43860b = new C10368c("maxMs", AbstractC8471a.m17559t(AbstractC10177l0.m19448n(InterfaceC11215o0.class, new C11158l0(1, EnumC11196n0.zza))));

    /* JADX INFO: renamed from: c */
    public static final C10368c f43861c = new C10368c("minMs", AbstractC8471a.m17559t(AbstractC10177l0.m19448n(InterfaceC11215o0.class, new C11158l0(2, EnumC11196n0.zza))));

    /* JADX INFO: renamed from: d */
    public static final C10368c f43862d = new C10368c("avgMs", AbstractC8471a.m17559t(AbstractC10177l0.m19448n(InterfaceC11215o0.class, new C11158l0(3, EnumC11196n0.zza))));

    /* JADX INFO: renamed from: e */
    public static final C10368c f43863e = new C10368c("firstQuartileMs", AbstractC8471a.m17559t(AbstractC10177l0.m19448n(InterfaceC11215o0.class, new C11158l0(4, EnumC11196n0.zza))));

    /* JADX INFO: renamed from: f */
    public static final C10368c f43864f = new C10368c("medianMs", AbstractC8471a.m17559t(AbstractC10177l0.m19448n(InterfaceC11215o0.class, new C11158l0(5, EnumC11196n0.zza))));

    /* JADX INFO: renamed from: g */
    public static final C10368c f43865g = new C10368c("thirdQuartileMs", AbstractC8471a.m17559t(AbstractC10177l0.m19448n(InterfaceC11215o0.class, new C11158l0(6, EnumC11196n0.zza))));

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        C11169lb c11169lb = (C11169lb) obj;
        InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
        interfaceC10370e.mo19399a(f43860b, c11169lb.f43996a);
        interfaceC10370e.mo19399a(f43861c, c11169lb.f43997b);
        interfaceC10370e.mo19399a(f43862d, c11169lb.f43998c);
        interfaceC10370e.mo19399a(f43863e, c11169lb.f43999d);
        interfaceC10370e.mo19399a(f43864f, c11169lb.f44000e);
        interfaceC10370e.mo19399a(f43865g, c11169lb.f44001f);
    }
}
