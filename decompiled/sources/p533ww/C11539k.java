package p533ww;

import androidx.fragment.app.C0436e0;
import androidx.room.C0656l;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import lu.C6866o;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p271kx.C6449i;
import p271kx.EnumC6451k;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6973a;
import p295lx.C7000m;
import p295lx.C7020w;
import p295lx.C7026z;
import p295lx.InterfaceC7001m0;
import p306m8.C7238b;
import p329nx.C7691i;
import p329nx.C7692j;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p359ow.C8056e;
import p432rv.AbstractC9217p;
import p432rv.AbstractC9231w;
import p432rv.C9194e0;
import p432rv.EnumC9187c;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9206j0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9224s0;
import p432rv.InterfaceC9230v0;
import p432rv.InterfaceC9233x;
import p474u9.AbstractC10177l0;
import p488uv.C10439i;
import p488uv.C10440i0;
import p488uv.C10442j0;
import p488uv.C10454p0;
import p488uv.C10457r;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10471d;
import p489uw.C10473f;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11723f9;
import p545x9.AbstractC11738h0;
import p565xw.AbstractC12138e;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12524md;
import p578y9.AbstractC12559oc;
import p578y9.AbstractC12577pc;
import sv.EnumC9538d;
import sv.InterfaceC9535a;
import sv.InterfaceC9536b;
import zw.AbstractC13195g;
import zw.AbstractC13208t;
import zw.C13188a;
import zw.C13190b;
import zw.C13194f;
import zw.C13206r;
import zw.C13207s;
import zw.C13209u;

/* JADX INFO: renamed from: ww.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C11539k implements InterfaceC11542n {

    /* JADX INFO: renamed from: c */
    public static final C11539k f44595c;

    /* JADX INFO: renamed from: d */
    public static final C11539k f44596d;

    /* JADX INFO: renamed from: e */
    public static final C11539k f44597e;

    /* JADX INFO: renamed from: a */
    public final C11544p f44598a;

    /* JADX INFO: renamed from: b */
    public final C6866o f44599b = AbstractC11248pe.m20529b(new C10454p0(1, this));

    static {
        AbstractC12559oc.m22081a(C11532d.f44576b);
        AbstractC12559oc.m22081a(C11532d.f44578d);
        AbstractC12559oc.m22081a(C11532d.f44579e);
        AbstractC12559oc.m22081a(C11532d.f44580f);
        AbstractC12559oc.m22081a(C11532d.f44583s);
        AbstractC12559oc.m22081a(C11532d.f44568H);
        f44595c = AbstractC12559oc.m22081a(C11532d.f44569L);
        AbstractC12559oc.m22081a(C11532d.f44570M);
        f44596d = AbstractC12559oc.m22081a(C11532d.f44571Q);
        f44597e = AbstractC12559oc.m22081a(C11532d.f44573X);
        AbstractC12559oc.m22081a(C11532d.f44577c);
    }

    public C11539k(C11544p c11544p) {
        this.f44598a = c11544p;
    }

    /* JADX INFO: renamed from: W */
    public static void m20739W(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m20740i0(AbstractC7022x abstractC7022x) {
        if (!AbstractC11738h0.m21046h(abstractC7022x)) {
            return false;
        }
        List listMo15166R = abstractC7022x.mo15166R();
        if (listMo15166R != null && listMo15166R.isEmpty()) {
            return true;
        }
        Iterator it = listMo15166R.iterator();
        while (it.hasNext()) {
            if (((AbstractC7007p0) it.next()).mo15191c()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static final void m20741n(C11539k c11539k, InterfaceC9212m0 interfaceC9212m0, StringBuilder sb2) {
        boolean zM20793r = c11539k.m20793r();
        C11544p c11544p = c11539k.f44598a;
        if (!zM20793r) {
            C11543o c11543o = c11544p.f44633g;
            KProperty[] kPropertyArr = C11544p.f44602Y;
            if (!((Boolean) c11543o.mo11628g(c11544p, kPropertyArr[5])).booleanValue()) {
                List listMo16240h0 = interfaceC9212m0.mo16240h0();
                AbstractC6405j.m14277e(listMo16240h0, "getContextReceiverParameters(...)");
                c11539k.m20746C(sb2, listMo16240h0);
                if (c11539k.m20792q().contains(EnumC11541m.ANNOTATIONS)) {
                    c11539k.m20799y(sb2, interfaceC9212m0, null);
                    C10457r c10457rMo16239g0 = interfaceC9212m0.mo16239g0();
                    if (c10457rMo16239g0 != null) {
                        c11539k.m20799y(sb2, c10457rMo16239g0, EnumC9538d.FIELD);
                    }
                    C10457r c10457rMo16237d0 = interfaceC9212m0.mo16237d0();
                    if (c10457rMo16237d0 != null) {
                        c11539k.m20799y(sb2, c10457rMo16237d0, EnumC9538d.PROPERTY_DELEGATE_FIELD);
                    }
                    if (((EnumC11549u) c11544p.f44610H.mo11628g(c11544p, kPropertyArr[32])) == EnumC11549u.NONE) {
                        C10440i0 c10440i0Mo16233b = interfaceC9212m0.mo16233b();
                        if (c10440i0Mo16233b != null) {
                            c11539k.m20799y(sb2, c10440i0Mo16233b, EnumC9538d.PROPERTY_GETTER);
                        }
                        C10442j0 c10442j0Mo16235c = interfaceC9212m0.mo16235c();
                        if (c10442j0Mo16235c != null) {
                            c11539k.m20799y(sb2, c10442j0Mo16235c, EnumC9538d.PROPERTY_SETTER);
                            List listMo16231Q = c10442j0Mo16235c.mo16231Q();
                            AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                            C10458r0 c10458r0 = (C10458r0) AbstractC7332o.m15749k0(listMo16231Q);
                            AbstractC6405j.m14275c(c10458r0);
                            c11539k.m20799y(sb2, c10458r0, EnumC9538d.SETTER_PARAMETER);
                        }
                    }
                }
                C4328o visibility = interfaceC9212m0.getVisibility();
                AbstractC6405j.m14277e(visibility, "getVisibility(...)");
                c11539k.m20782g0(visibility, sb2);
                c11539k.m20757N(sb2, c11539k.m20792q().contains(EnumC11541m.CONST) && interfaceC9212m0.mo12656u(), "const");
                c11539k.m20754K(interfaceC9212m0, sb2);
                c11539k.m20756M(interfaceC9212m0, sb2);
                c11539k.m20762S(interfaceC9212m0, sb2);
                c11539k.m20757N(sb2, c11539k.m20792q().contains(EnumC11541m.LATEINIT) && interfaceC9212m0.mo16241j0(), "lateinit");
                c11539k.m20753J(interfaceC9212m0, sb2);
            }
            c11539k.m20776d0(interfaceC9212m0, sb2, false);
            List typeParameters = interfaceC9212m0.getTypeParameters();
            AbstractC6405j.m14277e(typeParameters, "getTypeParameters(...)");
            c11539k.m20774c0(sb2, typeParameters, true);
            c11539k.m20764U(interfaceC9212m0, sb2);
        }
        c11539k.m20759P(interfaceC9212m0, sb2, true);
        sb2.append(": ");
        AbstractC7022x type = interfaceC9212m0.getType();
        AbstractC6405j.m14277e(type, "getType(...)");
        sb2.append(c11539k.m20766X(type));
        c11539k.m20765V(interfaceC9212m0, sb2);
        c11539k.m20751H(interfaceC9212m0, sb2);
        List typeParameters2 = interfaceC9212m0.getTypeParameters();
        AbstractC6405j.m14277e(typeParameters2, "getTypeParameters(...)");
        c11539k.m20784h0(sb2, typeParameters2);
    }

    /* JADX INFO: renamed from: v */
    public static EnumC9237z m20742v(InterfaceC9233x interfaceC9233x) {
        if (interfaceC9233x instanceof InterfaceC9196f) {
            return ((InterfaceC9196f) interfaceC9233x).mo13444f() == EnumC9199g.INTERFACE ? EnumC9237z.ABSTRACT : EnumC9237z.FINAL;
        }
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9233x.mo14041j();
        InterfaceC9196f interfaceC9196f = interfaceC9209lMo14041j instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209lMo14041j : null;
        if (interfaceC9196f != null && (interfaceC9233x instanceof InterfaceC9190d)) {
            InterfaceC9190d interfaceC9190d = (InterfaceC9190d) interfaceC9233x;
            Collection collectionMo16242k = interfaceC9190d.mo16242k();
            AbstractC6405j.m14277e(collectionMo16242k, "getOverriddenDescriptors(...)");
            if (!collectionMo16242k.isEmpty() && interfaceC9196f.mo13445g() != EnumC9237z.FINAL) {
                return EnumC9237z.OPEN;
            }
            if (interfaceC9196f.mo13444f() != EnumC9199g.INTERFACE || AbstractC6405j.m14274b(interfaceC9190d.getVisibility(), AbstractC9217p.f38080a)) {
                return EnumC9237z.FINAL;
            }
            EnumC9237z enumC9237zMo13445g = interfaceC9190d.mo13445g();
            EnumC9237z enumC9237z = EnumC9237z.ABSTRACT;
            return enumC9237zMo13445g == enumC9237z ? enumC9237z : EnumC9237z.OPEN;
        }
        return EnumC9237z.FINAL;
    }

    /* JADX INFO: renamed from: A */
    public final void m20744A(InterfaceC9205j interfaceC9205j, StringBuilder sb2) {
        List listMo13448p = interfaceC9205j.mo13448p();
        AbstractC6405j.m14277e(listMo13448p, "getDeclaredTypeParameters(...)");
        List parameters = interfaceC9205j.mo13451s().getParameters();
        AbstractC6405j.m14277e(parameters, "getParameters(...)");
        if (m20796u() && interfaceC9205j.mo13440F() && parameters.size() > listMo13448p.size()) {
            sb2.append(" /*captured type parameters: ");
            m20772b0(sb2, parameters.subList(listMo13448p.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    /* JADX INFO: renamed from: B */
    public final String m20745B(AbstractC13195g abstractC13195g) {
        C11544p c11544p = this.f44598a;
        Function1 function1 = (Function1) c11544p.f44648v.mo11628g(c11544p, C11544p.f44602Y[20]);
        if (function1 != null) {
            return (String) function1.invoke(abstractC13195g);
        }
        if (abstractC13195g instanceof C13190b) {
            Iterable iterable = (Iterable) ((C13190b) abstractC13195g).f48430a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strM20745B = m20745B((AbstractC13195g) it.next());
                if (strM20745B != null) {
                    arrayList.add(strM20745B);
                }
            }
            return AbstractC7332o.m15727O(arrayList, ArcCommonLog.TAG_COMMA, "{", ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, null, 56);
        }
        if (abstractC13195g instanceof C13188a) {
            return AbstractC12165o.m21655J(m20798x((InterfaceC9536b) ((C13188a) abstractC13195g).f48430a, null), Log.TAG_SEPARATOR);
        }
        if (!(abstractC13195g instanceof C13209u)) {
            return abstractC13195g.toString();
        }
        AbstractC13208t abstractC13208t = (AbstractC13208t) ((C13209u) abstractC13195g).f48430a;
        if (abstractC13208t instanceof C13206r) {
            return ((C13206r) abstractC13208t).f48438a + "::class";
        }
        if (!(abstractC13208t instanceof C13207s)) {
            throw new C0436e0(7);
        }
        C13194f c13194f = ((C13207s) abstractC13208t).f48439a;
        String strM155g = c13194f.f48428a.m19754a().f41884a.f41887a;
        int i11 = c13194f.f48429b;
        for (int i12 = 0; i12 < i11; i12++) {
            strM155g = AbstractC0073a.m155g('>', "kotlin.Array<", strM155g);
        }
        return AbstractC10177l0.m19441g(strM155g, "::class");
    }

    /* JADX INFO: renamed from: C */
    public final void m20746C(StringBuilder sb2, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            C10462u c10462u = (C10462u) it.next();
            m20799y(sb2, c10462u, EnumC9538d.RECEIVER);
            AbstractC7022x type = c10462u.getType();
            AbstractC6405j.m14277e(type, "getType(...)");
            sb2.append(m20750G(type));
            if (i11 == AbstractC7333p.m15778h(list)) {
                sb2.append(") ");
            } else {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m20747D(StringBuilder sb2, AbstractC6977b0 abstractC6977b0) {
        m20799y(sb2, abstractC6977b0, null);
        if (AbstractC6979c.m15149k(abstractC6977b0)) {
            boolean z9 = abstractC6977b0 instanceof C7691i;
            C11544p c11544p = this.f44598a;
            if (z9 && ((C7691i) abstractC6977b0).f32163d.m16248b() && ((Boolean) c11544p.f44624V.mo11628g(c11544p, C11544p.f44602Y[47])).booleanValue()) {
                C7694l c7694l = C7694l.f32170a;
                if (z9) {
                    ((C7691i) abstractC6977b0).f32163d.m16248b();
                }
                InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC6977b0.mo15168i0();
                AbstractC6405j.m14276d(interfaceC7001m0Mo15168i0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(m20748E(((C7692j) interfaceC7001m0Mo15168i0).f32168b[0]));
            } else {
                if (!z9 || ((Boolean) c11544p.f44626X.mo11628g(c11544p, C11544p.f44602Y[49])).booleanValue()) {
                    sb2.append(abstractC6977b0.mo15168i0().toString());
                } else {
                    sb2.append(((C7691i) abstractC6977b0).f32160H);
                }
                sb2.append(m20767Y(abstractC6977b0.mo15166R()));
            }
        } else {
            InterfaceC7001m0 interfaceC7001m0Mo15168i1 = abstractC6977b0.mo15168i0();
            InterfaceC9203i interfaceC9203iMo13435f = abstractC6977b0.mo15168i0().mo13435f();
            C7238b c7238bM18474a = AbstractC9231w.m18474a(abstractC6977b0, interfaceC9203iMo13435f instanceof InterfaceC9205j ? (InterfaceC9205j) interfaceC9203iMo13435f : null, 0);
            if (c7238bM18474a == null) {
                sb2.append(m20768Z(interfaceC7001m0Mo15168i1));
                sb2.append(m20767Y(abstractC6977b0.mo15166R()));
            } else {
                m20763T(sb2, c7238bM18474a);
            }
        }
        if (abstractC6977b0.mo15124k0()) {
            sb2.append("?");
        }
        if (abstractC6977b0 instanceof C7000m) {
            sb2.append(" & Any");
        }
    }

    /* JADX INFO: renamed from: E */
    public final String m20748E(String str) {
        int i11 = AbstractC11538j.f44593a[m20794s().ordinal()];
        if (i11 == 1) {
            return str;
        }
        if (i11 == 2) {
            return AbstractC2834b.m8493j("<font color=red><b>", str, "</b></font>");
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: F */
    public final String m20749F(String lowerRendered, String upperRendered, AbstractC8039i abstractC8039i) {
        AbstractC6405j.m14278f(lowerRendered, "lowerRendered");
        AbstractC6405j.m14278f(upperRendered, "upperRendered");
        if (AbstractC12577pc.m22097e(lowerRendered, upperRendered)) {
            return AbstractC12172v.m21694o(upperRendered, "(", false) ? AbstractC2834b.m8493j("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        String strM22094b = AbstractC12577pc.m22094b(lowerRendered, upperRendered, new C11535g(this, abstractC8039i, 0), new C11535g(this, abstractC8039i, 1), new C0656l(1, this, C11539k.class, "escape", "escape(Ljava/lang/String;)Ljava/lang/String;", 0, 19));
        if (strM22094b != null) {
            return strM22094b;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    /* JADX INFO: renamed from: G */
    public final String m20750G(AbstractC7022x abstractC7022x) {
        String strM20766X = m20766X(abstractC7022x);
        return ((!m20740i0(abstractC7022x) || AbstractC7027z0.m15230e(abstractC7022x)) && !(abstractC7022x instanceof C7000m)) ? strM20766X : AbstractC0073a.m155g(')', "(", strM20766X);
    }

    /* JADX INFO: renamed from: H */
    public final void m20751H(InterfaceC9230v0 interfaceC9230v0, StringBuilder sb2) {
        AbstractC13195g abstractC13195gMo16230N;
        String strM20745B;
        C11544p c11544p = this.f44598a;
        if (!((Boolean) c11544p.f44647u.mo11628g(c11544p, C11544p.f44602Y[19])).booleanValue() || (abstractC13195gMo16230N = interfaceC9230v0.mo16230N()) == null || (strM20745B = m20745B(abstractC13195gMo16230N)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(m20790o(strM20745B));
    }

    /* JADX INFO: renamed from: I */
    public final String m20752I(String str) {
        int i11 = AbstractC11538j.f44593a[m20794s().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new C0436e0(7);
            }
            C11544p c11544p = this.f44598a;
            if (!((Boolean) c11544p.f44625W.mo11628g(c11544p, C11544p.f44602Y[48])).booleanValue()) {
                return AbstractC2834b.m8493j("<b>", str, "</b>");
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: J */
    public final void m20753J(InterfaceC9190d interfaceC9190d, StringBuilder sb2) {
        if (m20792q().contains(EnumC11541m.MEMBER_KIND) && m20796u() && interfaceC9190d.mo16238f() != EnumC9187c.DECLARATION) {
            sb2.append("/*");
            sb2.append(AbstractC11723f9.m21017c(interfaceC9190d.mo16238f().name()));
            sb2.append("*/ ");
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m20754K(InterfaceC9233x interfaceC9233x, StringBuilder sb2) {
        m20757N(sb2, interfaceC9233x.isExternal(), "external");
        boolean z9 = false;
        m20757N(sb2, m20792q().contains(EnumC11541m.EXPECT) && interfaceC9233x.mo13439D(), "expect");
        if (m20792q().contains(EnumC11541m.ACTUAL) && interfaceC9233x.mo13455x0()) {
            z9 = true;
        }
        m20757N(sb2, z9, "actual");
    }

    /* JADX INFO: renamed from: L */
    public final void m20755L(EnumC9237z enumC9237z, StringBuilder sb2, EnumC9237z enumC9237z2) {
        C11544p c11544p = this.f44598a;
        if (((Boolean) c11544p.f44642p.mo11628g(c11544p, C11544p.f44602Y[14])).booleanValue() || enumC9237z != enumC9237z2) {
            m20757N(sb2, m20792q().contains(EnumC11541m.MODALITY), AbstractC11723f9.m21017c(enumC9237z.name()));
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m20756M(InterfaceC9190d interfaceC9190d, StringBuilder sb2) {
        if (AbstractC12138e.m21583r(interfaceC9190d) && interfaceC9190d.mo13445g() == EnumC9237z.FINAL) {
            return;
        }
        C11544p c11544p = this.f44598a;
        if (((EnumC11547s) c11544p.f44604B.mo11628g(c11544p, C11544p.f44602Y[26])) == EnumC11547s.RENDER_OVERRIDE && interfaceC9190d.mo13445g() == EnumC9237z.OPEN && !interfaceC9190d.mo16242k().isEmpty()) {
            return;
        }
        EnumC9237z enumC9237zMo13445g = interfaceC9190d.mo13445g();
        AbstractC6405j.m14277e(enumC9237zMo13445g, "getModality(...)");
        m20755L(enumC9237zMo13445g, sb2, m20742v(interfaceC9190d));
    }

    /* JADX INFO: renamed from: N */
    public final void m20757N(StringBuilder sb2, boolean z9, String str) {
        if (z9) {
            sb2.append(m20752I(str));
            sb2.append(" ");
        }
    }

    /* JADX INFO: renamed from: O */
    public final String m20758O(C10473f c10473f, boolean z9) {
        String strM20790o = m20790o(AbstractC12577pc.m22093a(c10473f));
        C11544p c11544p = this.f44598a;
        return (((Boolean) c11544p.f44625W.mo11628g(c11544p, C11544p.f44602Y[48])).booleanValue() && m20794s() == EnumC11552x.HTML && z9) ? AbstractC2834b.m8493j("<b>", strM20790o, "</b>") : strM20790o;
    }

    /* JADX INFO: renamed from: P */
    public final void m20759P(InterfaceC9209l interfaceC9209l, StringBuilder sb2, boolean z9) {
        C10473f name = interfaceC9209l.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        sb2.append(m20758O(name, z9));
    }

    /* JADX INFO: renamed from: Q */
    public final void m20760Q(StringBuilder sb2, AbstractC7022x abstractC7022x) throws IOException {
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        C6973a c6973a = abstractC6978b1Mo15131s0 instanceof C6973a ? (C6973a) abstractC6978b1Mo15131s0 : null;
        if (c6973a == null) {
            m20761R(sb2, abstractC7022x);
            return;
        }
        AbstractC6977b0 abstractC6977b0 = c6973a.f30048c;
        AbstractC6977b0 abstractC6977b1 = c6973a.f30047b;
        C11544p c11544p = this.f44598a;
        C11543o c11543o = c11544p.f44620R;
        KProperty[] kPropertyArr = C11544p.f44602Y;
        if (((Boolean) c11543o.mo11628g(c11544p, kPropertyArr[42])).booleanValue()) {
            m20761R(sb2, abstractC6977b1);
            if (((Boolean) c11544p.f44621S.mo11628g(c11544p, kPropertyArr[43])).booleanValue()) {
                EnumC11552x enumC11552xM20794s = m20794s();
                EnumC11552x enumC11552x = EnumC11552x.HTML;
                if (enumC11552xM20794s == enumC11552x) {
                    sb2.append("<font color=\"808080\"><i>");
                }
                sb2.append(" /* ");
                sb2.append("from: ");
                m20761R(sb2, abstractC6977b0);
                sb2.append(" */");
                if (m20794s() == enumC11552x) {
                    sb2.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        m20761R(sb2, abstractC6977b0);
        if (((Boolean) c11544p.f44619Q.mo11628g(c11544p, kPropertyArr[41])).booleanValue()) {
            EnumC11552x enumC11552xM20794s2 = m20794s();
            EnumC11552x enumC11552x2 = EnumC11552x.HTML;
            if (enumC11552xM20794s2 == enumC11552x2) {
                sb2.append("<font color=\"808080\"><i>");
            }
            sb2.append(" /* ");
            sb2.append("= ");
            m20761R(sb2, abstractC6977b1);
            sb2.append(" */");
            if (m20794s() == enumC11552x2) {
                sb2.append("</i></font>");
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m20761R(StringBuilder sb2, AbstractC7022x abstractC7022x) throws IOException {
        C10473f c10473fM21041c;
        String strM20790o;
        C11544p c11544p = this.f44598a;
        if ((abstractC7022x instanceof C7026z) && c11544p.m20800n()) {
            C6449i c6449i = ((C7026z) abstractC7022x).f30126d;
            if (c6449i.f28232c == EnumC6451k.NOT_COMPUTED || c6449i.f28232c == EnumC6451k.COMPUTING) {
                sb2.append("<Not computed yet>");
                return;
            }
        }
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) {
            sb2.append(((AbstractC7010r) abstractC6978b1Mo15131s0).mo14018E0(this, this));
            return;
        }
        if (!(abstractC6978b1Mo15131s0 instanceof AbstractC6977b0)) {
            throw new C0436e0(7);
        }
        AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) abstractC6978b1Mo15131s0;
        if (abstractC6977b0.equals(AbstractC7027z0.f30128b) || abstractC6977b0.mo15168i0() == AbstractC7027z0.f30127a.f32161b) {
            sb2.append("???");
            return;
        }
        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC6977b0.mo15168i0();
        if ((interfaceC7001m0Mo15168i0 instanceof C7692j) && ((C7692j) interfaceC7001m0Mo15168i0).f32167a == EnumC7693k.UNINFERRED_TYPE_VARIABLE) {
            if (!((Boolean) c11544p.f44646t.mo11628g(c11544p, C11544p.f44602Y[18])).booleanValue()) {
                sb2.append("???");
                return;
            }
            InterfaceC7001m0 interfaceC7001m0Mo15168i1 = abstractC6977b0.mo15168i0();
            AbstractC6405j.m14276d(interfaceC7001m0Mo15168i1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(m20748E(((C7692j) interfaceC7001m0Mo15168i1).f32168b[0]));
            return;
        }
        if (AbstractC6979c.m15149k(abstractC6977b0)) {
            m20747D(sb2, abstractC6977b0);
            return;
        }
        if (!m20740i0(abstractC6977b0)) {
            m20747D(sb2, abstractC6977b0);
            return;
        }
        int length = sb2.length();
        ((C11539k) this.f44599b.getValue()).m20799y(sb2, abstractC6977b0, null);
        boolean z9 = sb2.length() != length;
        AbstractC7022x abstractC7022xM21044f = AbstractC11738h0.m21044f(abstractC6977b0);
        List listM21042d = AbstractC11738h0.m21042d(abstractC6977b0);
        boolean zM21047i = AbstractC11738h0.m21047i(abstractC6977b0);
        boolean zMo15124k0 = abstractC6977b0.mo15124k0();
        boolean z11 = zMo15124k0 || (z9 && abstractC7022xM21044f != null);
        if (z11) {
            if (zM21047i) {
                sb2.insert(length, '(');
            } else {
                if (z9) {
                    AbstractC12524md.m22042c(AbstractC12165o.m21649D(sb2));
                    if (sb2.charAt(AbstractC12165o.m21676w(sb2) - 1) != ')') {
                        sb2.insert(AbstractC12165o.m21676w(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        m20757N(sb2, zM21047i, "suspend");
        if (!listM21042d.isEmpty()) {
            sb2.append("context(");
            Iterator it = listM21042d.subList(0, AbstractC7333p.m15778h(listM21042d)).iterator();
            while (it.hasNext()) {
                m20760Q(sb2, (AbstractC7022x) it.next());
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            m20760Q(sb2, (AbstractC7022x) AbstractC7332o.m15729Q(listM21042d));
            sb2.append(") ");
        }
        if (abstractC7022xM21044f != null) {
            boolean z12 = (m20740i0(abstractC7022xM21044f) && !abstractC7022xM21044f.mo15124k0()) || AbstractC11738h0.m21047i(abstractC7022xM21044f) || !abstractC7022xM21044f.getAnnotations().isEmpty() || (abstractC7022xM21044f instanceof C7000m);
            if (z12) {
                sb2.append("(");
            }
            m20760Q(sb2, abstractC7022xM21044f);
            if (z12) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!AbstractC11738h0.m21046h(abstractC6977b0) || abstractC6977b0.getAnnotations().mo13019u(AbstractC8046p.f34077p) == null || abstractC6977b0.mo15166R().size() > 1) {
            int i11 = 0;
            for (AbstractC7007p0 typeProjection : AbstractC11738h0.m21045g(abstractC6977b0)) {
                int i12 = i11 + 1;
                if (i11 > 0) {
                    sb2.append(ArcCommonLog.TAG_COMMA);
                }
                if (((Boolean) c11544p.f44623U.mo11628g(c11544p, C11544p.f44602Y[45])).booleanValue()) {
                    AbstractC7022x abstractC7022xMo15190b = typeProjection.mo15190b();
                    AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                    c10473fM21041c = AbstractC11738h0.m21041c(abstractC7022xMo15190b);
                } else {
                    c10473fM21041c = null;
                }
                if (c10473fM21041c != null) {
                    sb2.append(m20758O(c10473fM21041c, false));
                    sb2.append(": ");
                }
                AbstractC6405j.m14278f(typeProjection, "typeProjection");
                StringBuilder sb3 = new StringBuilder();
                AbstractC7332o.m15726N(AbstractC7333p.m15779i(typeProjection), sb3, ArcCommonLog.TAG_COMMA, null, null, new C11536h(this, 0), 60);
                sb2.append(sb3.toString());
                i11 = i12;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        int i13 = AbstractC11538j.f44593a[m20794s().ordinal()];
        if (i13 == 1) {
            strM20790o = m20790o("->");
        } else {
            if (i13 != 2) {
                throw new C0436e0(7);
            }
            strM20790o = "&rarr;";
        }
        sb2.append(strM20790o);
        sb2.append(" ");
        AbstractC11738h0.m21046h(abstractC6977b0);
        AbstractC7022x abstractC7022xMo15190b2 = ((AbstractC7007p0) AbstractC7332o.m15729Q(abstractC6977b0.mo15166R())).mo15190b();
        AbstractC6405j.m14277e(abstractC7022xMo15190b2, "getType(...)");
        m20760Q(sb2, abstractC7022xMo15190b2);
        if (z11) {
            sb2.append(")");
        }
        if (zMo15124k0) {
            sb2.append("?");
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m20762S(InterfaceC9190d interfaceC9190d, StringBuilder sb2) {
        if (m20792q().contains(EnumC11541m.OVERRIDE) && !interfaceC9190d.mo16242k().isEmpty()) {
            C11544p c11544p = this.f44598a;
            if (((EnumC11547s) c11544p.f44604B.mo11628g(c11544p, C11544p.f44602Y[26])) != EnumC11547s.RENDER_OPEN) {
                m20757N(sb2, true, "override");
                if (m20796u()) {
                    sb2.append("/*");
                    sb2.append(interfaceC9190d.mo16242k().size());
                    sb2.append("*/ ");
                }
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m20763T(StringBuilder sb2, C7238b c7238b) {
        C7238b c7238b2 = (C7238b) c7238b.f30699d;
        InterfaceC9205j interfaceC9205j = (InterfaceC9205j) c7238b.f30697b;
        if (c7238b2 != null) {
            m20763T(sb2, c7238b2);
            sb2.append('.');
            C10473f name = interfaceC9205j.getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            sb2.append(m20758O(name, false));
        } else {
            InterfaceC7001m0 interfaceC7001m0Mo13451s = interfaceC9205j.mo13451s();
            AbstractC6405j.m14277e(interfaceC7001m0Mo13451s, "getTypeConstructor(...)");
            sb2.append(m20768Z(interfaceC7001m0Mo13451s));
        }
        sb2.append(m20767Y((List) c7238b.f30698c));
    }

    /* JADX INFO: renamed from: U */
    public final void m20764U(InterfaceC9190d interfaceC9190d, StringBuilder sb2) {
        C10462u c10462uMo16236c0 = interfaceC9190d.mo16236c0();
        if (c10462uMo16236c0 != null) {
            m20799y(sb2, c10462uMo16236c0, EnumC9538d.RECEIVER);
            AbstractC7022x type = c10462uMo16236c0.getType();
            AbstractC6405j.m14277e(type, "getType(...)");
            sb2.append(m20750G(type));
            sb2.append(".");
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m20765V(InterfaceC9190d interfaceC9190d, StringBuilder sb2) {
        C10462u c10462uMo16236c0;
        C11544p c11544p = this.f44598a;
        if (((Boolean) c11544p.f44608F.mo11628g(c11544p, C11544p.f44602Y[30])).booleanValue() && (c10462uMo16236c0 = interfaceC9190d.mo16236c0()) != null) {
            sb2.append(" on ");
            AbstractC7022x type = c10462uMo16236c0.getType();
            AbstractC6405j.m14277e(type, "getType(...)");
            sb2.append(m20766X(type));
        }
    }

    /* JADX INFO: renamed from: X */
    public final String m20766X(AbstractC7022x type) {
        AbstractC6405j.m14278f(type, "type");
        StringBuilder sb2 = new StringBuilder();
        C11544p c11544p = this.f44598a;
        m20760Q(sb2, (AbstractC7022x) ((Function1) c11544p.f44651y.mo11628g(c11544p, C11544p.f44602Y[23])).invoke(type));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: Y */
    public final String m20767Y(List typeArguments) throws IOException {
        AbstractC6405j.m14278f(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m20790o("<"));
        AbstractC7332o.m15726N(typeArguments, sb2, ArcCommonLog.TAG_COMMA, null, null, new C11536h(this, 0), 60);
        sb2.append(m20790o(">"));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: Z */
    public final String m20768Z(InterfaceC7001m0 typeConstructor) {
        AbstractC6405j.m14278f(typeConstructor, "typeConstructor");
        InterfaceC9203i klass = typeConstructor.mo13435f();
        if ((klass instanceof InterfaceC9224s0) || (klass instanceof InterfaceC9196f) || (klass instanceof InterfaceC9222r0)) {
            AbstractC6405j.m14278f(klass, "klass");
            return C7694l.m16254f(klass) ? klass.mo13451s().toString() : m20791p().mo20738a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof C7020w ? ((C7020w) typeConstructor).m15213c(C11532d.f44574Y) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: a */
    public final void mo20769a() {
        this.f44598a.mo20769a();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m20770a0(InterfaceC9224s0 interfaceC9224s0, StringBuilder sb2, boolean z9) {
        if (z9) {
            sb2.append(m20790o("<"));
        }
        if (m20796u()) {
            sb2.append("/*");
            sb2.append(interfaceC9224s0.getIndex());
            sb2.append("*/ ");
        }
        m20757N(sb2, interfaceC9224s0.mo18456B(), "reified");
        String strM15170b = interfaceC9224s0.mo18457G().m15170b();
        boolean z11 = true;
        m20757N(sb2, strM15170b.length() > 0, strM15170b);
        m20799y(sb2, interfaceC9224s0, null);
        m20759P(interfaceC9224s0, sb2, z9);
        int size = interfaceC9224s0.getUpperBounds().size();
        if ((size > 1 && !z9) || size == 1) {
            AbstractC7022x abstractC7022x = (AbstractC7022x) interfaceC9224s0.getUpperBounds().iterator().next();
            if (abstractC7022x == null) {
                AbstractC8039i.m17075a(141);
                throw null;
            }
            if (!AbstractC8039i.m17079x(abstractC7022x) || !abstractC7022x.mo15124k0()) {
                sb2.append(" : ");
                sb2.append(m20766X(abstractC7022x));
            }
        } else if (z9) {
            for (AbstractC7022x abstractC7022x2 : interfaceC9224s0.getUpperBounds()) {
                if (abstractC7022x2 == null) {
                    AbstractC8039i.m17075a(141);
                    throw null;
                }
                if (!AbstractC8039i.m17079x(abstractC7022x2) || !abstractC7022x2.mo15124k0()) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    sb2.append(m20766X(abstractC7022x2));
                    z11 = false;
                }
            }
        }
        if (z9) {
            sb2.append(m20790o(">"));
        }
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: b */
    public final void mo20771b() {
        this.f44598a.mo20771b();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m20772b0(StringBuilder sb2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m20770a0((InterfaceC9224s0) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: c */
    public final void mo20773c() {
        this.f44598a.mo20773c();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m20774c0(StringBuilder sb2, List list, boolean z9) {
        C11544p c11544p = this.f44598a;
        if (((Boolean) c11544p.f44649w.mo11628g(c11544p, C11544p.f44602Y[21])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb2.append(m20790o("<"));
        m20772b0(sb2, list);
        sb2.append(m20790o(">"));
        if (z9) {
            sb2.append(" ");
        }
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: d */
    public final void mo20775d(EnumC11548t enumC11548t) {
        AbstractC6405j.m14278f(enumC11548t, "<set-?>");
        this.f44598a.mo20775d(enumC11548t);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m20776d0(InterfaceC9230v0 interfaceC9230v0, StringBuilder sb2, boolean z9) {
        if (z9 || !(interfaceC9230v0 instanceof C10458r0)) {
            sb2.append(m20752I(interfaceC9230v0.mo16234b0() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: e */
    public final void mo20777e(EnumC11552x enumC11552x) {
        AbstractC6405j.m14278f(enumC11552x, "<set-?>");
        this.f44598a.mo20777e(enumC11552x);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX INFO: renamed from: e0 */
    public final void m20778e0(C10458r0 c10458r0, boolean z9, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(m20752I("value-parameter"));
            sb2.append(" ");
        }
        if (m20796u()) {
            sb2.append("/*");
            sb2.append(c10458r0.f41801s);
            sb2.append("*/ ");
        }
        m20799y(sb2, c10458r0, null);
        m20757N(sb2, c10458r0.f41797L, "crossinline");
        m20757N(sb2, c10458r0.f41798M, "noinline");
        C11544p c11544p = this.f44598a;
        C11543o c11543o = c11544p.f44644r;
        KProperty[] kPropertyArr = C11544p.f44602Y;
        boolean z13 = false;
        if (((Boolean) c11543o.mo11628g(c11544p, kPropertyArr[16])).booleanValue()) {
            InterfaceC9184b interfaceC9184bM19735b1 = c10458r0.mo14041j();
            C10439i c10439i = interfaceC9184bM19735b1 instanceof C10439i ? (C10439i) interfaceC9184bM19735b1 : null;
            if (c10439i == null || !c10439i.f41756w2) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            m20757N(sb2, ((Boolean) c11544p.f44645s.mo11628g(c11544p, kPropertyArr[17])).booleanValue(), "actual");
        }
        AbstractC7022x type = c10458r0.getType();
        AbstractC6405j.m14277e(type, "getType(...)");
        AbstractC7022x abstractC7022x = c10458r0.f41799Q;
        AbstractC7022x abstractC7022x2 = abstractC7022x == null ? type : abstractC7022x;
        m20757N(sb2, abstractC7022x != null, "vararg");
        if (z12 || (z11 && !m20793r())) {
            m20776d0(c10458r0, sb2, z12);
        }
        if (z9) {
            m20759P(c10458r0, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(m20766X(abstractC7022x2));
        m20751H(c10458r0, sb2);
        if (m20796u() && abstractC7022x != null) {
            sb2.append(" /*");
            sb2.append(m20766X(type));
            sb2.append("*/");
        }
        if (((Function1) c11544p.f44652z.mo11628g(c11544p, kPropertyArr[24])) != null) {
            if (c11544p.m20800n() ? c10458r0.m19734a1() : AbstractC1226e.m2940a(c10458r0)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder(" = ");
            Function1 function1 = (Function1) c11544p.f44652z.mo11628g(c11544p, kPropertyArr[24]);
            AbstractC6405j.m14275c(function1);
            sb3.append((String) function1.invoke(c10458r0));
            sb2.append(sb3.toString());
        }
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: f */
    public final void mo20779f(Set set) {
        AbstractC6405j.m14278f(set, "<set-?>");
        this.f44598a.mo20779f(set);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX INFO: renamed from: f0 */
    public final void m20780f0(StringBuilder builder, List list, boolean z9) {
        boolean z11;
        C11544p c11544p = this.f44598a;
        int i11 = AbstractC11538j.f44594b[((EnumC11548t) c11544p.f44607E.mo11628g(c11544p, C11544p.f44602Y[29])).ordinal()];
        if (i11 == 1) {
            z11 = true;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new C0436e0(7);
                }
            } else if (!z9) {
                z11 = true;
            }
            z11 = false;
        }
        int size = list.size();
        m20795t().getClass();
        AbstractC6405j.m14278f(builder, "builder");
        builder.append("(");
        Iterator it = list.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            int i13 = i12 + 1;
            C10458r0 parameter = (C10458r0) it.next();
            m20795t().getClass();
            AbstractC6405j.m14278f(parameter, "parameter");
            m20778e0(parameter, z11, builder, false);
            m20795t().getClass();
            if (i12 != size - 1) {
                builder.append(ArcCommonLog.TAG_COMMA);
            }
            i12 = i13;
        }
        m20795t().getClass();
        builder.append(")");
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: g */
    public final void mo20781g(LinkedHashSet linkedHashSet) {
        this.f44598a.mo20781g(linkedHashSet);
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m20782g0(C4328o c4328o, StringBuilder sb2) {
        if (!m20792q().contains(EnumC11541m.VISIBILITY)) {
            return false;
        }
        C11544p c11544p = this.f44598a;
        C11543o c11543o = c11544p.f44640n;
        KProperty[] kPropertyArr = C11544p.f44602Y;
        if (((Boolean) c11543o.mo11628g(c11544p, kPropertyArr[12])).booleanValue()) {
            c4328o = AbstractC9217p.m18470f(c4328o.f21621a.mo16354t());
        }
        if (!((Boolean) c11544p.f44641o.mo11628g(c11544p, kPropertyArr[13])).booleanValue() && AbstractC6405j.m14274b(c4328o, AbstractC9217p.f38089j)) {
            return false;
        }
        sb2.append(m20752I(c4328o.f21621a.mo16353g()));
        sb2.append(" ");
        return true;
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: h */
    public final void mo20783h() {
        this.f44598a.mo20783h();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m20784h0(StringBuilder sb2, List list) {
        C11544p c11544p = this.f44598a;
        if (((Boolean) c11544p.f44649w.mo11628g(c11544p, C11544p.f44602Y[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) it.next();
            List upperBounds = interfaceC9224s0.getUpperBounds();
            AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
            for (AbstractC7022x abstractC7022x : AbstractC7332o.m15714C(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                C10473f name = interfaceC9224s0.getName();
                AbstractC6405j.m14277e(name, "getName(...)");
                sb3.append(m20758O(name, false));
                sb3.append(" : ");
                AbstractC6405j.m14275c(abstractC7022x);
                sb3.append(m20766X(abstractC7022x));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(m20752I("where"));
        sb2.append(" ");
        AbstractC7332o.m15726N(arrayList, sb2, ArcCommonLog.TAG_COMMA, null, null, null, 124);
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: i */
    public final void mo20785i(InterfaceC11531c interfaceC11531c) {
        this.f44598a.mo20785i(interfaceC11531c);
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: j */
    public final void mo20786j() {
        this.f44598a.mo20786j();
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: k */
    public final void mo20787k() {
        this.f44598a.mo20787k();
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: l */
    public final Set mo20788l() {
        return this.f44598a.mo20788l();
    }

    @Override // p533ww.InterfaceC11542n
    /* JADX INFO: renamed from: m */
    public final void mo20789m() {
        this.f44598a.mo20789m();
    }

    /* JADX INFO: renamed from: o */
    public final String m20790o(String str) {
        return m20794s().mo20801a(str);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC11531c m20791p() {
        C11544p c11544p = this.f44598a;
        return (InterfaceC11531c) c11544p.f44628b.mo11628g(c11544p, C11544p.f44602Y[0]);
    }

    /* JADX INFO: renamed from: q */
    public final Set m20792q() {
        C11544p c11544p = this.f44598a;
        return (Set) c11544p.f44631e.mo11628g(c11544p, C11544p.f44602Y[3]);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m20793r() {
        C11544p c11544p = this.f44598a;
        return ((Boolean) c11544p.f44632f.mo11628g(c11544p, C11544p.f44602Y[4])).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public final EnumC11552x m20794s() {
        C11544p c11544p = this.f44598a;
        return (EnumC11552x) c11544p.f44606D.mo11628g(c11544p, C11544p.f44602Y[28]);
    }

    /* JADX INFO: renamed from: t */
    public final C11534f m20795t() {
        C11544p c11544p = this.f44598a;
        return (C11534f) c11544p.f44605C.mo11628g(c11544p, C11544p.f44602Y[27]);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m20796u() {
        C11544p c11544p = this.f44598a;
        return ((Boolean) c11544p.f44636j.mo11628g(c11544p, C11544p.f44602Y[8])).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public final String m20797w(InterfaceC9209l declarationDescriptor) {
        InterfaceC9209l interfaceC9209lMo14041j;
        String str;
        AbstractC6405j.m14278f(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.mo16223Z(new C8056e(23, this), sb2);
        C11544p c11544p = this.f44598a;
        C11543o c11543o = c11544p.f44629c;
        KProperty[] kPropertyArr = C11544p.f44602Y;
        if (((Boolean) c11543o.mo11628g(c11544p, kPropertyArr[1])).booleanValue() && !(declarationDescriptor instanceof InterfaceC9197f0) && !(declarationDescriptor instanceof InterfaceC9206j0) && (interfaceC9209lMo14041j = declarationDescriptor.mo14041j()) != null && !(interfaceC9209lMo14041j instanceof InterfaceC9182a0)) {
            sb2.append(" ");
            int i11 = AbstractC11538j.f44593a[m20794s().ordinal()];
            if (i11 == 1) {
                str = "defined in";
            } else {
                if (i11 != 2) {
                    throw new C0436e0(7);
                }
                str = "<i>defined in</i>";
            }
            sb2.append(str);
            sb2.append(" ");
            C10471d c10471dM21572g = AbstractC12138e.m21572g(interfaceC9209lMo14041j);
            AbstractC6405j.m14277e(c10471dM21572g, "getFqName(...)");
            sb2.append(c10471dM21572g.m19765c() ? "root package" : m20790o(AbstractC12577pc.m22095c(C10471d.m19762f(c10471dM21572g))));
            if (((Boolean) c11544p.f44630d.mo11628g(c11544p, kPropertyArr[2])).booleanValue() && (interfaceC9209lMo14041j instanceof InterfaceC9197f0) && (declarationDescriptor instanceof InterfaceC9211m)) {
                ((InterfaceC9211m) declarationDescriptor).mo13478o().getClass();
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: x */
    public final String m20798x(InterfaceC9536b annotation, EnumC9538d enumC9538d) throws IOException {
        C10439i c10439iMo13441K;
        List listMo16231Q;
        C11544p c11544p = this.f44598a;
        C11543o c11543o = c11544p.f44616N;
        AbstractC6405j.m14278f(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (enumC9538d != null) {
            sb2.append(enumC9538d.m18697a() + ':');
        }
        AbstractC7022x type = annotation.getType();
        sb2.append(m20766X(type));
        KProperty[] kPropertyArr = C11544p.f44602Y;
        if (((EnumC11529a) c11543o.mo11628g(c11544p, kPropertyArr[38])).m20735a()) {
            Map mapMo12357b = annotation.mo12357b();
            List list = null;
            InterfaceC9196f interfaceC9196fM2943d = ((Boolean) c11544p.f44611I.mo11628g(c11544p, kPropertyArr[33])).booleanValue() ? AbstractC1226e.m2943d(annotation) : null;
            if (interfaceC9196fM2943d != null && (c10439iMo13441K = interfaceC9196fM2943d.mo13441K()) != null && (listMo16231Q = c10439iMo13441K.mo16231Q()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo16231Q) {
                    if (((C10458r0) obj).m19734a1()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C10458r0) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = C7339v.f30921a;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!mapMo12357b.containsKey((C10473f) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((C10473f) it2.next()).m19776b() + " = ...");
            }
            Set<Map.Entry> setEntrySet = mapMo12357b.entrySet();
            ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(setEntrySet, 10));
            for (Map.Entry entry : setEntrySet) {
                C10473f c10473f = (C10473f) entry.getKey();
                AbstractC13195g abstractC13195g = (AbstractC13195g) entry.getValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(c10473f.m19776b());
                sb3.append(" = ");
                sb3.append(!list.contains(c10473f) ? m20745B(abstractC13195g) : "...");
                arrayList5.add(sb3.toString());
            }
            List listM15753o0 = AbstractC7332o.m15753o0(AbstractC7332o.m15744f0(arrayList4, arrayList5));
            if (((EnumC11529a) c11543o.mo11628g(c11544p, C11544p.f44602Y[38])).m20736b() || !listM15753o0.isEmpty()) {
                AbstractC7332o.m15726N(listM15753o0, sb2, ArcCommonLog.TAG_COMMA, "(", ")", null, 112);
            }
        }
        if (m20796u() && (AbstractC6979c.m15149k(type) || (type.mo15168i0().mo13435f() instanceof C9194e0))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: y */
    public final void m20799y(StringBuilder sb2, InterfaceC9535a interfaceC9535a, EnumC9538d enumC9538d) {
        if (m20792q().contains(EnumC11541m.ANNOTATIONS)) {
            boolean z9 = interfaceC9535a instanceof AbstractC7022x;
            C11544p c11544p = this.f44598a;
            Set setMo20788l = z9 ? c11544p.mo20788l() : (Set) c11544p.f44613K.mo11628g(c11544p, C11544p.f44602Y[35]);
            Function1 function1 = (Function1) c11544p.f44615M.mo11628g(c11544p, C11544p.f44602Y[37]);
            for (InterfaceC9536b interfaceC9536b : interfaceC9535a.getAnnotations()) {
                if (!AbstractC7332o.m15710A(setMo20788l, interfaceC9536b.mo12356a()) && !AbstractC6405j.m14274b(interfaceC9536b.mo12356a(), AbstractC8046p.f34079r) && (function1 == null || ((Boolean) function1.invoke(interfaceC9536b)).booleanValue())) {
                    sb2.append(m20798x(interfaceC9536b, enumC9538d));
                    if (((Boolean) c11544p.f44612J.mo11628g(c11544p, C11544p.f44602Y[34])).booleanValue()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }
}
