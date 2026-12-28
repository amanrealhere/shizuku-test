package p370p8;

import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import p476uc.C10368c;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;

/* JADX INFO: renamed from: p8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8187b implements InterfaceC10369d {

    /* JADX INFO: renamed from: a */
    public static final C8187b f34566a = new C8187b();

    /* JADX INFO: renamed from: b */
    public static final C10368c f34567b = C10368c.m19627c("sdkVersion");

    /* JADX INFO: renamed from: c */
    public static final C10368c f34568c = C10368c.m19627c("model");

    /* JADX INFO: renamed from: d */
    public static final C10368c f34569d = C10368c.m19627c("hardware");

    /* JADX INFO: renamed from: e */
    public static final C10368c f34570e = C10368c.m19627c("device");

    /* JADX INFO: renamed from: f */
    public static final C10368c f34571f = C10368c.m19627c("product");

    /* JADX INFO: renamed from: g */
    public static final C10368c f34572g = C10368c.m19627c("osBuild");

    /* JADX INFO: renamed from: h */
    public static final C10368c f34573h = C10368c.m19627c(EternalContract.EXTRA_MANUFACTURER);

    /* JADX INFO: renamed from: i */
    public static final C10368c f34574i = C10368c.m19627c("fingerprint");

    /* JADX INFO: renamed from: j */
    public static final C10368c f34575j = C10368c.m19627c("locale");

    /* JADX INFO: renamed from: k */
    public static final C10368c f34576k = C10368c.m19627c(TextConst.KEY_PARAM_COUNTRY);

    /* JADX INFO: renamed from: l */
    public static final C10368c f34577l = C10368c.m19627c("mccMnc");

    /* JADX INFO: renamed from: m */
    public static final C10368c f34578m = C10368c.m19627c("applicationBuild");

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        InterfaceC10370e interfaceC10370e = (InterfaceC10370e) obj2;
        C8193h c8193h = (C8193h) ((AbstractC8186a) obj);
        interfaceC10370e.mo19399a(f34567b, c8193h.f34603a);
        interfaceC10370e.mo19399a(f34568c, c8193h.f34604b);
        interfaceC10370e.mo19399a(f34569d, c8193h.f34605c);
        interfaceC10370e.mo19399a(f34570e, c8193h.f34606d);
        interfaceC10370e.mo19399a(f34571f, c8193h.f34607e);
        interfaceC10370e.mo19399a(f34572g, c8193h.f34608f);
        interfaceC10370e.mo19399a(f34573h, c8193h.f34609g);
        interfaceC10370e.mo19399a(f34574i, c8193h.f34610h);
        interfaceC10370e.mo19399a(f34575j, c8193h.f34611i);
        interfaceC10370e.mo19399a(f34576k, c8193h.f34612j);
        interfaceC10370e.mo19399a(f34577l, c8193h.f34613k);
        interfaceC10370e.mo19399a(f34578m, c8193h.f34614l);
    }
}
