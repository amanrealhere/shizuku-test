package p329nx;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.C7339v;
import mu.C7341x;
import p129ew.C4328o;
import p130ex.C4345f;
import p130ex.InterfaceC4354o;
import p432rv.AbstractC9217p;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9216o0;
import p489uw.C10473f;
import p622zv.InterfaceC13185a;
import q00.AbstractC8471a;
import sv.C9541g;

/* JADX INFO: renamed from: nx.g */
/* JADX INFO: loaded from: classes2.dex */
public class C7689g implements InterfaceC4354o {

    /* JADX INFO: renamed from: b */
    public final String f32159b;

    public C7689g(EnumC7690h kind, String... formatParams) {
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(formatParams, "formatParams");
        String strM16246a = kind.m16246a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f32159b = String.format(strM16246a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: a */
    public Set mo11794a() {
        return C7341x.f30923a;
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: b */
    public Collection mo11795b(C4345f kindFilter, Function1 function1) {
        AbstractC6405j.m14278f(kindFilter, "kindFilter");
        return C7339v.f30921a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: d */
    public Set mo11797d() {
        return C7341x.f30923a;
    }

    @Override // p130ex.InterfaceC4356q
    /* JADX INFO: renamed from: e */
    public InterfaceC9203i mo11798e(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        return new C7683a(C10473f.m19775g(String.format(EnumC7684b.ERROR_CLASS.m16216a(), Arrays.copyOf(new Object[]{name}, 1))));
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: g */
    public Set mo11800g() {
        return C7341x.f30923a;
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set mo11799f(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        C7683a containingDeclaration = C7694l.f32172c;
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        C7685c c7685c = new C7685c(containingDeclaration, null, C9541g.f39176a, C10473f.m19775g(EnumC7684b.ERROR_FUNCTION.m16216a()), EnumC9187c.DECLARATION, InterfaceC9216o0.f38079L0);
        C7691i c7691iM16251c = C7694l.m16251c(EnumC7693k.RETURN_TYPE_FOR_FUNCTION, new String[0]);
        EnumC9237z enumC9237z = EnumC9237z.OPEN;
        C4328o c4328o = AbstractC9217p.f38084e;
        C7339v c7339v = C7339v.f30921a;
        c7685c.mo19716e1(null, null, c7339v, c7339v, c7339v, c7691iM16251c, enumC9237z, c4328o);
        return AbstractC7325h0.m15659g(c7685c);
    }

    @Override // p130ex.InterfaceC4354o
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set mo11796c(C10473f name, InterfaceC13185a location) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(location, "location");
        C7694l c7694l = C7694l.f32170a;
        return C7694l.f32175f;
    }

    public String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("ErrorScope{"), this.f32159b, '}');
    }
}
