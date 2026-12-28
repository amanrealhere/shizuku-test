package p329nx;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.C7339v;
import p295lx.InterfaceC7001m0;
import p432rv.InterfaceC9209l;
import p489uw.C10473f;

/* JADX INFO: renamed from: nx.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C7694l {

    /* JADX INFO: renamed from: a */
    public static final C7694l f32170a = new C7694l();

    /* JADX INFO: renamed from: b */
    public static final C7687e f32171b = C7687e.f32154a;

    /* JADX INFO: renamed from: c */
    public static final C7683a f32172c = new C7683a(C10473f.m19775g(String.format(EnumC7684b.ERROR_CLASS.m16216a(), Arrays.copyOf(new Object[]{"unknown class"}, 1))));

    /* JADX INFO: renamed from: d */
    public static final C7691i f32173d = m16251c(EnumC7693k.CYCLIC_SUPERTYPES, new String[0]);

    /* JADX INFO: renamed from: e */
    public static final C7691i f32174e = m16251c(EnumC7693k.ERROR_PROPERTY_TYPE, new String[0]);

    /* JADX INFO: renamed from: f */
    public static final Set f32175f = AbstractC7325h0.m15659g(new C7688f());

    /* JADX INFO: renamed from: a */
    public static final C7689g m16249a(EnumC7690h kind, boolean z9, String... formatParams) {
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(formatParams, "formatParams");
        if (!z9) {
            return new C7689g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        }
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        AbstractC6405j.m14278f(formatParams2, "formatParams");
        return new C7695m(kind, (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    /* JADX INFO: renamed from: b */
    public static final C7689g m16250b(EnumC7690h kind, String... strArr) {
        AbstractC6405j.m14278f(kind, "kind");
        return m16249a(kind, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX INFO: renamed from: c */
    public static final C7691i m16251c(EnumC7693k kind, String... strArr) {
        AbstractC6405j.m14278f(kind, "kind");
        String[] formatParams = (String[]) Arrays.copyOf(strArr, strArr.length);
        AbstractC6405j.m14278f(formatParams, "formatParams");
        return m16253e(kind, C7339v.f30921a, m16252d(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: d */
    public static C7692j m16252d(EnumC7693k kind, String... formatParams) {
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(formatParams, "formatParams");
        return new C7692j(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: e */
    public static C7691i m16253e(EnumC7693k kind, List list, InterfaceC7001m0 interfaceC7001m0, String... formatParams) {
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(formatParams, "formatParams");
        return new C7691i(interfaceC7001m0, m16250b(EnumC7690h.ERROR_TYPE_SCOPE, interfaceC7001m0.toString()), kind, list, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m16254f(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l != null) {
            return (interfaceC9209l instanceof C7683a) || (interfaceC9209l.mo14041j() instanceof C7683a) || interfaceC9209l == f32171b;
        }
        return false;
    }
}
