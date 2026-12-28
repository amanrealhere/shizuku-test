package p038bx;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mx.AbstractC7399g;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9210l0;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9212m0;
import p488uv.AbstractC10426b0;
import p488uv.AbstractC10434f0;
import p488uv.C10458r0;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p534wx.AbstractC11564l;
import p534wx.C11559g;
import p534wx.C11566n;
import p534wx.InterfaceC11562j;
import p565xw.AbstractC12138e;
import sv.InterfaceC9536b;

/* JADX INFO: renamed from: bx.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1226e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f5141a = 0;

    static {
        C10473f.m19773e("value");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m2940a(C10458r0 c10458r0) {
        Boolean boolM19787h = AbstractC10488k.m19787h(AbstractC7333p.m15779i(c10458r0), C1222a.f5133b, C1224c.f5137a);
        AbstractC6405j.m14277e(boolM19787h, "ifAny(...)");
        return boolM19787h.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC9190d m2941b(InterfaceC9190d interfaceC9190d, Function1 function1) {
        AbstractC6405j.m14278f(interfaceC9190d, "<this>");
        return (InterfaceC9190d) AbstractC10488k.m19785f(AbstractC7333p.m15779i(interfaceC9190d), new C1222a(1), new C1225d(new C6415t(), function1));
    }

    /* JADX INFO: renamed from: c */
    public static final C10470c m2942c(InterfaceC9211m interfaceC9211m) {
        AbstractC6405j.m14278f(interfaceC9211m, "<this>");
        C10471d c10471dM2947h = m2947h(interfaceC9211m);
        if (!c10471dM2947h.m19766d()) {
            c10471dM2947h = null;
        }
        if (c10471dM2947h != null) {
            return c10471dM2947h.m19770i();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC9196f m2943d(InterfaceC9536b interfaceC9536b) {
        AbstractC6405j.m14278f(interfaceC9536b, "<this>");
        InterfaceC9203i interfaceC9203iMo13435f = interfaceC9536b.getType().mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f instanceof InterfaceC9196f) {
            return (InterfaceC9196f) interfaceC9203iMo13435f;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC8039i m2944e(InterfaceC9209l interfaceC9209l) {
        AbstractC6405j.m14278f(interfaceC9209l, "<this>");
        return m2949j(interfaceC9209l).mo16225e();
    }

    /* JADX INFO: renamed from: f */
    public static final C10469b m2945f(InterfaceC9203i interfaceC9203i) {
        InterfaceC9209l interfaceC9209lMo14041j;
        C10469b c10469bM2945f;
        if (interfaceC9203i == null || (interfaceC9209lMo14041j = interfaceC9203i.mo14041j()) == null) {
            return null;
        }
        if (interfaceC9209lMo14041j instanceof InterfaceC9197f0) {
            C10470c c10470c = ((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209lMo14041j)).f41696f;
            C10473f name = interfaceC9203i.getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            return new C10469b(c10470c, name);
        }
        if (!(interfaceC9209lMo14041j instanceof InterfaceC9205j) || (c10469bM2945f = m2945f((InterfaceC9203i) interfaceC9209lMo14041j)) == null) {
            return null;
        }
        C10473f name2 = interfaceC9203i.getName();
        AbstractC6405j.m14277e(name2, "getName(...)");
        return c10469bM2945f.m19756d(name2);
    }

    /* JADX INFO: renamed from: g */
    public static final C10470c m2946g(InterfaceC9209l interfaceC9209l) {
        AbstractC6405j.m14278f(interfaceC9209l, "<this>");
        C10470c c10470cM21573h = AbstractC12138e.m21573h(interfaceC9209l);
        return c10470cM21573h != null ? c10470cM21573h : AbstractC12138e.m21572g(interfaceC9209l.mo14041j()).m19763a(interfaceC9209l.getName()).m19770i();
    }

    /* JADX INFO: renamed from: h */
    public static final C10471d m2947h(InterfaceC9209l interfaceC9209l) {
        AbstractC6405j.m14278f(interfaceC9209l, "<this>");
        C10471d c10471dM21572g = AbstractC12138e.m21572g(interfaceC9209l);
        AbstractC6405j.m14277e(c10471dM21572g, "getFqName(...)");
        return c10471dM21572g;
    }

    /* JADX INFO: renamed from: i */
    public static final void m2948i(InterfaceC9182a0 interfaceC9182a0) {
        AbstractC6405j.m14278f(interfaceC9182a0, "<this>");
        if (interfaceC9182a0.mo16222T(AbstractC7399g.f31019a) != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC9182a0 m2949j(InterfaceC9209l interfaceC9209l) {
        AbstractC6405j.m14278f(interfaceC9209l, "<this>");
        InterfaceC9182a0 interfaceC9182a0M21569d = AbstractC12138e.m21569d(interfaceC9209l);
        AbstractC6405j.m14277e(interfaceC9182a0M21569d, "getContainingModule(...)");
        return interfaceC9182a0M21569d;
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC9190d m2950k(InterfaceC9190d interfaceC9190d) {
        AbstractC6405j.m14278f(interfaceC9190d, "<this>");
        if (!(interfaceC9190d instanceof InterfaceC9210l0)) {
            return interfaceC9190d;
        }
        InterfaceC9212m0 interfaceC9212m0M19686Z0 = ((AbstractC10434f0) ((InterfaceC9210l0) interfaceC9190d)).m19686Z0();
        AbstractC6405j.m14277e(interfaceC9212m0M19686Z0, "getCorrespondingProperty(...)");
        return interfaceC9212m0M19686Z0;
    }

    /* JADX INFO: renamed from: l */
    public static final C11559g m2951l(InterfaceC9190d interfaceC9190d) {
        AbstractC6405j.m14278f(interfaceC9190d, "<this>");
        InterfaceC11562j interfaceC11562jM15687d = AbstractC7329l.m15687d(new InterfaceC9190d[]{interfaceC9190d});
        Collection collectionMo16242k = interfaceC9190d.mo16242k();
        AbstractC6405j.m14277e(collectionMo16242k, "getOverriddenDescriptors(...)");
        return AbstractC11564l.m20813f(AbstractC7329l.m15687d(new InterfaceC11562j[]{interfaceC11562jM15687d, new C11559g(AbstractC7332o.m15765x(collectionMo16242k), new C1223b(1), C11566n.f44681a)}));
    }
}
