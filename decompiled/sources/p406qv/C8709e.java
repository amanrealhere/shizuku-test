package p406qv;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import p038bx.AbstractC1226e;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p490ux.InterfaceC10478a;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: qv.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C8709e implements InterfaceC10478a {

    /* JADX INFO: renamed from: a */
    public static final C8709e f36552a = new C8709e();

    /* JADX INFO: renamed from: a */
    public static InterfaceC9196f m17866a(InterfaceC9196f interfaceC9196f) {
        C10471d c10471dM21572g = AbstractC12138e.m21572g(interfaceC9196f);
        String str = C8708d.f36538a;
        C10470c c10470c = (C10470c) C8708d.f36548k.get(c10471dM21572g);
        if (c10470c != null) {
            InterfaceC9196f interfaceC9196fM17089j = AbstractC1226e.m2944e(interfaceC9196f).m17089j(c10470c);
            AbstractC6405j.m14277e(interfaceC9196fM17089j, "getBuiltInClassByFqName(...)");
            return interfaceC9196fM17089j;
        }
        throw new IllegalArgumentException("Given class " + interfaceC9196f + " is not a read-only collection");
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC9196f m17867b(C10470c c10470c, AbstractC8039i builtIns) {
        AbstractC6405j.m14278f(builtIns, "builtIns");
        String str = C8708d.f36538a;
        C10469b c10469b = (C10469b) C8708d.f36545h.get(c10470c.f41884a);
        if (c10469b != null) {
            return builtIns.m17089j(c10469b.m19754a());
        }
        return null;
    }

    @Override // p490ux.InterfaceC10478a
    /* JADX INFO: renamed from: f */
    public Iterable mo2936f(Object obj) {
        KProperty[] kPropertyArr = C8720p.f36572h;
        return ((InterfaceC9190d) obj).mo16224a().mo16242k();
    }
}
