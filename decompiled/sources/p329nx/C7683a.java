package p329nx;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.C7339v;
import mx.C7398f;
import p130ex.InterfaceC4354o;
import p271kx.C6442b;
import p271kx.C6452l;
import p295lx.AbstractC7013s0;
import p295lx.C7021w0;
import p432rv.AbstractC9217p;
import p432rv.EnumC9187c;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9216o0;
import p488uv.C10439i;
import p488uv.C10443k;
import p489uw.C10473f;
import sv.C9541g;

/* JADX INFO: renamed from: nx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7683a extends C10443k {
    /* JADX WARN: Illegal instructions before constructor call */
    public C7683a(C10473f c10473f) {
        C7694l c7694l = C7694l.f32170a;
        C7687e c7687e = C7694l.f32171b;
        EnumC9237z enumC9237z = EnumC9237z.OPEN;
        EnumC9199g enumC9199g = EnumC9199g.CLASS;
        C6442b c6442b = C6452l.f28237e;
        List list = C7339v.f30921a;
        super(c7687e, c10473f, enumC9237z, enumC9199g, list, c6442b);
        C10439i c10439i = new C10439i(this, null, C9541g.f39176a, true, EnumC9187c.DECLARATION, InterfaceC9216o0.f38079L0);
        c10439i.m19702n1(list, AbstractC9217p.f38084e);
        EnumC7690h enumC7690h = EnumC7690h.SCOPE_FOR_ERROR_CLASS;
        String str = c10439i.getName().f41892a;
        AbstractC6405j.m14277e(str, "toString(...)");
        C7689g c7689gM16250b = C7694l.m16250b(enumC7690h, str, "");
        EnumC7693k enumC7693k = EnumC7693k.ERROR_CLASS;
        c10439i.f41827H = new C7691i(C7694l.m16252d(enumC7693k, new String[0]), c7689gM16250b, enumC7693k, list, false, new String[0]);
        m19713R(c7689gM16250b, AbstractC7325h0.m15659g(c10439i), c10439i);
    }

    @Override // p488uv.AbstractC10425b
    /* JADX INFO: renamed from: P */
    public final InterfaceC9196f mo14054d(C7021w0 substitutor) {
        AbstractC6405j.m14278f(substitutor, "substitutor");
        return this;
    }

    @Override // p488uv.AbstractC10425b, p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: d */
    public final InterfaceC9211m mo14054d(C7021w0 substitutor) {
        AbstractC6405j.m14278f(substitutor, "substitutor");
        return this;
    }

    @Override // p488uv.AbstractC10425b, p488uv.AbstractC10466y
    /* JADX INFO: renamed from: l */
    public final InterfaceC4354o mo16215l(AbstractC7013s0 abstractC7013s0, C7398f c7398f) {
        EnumC7690h enumC7690h = EnumC7690h.SCOPE_FOR_ERROR_CLASS;
        String str = getName().f41892a;
        AbstractC6405j.m14277e(str, "toString(...)");
        return C7694l.m16250b(enumC7690h, str, abstractC7013s0.toString());
    }

    @Override // p488uv.C10443k
    public final String toString() {
        String strM19776b = getName().m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        return strM19776b;
    }
}
