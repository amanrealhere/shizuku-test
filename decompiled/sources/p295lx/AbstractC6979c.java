package p295lx;

import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mx.AbstractC7399g;
import mx.C7398f;
import mx.InterfaceC7394b;
import p038bx.AbstractC1226e;
import p130ex.InterfaceC4354o;
import p271kx.C6455o;
import p328nw.C7668g;
import p329nx.C7689g;
import p329nx.C7691i;
import p329nx.C7694l;
import p329nx.EnumC7690h;
import p329nx.EnumC7693k;
import p358ov.AbstractC8039i;
import p360ox.InterfaceC8062d;
import p360ox.InterfaceC8063e;
import p360ox.InterfaceC8064f;
import p360ox.InterfaceC8066h;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9224s0;
import p432rv.InterfaceC9227u;
import p433rx.AbstractC9250a;
import p474u9.AbstractC10130g8;
import p488uv.AbstractC10447m;
import p488uv.AbstractC10466y;
import p488uv.C10452o0;
import p490ux.C10485h;
import p545x9.AbstractC11732g6;
import p565xw.AbstractC12142i;
import sv.C9541g;
import sv.C9546l;
import sv.InterfaceC9535a;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: lx.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6979c {
    /* JADX INFO: renamed from: A */
    public static C7021w0 m15132A(List list, AbstractC7013s0 abstractC7013s0, InterfaceC9209l interfaceC9209l, ArrayList arrayList) {
        if (abstractC7013s0 == null) {
            m15139a(1);
            throw null;
        }
        if (interfaceC9209l == null) {
            m15139a(2);
            throw null;
        }
        if (arrayList == null) {
            m15139a(3);
            throw null;
        }
        C7021w0 c7021w0M15133B = m15133B(list, abstractC7013s0, interfaceC9209l, arrayList, null);
        if (c7021w0M15133B != null) {
            return c7021w0M15133B;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX INFO: renamed from: B */
    public static C7021w0 m15133B(List list, AbstractC7013s0 abstractC7013s0, InterfaceC9209l interfaceC9209l, List list2, boolean[] zArr) {
        if (abstractC7013s0 == null) {
            m15139a(6);
            throw null;
        }
        if (interfaceC9209l == null) {
            m15139a(7);
            throw null;
        }
        if (list2 == null) {
            m15139a(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) it.next();
            C10452o0 c10452o0M19725b1 = C10452o0.m19725b1(interfaceC9209l, interfaceC9224s0.getAnnotations(), interfaceC9224s0.mo18456B(), interfaceC9224s0.mo18457G(), interfaceC9224s0.getName(), i11, interfaceC9224s0.mo18458Y());
            map.put(interfaceC9224s0.mo13451s(), new C6989g0(c10452o0M19725b1.mo14055n()));
            map2.put(interfaceC9224s0, c10452o0M19725b1);
            list2.add(c10452o0M19725b1);
            i11++;
        }
        C6991h0 c6991h0 = new C6991h0(1, map);
        C7021w0 c7021w0M15218e = C7021w0.m15218e(abstractC7013s0, c6991h0);
        C7021w0 c7021w0M15218e2 = C7021w0.m15218e(new C7011r0(abstractC7013s0, 0), c6991h0);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            InterfaceC9224s0 interfaceC9224s1 = (InterfaceC9224s0) it2.next();
            C10452o0 c10452o0 = (C10452o0) map2.get(interfaceC9224s1);
            for (AbstractC7022x abstractC7022x : interfaceC9224s1.getUpperBounds()) {
                InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
                AbstractC7022x abstractC7022xM15222i = (((interfaceC9203iMo13435f instanceof InterfaceC9224s0) && AbstractC11732g6.m21029g((InterfaceC9224s0) interfaceC9203iMo13435f, null, null)) ? c7021w0M15218e : c7021w0M15218e2).m15222i(abstractC7022x, EnumC6981c1.OUT_VARIANCE);
                if (abstractC7022xM15222i == null) {
                    return null;
                }
                if (abstractC7022xM15222i != abstractC7022x && zArr != null) {
                    zArr[0] = true;
                }
                if (c10452o0.f41784Y) {
                    throw new IllegalStateException("Type parameter descriptor is already initialized: " + c10452o0.m19727d1());
                }
                if (!m15149k(abstractC7022xM15222i)) {
                    c10452o0.f41783X.add(abstractC7022xM15222i);
                }
            }
            if (c10452o0.f41784Y) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + c10452o0.m19727d1());
            }
            c10452o0.f41784Y = true;
        }
        return c7021w0M15218e;
    }

    /* JADX INFO: renamed from: C */
    public static final InterfaceC8062d m15134C(C7668g c7668g, InterfaceC8062d interfaceC8062d, InterfaceC8062d interfaceC8062d2) {
        if (AbstractC7399g.m15929u(c7668g.mo15819L(interfaceC8062d)) != null) {
            return AbstractC7399g.m15889K(interfaceC8062d) ? c7668g.m16211x0(interfaceC8062d2) : interfaceC8062d2;
        }
        AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) AbstractC7332o.m15749k0(AbstractC7399g.m15925q(interfaceC8062d));
        if (AbstractC7008q.f30100a[AbstractC7399g.m15930v(abstractC7007p0).ordinal()] == 1) {
            c7668g.mo15840e();
            throw null;
        }
        AbstractC6978b1 abstractC6978b1M15928t = AbstractC7399g.m15928t(c7668g, abstractC7007p0);
        AbstractC6405j.m14275c(abstractC6978b1M15928t);
        InterfaceC8062d componentType = m15134C(c7668g, abstractC6978b1M15928t, interfaceC8062d2);
        AbstractC6405j.m14278f(componentType, "componentType");
        if (componentType instanceof AbstractC7022x) {
            c7668g.mo15840e();
            throw null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(c7668g);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, c7668g.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: D */
    public static final C6993i0 m15135D(InterfaceC9542h interfaceC9542h) {
        AbstractC6405j.m14278f(interfaceC9542h, "<this>");
        if (interfaceC9542h.isEmpty()) {
            C6993i0.f30074b.getClass();
            return C6993i0.f30075c;
        }
        C6455o c6455o = C6993i0.f30074b;
        List listM15779i = AbstractC7333p.m15779i(new C6990h(interfaceC9542h));
        c6455o.getClass();
        return C6455o.m14342m(listM15779i);
    }

    /* JADX INFO: renamed from: F */
    public static final AbstractC6977b0 m15136F(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) {
            return ((AbstractC7010r) abstractC6978b1Mo15131s0).f30102c;
        }
        if (abstractC6978b1Mo15131s0 instanceof AbstractC6977b0) {
            return (AbstractC6977b0) abstractC6978b1Mo15131s0;
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: G */
    public static final AbstractC6977b0 m15137G(AbstractC6977b0 abstractC6977b0, AbstractC6977b0 abbreviatedType) {
        AbstractC6405j.m14278f(abstractC6977b0, "<this>");
        AbstractC6405j.m14278f(abbreviatedType, "abbreviatedType");
        return m15149k(abstractC6977b0) ? abstractC6977b0 : new C6973a(abstractC6977b0, abbreviatedType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    public static final AbstractC6978b1 m15138H(AbstractC6978b1 abstractC6978b1, AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC6978b1, "<this>");
        if (abstractC6978b1 instanceof InterfaceC6975a1) {
            return m15138H(((InterfaceC6975a1) abstractC6978b1).mo15125P(), abstractC7022x);
        }
        if (abstractC7022x == null || abstractC7022x.equals(abstractC6978b1)) {
            return abstractC6978b1;
        }
        if (abstractC6978b1 instanceof AbstractC6977b0) {
            return new C6985e0((AbstractC6977b0) abstractC6978b1, abstractC7022x);
        }
        if (abstractC6978b1 instanceof AbstractC7010r) {
            return new C7014t((AbstractC7010r) abstractC6978b1, abstractC7022x);
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15139a(int i11) {
        String str = i11 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 4 ? 3 : 2];
        switch (i11) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i11 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i11 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC6977b0 m15140b(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        AbstractC6977b0 abstractC6977b0 = abstractC6978b1Mo15131s0 instanceof AbstractC6977b0 ? (AbstractC6977b0) abstractC6978b1Mo15131s0 : null;
        if (abstractC6977b0 != null) {
            return abstractC6977b0;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC7022x).toString());
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC9224s0 m15141c(C7668g c7668g, InterfaceC8062d interfaceC8062d) {
        AbstractC6978b1 abstractC6978b1M15928t;
        InterfaceC9224s0 interfaceC9224s0M15929u = AbstractC7399g.m15929u(c7668g.mo15819L(interfaceC8062d));
        if (interfaceC9224s0M15929u != null) {
            return interfaceC9224s0M15929u;
        }
        if (interfaceC8062d instanceof AbstractC7022x) {
            if (AbstractC8039i.m17080y((AbstractC7022x) interfaceC8062d) && (abstractC6978b1M15928t = AbstractC7399g.m15928t(c7668g, (AbstractC7007p0) AbstractC7332o.m15749k0(AbstractC7399g.m15925q(interfaceC8062d)))) != null) {
                return m15141c(c7668g, abstractC6978b1M15928t);
            }
            return null;
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8062d);
        sb2.append(ArcCommonLog.TAG_COMMA);
        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, interfaceC8062d.getClass(), sb2).toString());
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC7022x m15142d(ArrayList arrayList, List list, AbstractC8039i abstractC8039i) {
        AbstractC7022x abstractC7022xM15222i = new C7021w0(new C6991h0(0, arrayList)).m15222i((AbstractC7022x) AbstractC7332o.m15720H(list), EnumC6981c1.OUT_VARIANCE);
        return abstractC7022xM15222i == null ? abstractC8039i.m17094o() : abstractC7022xM15222i;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC8062d m15143e(C7668g c7668g, InterfaceC8062d receiver, HashSet hashSet) {
        InterfaceC8062d interfaceC8062dM15901W;
        InterfaceC8062d interfaceC8062dM15143e;
        InterfaceC7001m0 interfaceC7001m0Mo15819L = c7668g.mo15819L(receiver);
        if (hashSet.add(interfaceC7001m0Mo15819L)) {
            InterfaceC9224s0 interfaceC9224s0M15929u = AbstractC7399g.m15929u(interfaceC7001m0Mo15819L);
            int i11 = 0;
            if (interfaceC9224s0M15929u == null) {
                if (AbstractC7399g.m15884F(interfaceC7001m0Mo15819L)) {
                    List<InterfaceC9224s0> listM15927s = AbstractC7399g.m15927s(c7668g.mo15819L(receiver));
                    List listM15925q = AbstractC7399g.m15925q(receiver);
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15925q, 10));
                    for (Object obj : listM15925q) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        InterfaceC9535a interfaceC9535aM15928t = AbstractC7399g.m15928t(c7668g, (AbstractC7007p0) obj);
                        if (interfaceC9535aM15928t == null) {
                            InterfaceC9224s0 receiver2 = (InterfaceC9224s0) listM15927s.get(i11);
                            c7668g.getClass();
                            AbstractC6405j.m14278f(receiver2, "$receiver");
                            interfaceC9535aM15928t = AbstractC11732g6.m21028f(receiver2);
                        }
                        arrayList.add(interfaceC9535aM15928t);
                        i11 = i12;
                    }
                    ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(listM15927s, 10));
                    for (InterfaceC9224s0 receiver3 : listM15927s) {
                        AbstractC6405j.m14278f(receiver3, "$receiver");
                        InterfaceC7001m0 interfaceC7001m0Mo13451s = receiver3.mo13451s();
                        AbstractC6405j.m14277e(interfaceC7001m0Mo13451s, "getTypeConstructor(...)");
                        arrayList2.add(interfaceC7001m0Mo13451s);
                    }
                    Map mapM15645l = AbstractC7313b0.m15645l(AbstractC7332o.m15715C0(arrayList2, arrayList));
                    ArrayList arrayList3 = new ArrayList(mapM15645l.size());
                    for (Map.Entry entry : mapM15645l.entrySet()) {
                        InterfaceC8066h interfaceC8066h = (InterfaceC8066h) entry.getKey();
                        InterfaceC8062d interfaceC8062d = (InterfaceC8062d) entry.getValue();
                        AbstractC6405j.m14276d(interfaceC8066h, "null cannot be cast to non-null type org.jetbrains.kotlin.types.TypeConstructor");
                        AbstractC6405j.m14276d(interfaceC8062d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                        arrayList3.add(new Pair((InterfaceC7001m0) interfaceC8066h, AbstractC11732g6.m21023a((AbstractC7022x) interfaceC8062d)));
                    }
                    C7021w0 c7021w0 = new C7021w0(new C6991h0(1, AbstractC7313b0.m15645l(arrayList3)));
                    AbstractC6405j.m14278f(receiver, "$receiver");
                    if (!(receiver instanceof AbstractC7022x)) {
                        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb2.append(receiver);
                        sb2.append(ArcCommonLog.TAG_COMMA);
                        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
                    }
                    AbstractC6977b0 abstractC6977b0M21592h = AbstractC12142i.m21592h((AbstractC7022x) receiver);
                    if (abstractC6977b0M21592h == null) {
                        interfaceC8062dM15901W = null;
                    } else {
                        InterfaceC9224s0 interfaceC9224s0M15141c = m15141c(c7668g, abstractC6977b0M21592h);
                        interfaceC8062dM15901W = interfaceC9224s0M15141c == null ? AbstractC7399g.m15901W(c7021w0, abstractC6977b0M21592h) : m15134C(c7668g, abstractC6977b0M21592h, AbstractC7399g.m15901W(c7021w0, AbstractC11732g6.m21028f(interfaceC9224s0M15141c)));
                    }
                    if (interfaceC8062dM15901W != null && (interfaceC8062dM15143e = m15143e(c7668g, interfaceC8062dM15901W, hashSet)) != null) {
                        if (!AbstractC7399g.m15889K(receiver)) {
                            return interfaceC8062dM15143e;
                        }
                        if (!AbstractC7399g.m15889K(interfaceC8062dM15143e) && (!(interfaceC8062dM15143e instanceof InterfaceC8064f) || !AbstractC7399g.m15890L((InterfaceC8064f) interfaceC8062dM15143e))) {
                            return c7668g.m16211x0(interfaceC8062dM15143e);
                        }
                    }
                }
                return receiver;
            }
            InterfaceC8062d interfaceC8062dM21028f = AbstractC11732g6.m21028f(interfaceC9224s0M15929u);
            InterfaceC8062d interfaceC8062dM15143e2 = m15143e(c7668g, interfaceC8062dM21028f, hashSet);
            if (interfaceC8062dM15143e2 != null) {
                if (AbstractC7399g.m15884F(c7668g.mo15819L(interfaceC8062dM21028f)) || ((interfaceC8062dM21028f instanceof InterfaceC8064f) && AbstractC7399g.m15890L((InterfaceC8064f) interfaceC8062dM21028f))) {
                    i11 = 1;
                }
                if ((interfaceC8062dM15143e2 instanceof InterfaceC8064f) && AbstractC7399g.m15890L((InterfaceC8064f) interfaceC8062dM15143e2) && AbstractC7399g.m15889K(receiver) && i11 != 0) {
                    return c7668g.m16211x0(interfaceC8062dM21028f);
                }
                return (AbstractC7399g.m15889K(interfaceC8062dM15143e2) || !AbstractC7399g.m15887I(receiver)) ? interfaceC8062dM15143e2 : c7668g.m16211x0(interfaceC8062dM15143e2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC6978b1 m15144f(AbstractC6977b0 lowerBound, AbstractC6977b0 upperBound) {
        AbstractC6405j.m14278f(lowerBound, "lowerBound");
        AbstractC6405j.m14278f(upperBound, "upperBound");
        return lowerBound.equals(upperBound) ? lowerBound : new C7012s(lowerBound, upperBound);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static final AbstractC7022x m15145g(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        if (abstractC7022x instanceof InterfaceC6975a1) {
            return ((InterfaceC6975a1) abstractC7022x).mo15126l();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m15146h(C6999l0 c6999l0, InterfaceC8063e type, AbstractC6979c abstractC6979c) {
        C6997k0 c6997k0 = C6997k0.f30080c;
        AbstractC6405j.m14278f(c6999l0, "<this>");
        AbstractC6405j.m14278f(type, "type");
        InterfaceC7394b interfaceC7394b = c6999l0.f30086c;
        if ((interfaceC7394b.mo15871u(type) && !interfaceC7394b.mo15837b0(type)) || interfaceC7394b.mo15830W(type)) {
            return true;
        }
        c6999l0.m15206c();
        ArrayDeque arrayDeque = c6999l0.f30090g;
        AbstractC6405j.m14275c(arrayDeque);
        C10485h c10485h = c6999l0.f30091h;
        AbstractC6405j.m14275c(c10485h);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            InterfaceC8063e interfaceC8063e = (InterfaceC8063e) arrayDeque.pop();
            AbstractC6405j.m14275c(interfaceC8063e);
            if (c10485h.add(interfaceC8063e)) {
                AbstractC6979c abstractC6979c2 = interfaceC7394b.mo15837b0(interfaceC8063e) ? c6997k0 : abstractC6979c;
                if (abstractC6979c2.equals(c6997k0)) {
                    abstractC6979c2 = null;
                }
                if (abstractC6979c2 == null) {
                    continue;
                } else {
                    Iterator it = interfaceC7394b.mo15845g0(interfaceC7394b.mo15861o0(interfaceC8063e)).iterator();
                    while (it.hasNext()) {
                        InterfaceC8063e interfaceC8063eMo15165E = abstractC6979c2.mo15165E(c6999l0, (InterfaceC8062d) it.next());
                        if ((interfaceC7394b.mo15871u(interfaceC8063eMo15165E) && !interfaceC7394b.mo15837b0(interfaceC8063eMo15165E)) || interfaceC7394b.mo15830W(interfaceC8063eMo15165E)) {
                            c6999l0.m15204a();
                            return true;
                        }
                        arrayDeque.add(interfaceC8063eMo15165E);
                    }
                }
            }
        }
        c6999l0.m15204a();
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC6978b1 m15147i(AbstractC6978b1 abstractC6978b1, AbstractC7022x origin) {
        AbstractC6405j.m14278f(abstractC6978b1, "<this>");
        AbstractC6405j.m14278f(origin, "origin");
        return m15138H(abstractC6978b1, m15145g(origin));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m15148j(C6999l0 c6999l0, InterfaceC8063e interfaceC8063e, InterfaceC8066h interfaceC8066h) {
        InterfaceC7394b interfaceC7394b = c6999l0.f30086c;
        if (interfaceC7394b.mo15848i(interfaceC8063e)) {
            return true;
        }
        if (interfaceC7394b.mo15837b0(interfaceC8063e)) {
            return false;
        }
        if (c6999l0.f30085b) {
            interfaceC7394b.mo15832Y(interfaceC8063e);
        }
        return interfaceC7394b.mo15813F(interfaceC7394b.mo15861o0(interfaceC8063e), interfaceC8066h);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m15149k(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof C7691i) {
            return true;
        }
        return (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) && (((AbstractC7010r) abstractC6978b1Mo15131s0).mo14017C0() instanceof C7691i);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m15150l(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        return abstractC7022x.mo15131s0() instanceof AbstractC7010r;
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC6977b0 m15151m(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) {
            return ((AbstractC7010r) abstractC6978b1Mo15131s0).f30101b;
        }
        if (abstractC6978b1Mo15131s0 instanceof AbstractC6977b0) {
            return (AbstractC6977b0) abstractC6978b1Mo15131s0;
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC6978b1 m15152n(AbstractC6978b1 abstractC6978b1) {
        AbstractC6405j.m14278f(abstractC6978b1, "<this>");
        C7000m c7000mM15181p = C6984e.m15181p(abstractC6978b1, false);
        if (c7000mM15181p != null) {
            return c7000mM15181p;
        }
        AbstractC6977b0 abstractC6977b0M15153o = m15153o(abstractC6978b1);
        return abstractC6977b0M15153o != null ? abstractC6977b0M15153o : abstractC6978b1.mo14021u0(false);
    }

    /* JADX INFO: renamed from: o */
    public static final AbstractC6977b0 m15153o(AbstractC6978b1 abstractC6978b1) {
        C7020w c7020w;
        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC6978b1.mo15168i0();
        C7020w c7020w2 = interfaceC7001m0Mo15168i0 instanceof C7020w ? (C7020w) interfaceC7001m0Mo15168i0 : null;
        if (c7020w2 != null) {
            LinkedHashSet<AbstractC7022x> linkedHashSet = c7020w2.f30115b;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(linkedHashSet, 10));
            boolean z9 = false;
            for (AbstractC7022x abstractC7022xM15152n : linkedHashSet) {
                if (AbstractC7027z0.m15230e(abstractC7022xM15152n)) {
                    abstractC7022xM15152n = m15152n(abstractC7022xM15152n.mo15131s0());
                    z9 = true;
                }
                arrayList.add(abstractC7022xM15152n);
            }
            if (z9) {
                AbstractC7022x abstractC7022xM15152n2 = c7020w2.f30114a;
                if (abstractC7022xM15152n2 == null) {
                    abstractC7022xM15152n2 = null;
                } else if (AbstractC7027z0.m15230e(abstractC7022xM15152n2)) {
                    abstractC7022xM15152n2 = m15152n(abstractC7022xM15152n2.mo15131s0());
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                c7020w = new C7020w(linkedHashSet2);
                c7020w.f30114a = abstractC7022xM15152n2;
            } else {
                c7020w = null;
            }
            if (c7020w != null) {
                return c7020w.m15212b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final AbstractC6977b0 m15154p(AbstractC6977b0 abstractC6977b0, List newArguments, C6993i0 newAttributes) {
        AbstractC6405j.m14278f(abstractC6977b0, "<this>");
        AbstractC6405j.m14278f(newArguments, "newArguments");
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == abstractC6977b0.mo15167a0()) {
            return abstractC6977b0;
        }
        if (newArguments.isEmpty()) {
            return abstractC6977b0.mo14016A0(newAttributes);
        }
        if (!(abstractC6977b0 instanceof C7691i)) {
            return m15159u(newArguments, newAttributes, abstractC6977b0.mo15168i0(), abstractC6977b0.mo15124k0());
        }
        C7691i c7691i = (C7691i) abstractC6977b0;
        InterfaceC7001m0 interfaceC7001m0 = c7691i.f32161b;
        C7689g c7689g = c7691i.f32162c;
        EnumC7693k enumC7693k = c7691i.f32163d;
        boolean z9 = c7691i.f32165f;
        String[] strArr = c7691i.f32166s;
        return new C7691i(interfaceC7001m0, c7689g, enumC7693k, newArguments, z9, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC7022x m15155q(AbstractC7022x abstractC7022x, List list, InterfaceC9542h interfaceC9542h, int i11) {
        if ((i11 & 2) != 0) {
            interfaceC9542h = abstractC7022x.getAnnotations();
        }
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        if ((list.isEmpty() || list == abstractC7022x.mo15166R()) && interfaceC9542h == abstractC7022x.getAnnotations()) {
            return abstractC7022x;
        }
        C6993i0 c6993i0Mo15167a0 = abstractC7022x.mo15167a0();
        if ((interfaceC9542h instanceof C9546l) && ((C9546l) interfaceC9542h).isEmpty()) {
            interfaceC9542h = C9541g.f39176a;
        }
        C6993i0 c6993i0M15157s = m15157s(c6993i0Mo15167a0, interfaceC9542h);
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) {
            AbstractC7010r abstractC7010r = (AbstractC7010r) abstractC6978b1Mo15131s0;
            return m15144f(m15154p(abstractC7010r.f30101b, list, c6993i0M15157s), m15154p(abstractC7010r.f30102c, list, c6993i0M15157s));
        }
        if (abstractC6978b1Mo15131s0 instanceof AbstractC6977b0) {
            return m15154p((AbstractC6977b0) abstractC6978b1Mo15131s0, list, c6993i0M15157s);
        }
        throw new C0436e0(7);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ AbstractC6977b0 m15156r(AbstractC6977b0 abstractC6977b0, List list, C6993i0 c6993i0, int i11) {
        if ((i11 & 1) != 0) {
            list = abstractC6977b0.mo15166R();
        }
        if ((i11 & 2) != 0) {
            c6993i0 = abstractC6977b0.mo15167a0();
        }
        return m15154p(abstractC6977b0, list, c6993i0);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX INFO: renamed from: s */
    public static final C6993i0 m15157s(C6993i0 c6993i0, InterfaceC9542h interfaceC9542h) {
        C6993i0 c6993i0M14342m;
        AbstractC6405j.m14278f(c6993i0, "<this>");
        if (AbstractC6992i.m15200a(c6993i0) == interfaceC9542h) {
            return c6993i0;
        }
        C6990h c6990h = (C6990h) AbstractC6992i.f30073b.mo11628g(c6993i0, AbstractC6992i.f30072a[0]);
        if (c6990h != null) {
            if (c6993i0.isEmpty()) {
                c6993i0M14342m = c6993i0;
            } else {
                AbstractC9250a abstractC9250a = c6993i0.f38177a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : abstractC9250a) {
                    if (!AbstractC6405j.m14274b((C6990h) obj, c6990h)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == c6993i0.f38177a.mo18492e()) {
                    c6993i0M14342m = c6993i0;
                } else {
                    C6993i0.f30074b.getClass();
                    c6993i0M14342m = C6455o.m14342m(arrayList);
                }
            }
            if (c6993i0M14342m != null) {
                c6993i0 = c6993i0M14342m;
            }
        }
        if (interfaceC9542h.iterator().hasNext() || !interfaceC9542h.isEmpty()) {
            C6990h c6990h2 = new C6990h(interfaceC9542h);
            C6455o c6455o = C6993i0.f30074b;
            KClass kClassMo14287b = AbstractC6416u.f28156a.mo14287b(C6990h.class);
            c6455o.getClass();
            String strMo14266i = kClassMo14287b.mo14266i();
            AbstractC6405j.m14275c(strMo14266i);
            if (c6993i0.f38177a.get(c6455o.m14362u(strMo14266i)) == null) {
                return c6993i0.isEmpty() ? new C6993i0(AbstractC7333p.m15779i(c6990h2)) : C6455o.m14342m(AbstractC7332o.m15745g0(AbstractC7332o.m15762v0(c6993i0), c6990h2));
            }
        }
        return c6993i0;
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC6977b0 m15158t(C6993i0 attributes, InterfaceC9196f descriptor, List arguments) {
        AbstractC6405j.m14278f(attributes, "attributes");
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC6405j.m14278f(arguments, "arguments");
        InterfaceC7001m0 interfaceC7001m0Mo13451s = descriptor.mo13451s();
        AbstractC6405j.m14277e(interfaceC7001m0Mo13451s, "getTypeConstructor(...)");
        return m15159u(arguments, attributes, interfaceC7001m0Mo13451s, false);
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC6977b0 m15159u(List arguments, C6993i0 attributes, InterfaceC7001m0 constructor, boolean z9) {
        InterfaceC4354o interfaceC4354oM19374a;
        AbstractC10466y abstractC10466y;
        InterfaceC4354o interfaceC4354oMo16215l;
        InterfaceC4354o interfaceC4354o;
        InterfaceC4354o interfaceC4354oMo13447m;
        AbstractC6405j.m14278f(attributes, "attributes");
        AbstractC6405j.m14278f(constructor, "constructor");
        AbstractC6405j.m14278f(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z9 && constructor.mo13435f() != null) {
            InterfaceC9203i interfaceC9203iMo13435f = constructor.mo13435f();
            AbstractC6405j.m14275c(interfaceC9203iMo13435f);
            AbstractC6977b0 abstractC6977b0Mo14055n = interfaceC9203iMo13435f.mo14055n();
            AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
            return abstractC6977b0Mo14055n;
        }
        InterfaceC9203i interfaceC9203iMo13435f2 = constructor.mo13435f();
        if (interfaceC9203iMo13435f2 instanceof InterfaceC9224s0) {
            interfaceC4354oM19374a = ((InterfaceC9224s0) interfaceC9203iMo13435f2).mo14055n().mo14019O();
        } else {
            if (interfaceC9203iMo13435f2 instanceof InterfaceC9196f) {
                AbstractC1226e.m2948i(AbstractC1226e.m2949j(interfaceC9203iMo13435f2));
                boolean zIsEmpty = arguments.isEmpty();
                C7398f c7398f = C7398f.f31018a;
                if (zIsEmpty) {
                    InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC9203iMo13435f2;
                    abstractC10466y = interfaceC9196f instanceof AbstractC10466y ? (AbstractC10466y) interfaceC9196f : null;
                    if (abstractC10466y == null || (interfaceC4354oMo13447m = abstractC10466y.mo13447m(c7398f)) == null) {
                        interfaceC4354oM19374a = interfaceC9196f.mo13454w0();
                        AbstractC6405j.m14277e(interfaceC4354oM19374a, "getUnsubstitutedMemberScope(...)");
                    } else {
                        interfaceC4354o = interfaceC4354oMo13447m;
                    }
                } else {
                    InterfaceC9196f interfaceC9196f2 = (InterfaceC9196f) interfaceC9203iMo13435f2;
                    AbstractC7013s0 abstractC7013s0M15184g = AbstractC7003n0.f30094b.m15184g(constructor, arguments);
                    abstractC10466y = interfaceC9196f2 instanceof AbstractC10466y ? (AbstractC10466y) interfaceC9196f2 : null;
                    if (abstractC10466y == null || (interfaceC4354oMo16215l = abstractC10466y.mo16215l(abstractC7013s0M15184g, c7398f)) == null) {
                        interfaceC4354oM19374a = interfaceC9196f2.mo18461V(abstractC7013s0M15184g);
                        AbstractC6405j.m14277e(interfaceC4354oM19374a, "getMemberScope(...)");
                    } else {
                        interfaceC4354o = interfaceC4354oMo16215l;
                    }
                }
                return m15161w(attributes, constructor, arguments, z9, interfaceC4354o, new C7024y(arguments, attributes, constructor, z9));
            }
            if (interfaceC9203iMo13435f2 instanceof InterfaceC9222r0) {
                EnumC7690h enumC7690h = EnumC7690h.SCOPE_FOR_ABBREVIATION_TYPE;
                String str = ((AbstractC10447m) ((InterfaceC9222r0) interfaceC9203iMo13435f2)).getName().f41892a;
                AbstractC6405j.m14277e(str, "toString(...)");
                interfaceC4354oM19374a = C7694l.m16249a(enumC7690h, true, str);
            } else {
                if (!(constructor instanceof C7020w)) {
                    throw new IllegalStateException("Unsupported classifier: " + interfaceC9203iMo13435f2 + " for constructor: " + constructor);
                }
                interfaceC4354oM19374a = AbstractC10130g8.m19374a("member scope for intersection type", ((C7020w) constructor).f30115b);
            }
        }
        interfaceC4354o = interfaceC4354oM19374a;
        return m15161w(attributes, constructor, arguments, z9, interfaceC4354o, new C7024y(arguments, attributes, constructor, z9));
    }

    /* JADX INFO: renamed from: v */
    public static final AbstractC6977b0 m15160v(InterfaceC4354o memberScope, List arguments, C6993i0 attributes, InterfaceC7001m0 constructor, boolean z9) {
        AbstractC6405j.m14278f(attributes, "attributes");
        AbstractC6405j.m14278f(constructor, "constructor");
        AbstractC6405j.m14278f(arguments, "arguments");
        AbstractC6405j.m14278f(memberScope, "memberScope");
        C6980c0 c6980c0 = new C6980c0(constructor, arguments, z9, memberScope, new C7024y(memberScope, arguments, attributes, constructor, z9));
        return attributes.isEmpty() ? c6980c0 : new C6983d0(c6980c0, attributes);
    }

    /* JADX INFO: renamed from: w */
    public static final AbstractC6977b0 m15161w(C6993i0 attributes, InterfaceC7001m0 constructor, List arguments, boolean z9, InterfaceC4354o memberScope, Function1 function1) {
        AbstractC6405j.m14278f(attributes, "attributes");
        AbstractC6405j.m14278f(constructor, "constructor");
        AbstractC6405j.m14278f(arguments, "arguments");
        AbstractC6405j.m14278f(memberScope, "memberScope");
        C6980c0 c6980c0 = new C6980c0(constructor, arguments, z9, memberScope, function1);
        return attributes.isEmpty() ? c6980c0 : new C6983d0(c6980c0, attributes);
    }

    /* JADX INFO: renamed from: x */
    public static final AbstractC7022x m15162x(InterfaceC9224s0 interfaceC9224s0) {
        AbstractC6405j.m14278f(interfaceC9224s0, "<this>");
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9224s0.mo14041j();
        AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
        if (interfaceC9209lMo14041j instanceof InterfaceC9205j) {
            List parameters = ((InterfaceC9205j) interfaceC9209lMo14041j).mo13451s().getParameters();
            AbstractC6405j.m14277e(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                InterfaceC7001m0 interfaceC7001m0Mo13451s = ((InterfaceC9224s0) it.next()).mo13451s();
                AbstractC6405j.m14277e(interfaceC7001m0Mo13451s, "getTypeConstructor(...)");
                arrayList.add(interfaceC7001m0Mo13451s);
            }
            List upperBounds = interfaceC9224s0.getUpperBounds();
            AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
            return m15142d(arrayList, upperBounds, AbstractC1226e.m2944e(interfaceC9224s0));
        }
        if (!(interfaceC9209lMo14041j instanceof InterfaceC9227u)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((InterfaceC9227u) interfaceC9209lMo14041j).getTypeParameters();
        AbstractC6405j.m14277e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(typeParameters, 10));
        Iterator it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            InterfaceC7001m0 interfaceC7001m0Mo13451s2 = ((InterfaceC9224s0) it2.next()).mo13451s();
            AbstractC6405j.m14277e(interfaceC7001m0Mo13451s2, "getTypeConstructor(...)");
            arrayList2.add(interfaceC7001m0Mo13451s2);
        }
        List upperBounds2 = interfaceC9224s0.getUpperBounds();
        AbstractC6405j.m14277e(upperBounds2, "getUpperBounds(...)");
        return m15142d(arrayList2, upperBounds2, AbstractC1226e.m2944e(interfaceC9224s0));
    }

    /* JADX INFO: renamed from: y */
    public static boolean m15163y(InterfaceC7394b interfaceC7394b, InterfaceC8063e interfaceC8063e, InterfaceC8063e interfaceC8063e2) {
        if (interfaceC7394b.mo15874x(interfaceC8063e) == interfaceC7394b.mo15874x(interfaceC8063e2) && interfaceC7394b.mo15837b0(interfaceC8063e) == interfaceC7394b.mo15837b0(interfaceC8063e2) && interfaceC7394b.mo15830W(interfaceC8063e) == interfaceC7394b.mo15830W(interfaceC8063e2) && interfaceC7394b.mo15813F(interfaceC7394b.mo15861o0(interfaceC8063e), interfaceC7394b.mo15861o0(interfaceC8063e2))) {
            if (interfaceC7394b.mo15817J(interfaceC8063e, interfaceC8063e2)) {
                return true;
            }
            int iMo15874x = interfaceC7394b.mo15874x(interfaceC8063e);
            for (int i11 = 0; i11 < iMo15874x; i11++) {
                AbstractC7007p0 abstractC7007p0Mo15824Q = interfaceC7394b.mo15824Q(interfaceC8063e, i11);
                AbstractC7007p0 abstractC7007p0Mo15824Q2 = interfaceC7394b.mo15824Q(interfaceC8063e2, i11);
                if (interfaceC7394b.mo15852k(abstractC7007p0Mo15824Q) == interfaceC7394b.mo15852k(abstractC7007p0Mo15824Q2)) {
                    if (!interfaceC7394b.mo15852k(abstractC7007p0Mo15824Q)) {
                        if (interfaceC7394b.mo15842f(abstractC7007p0Mo15824Q) == interfaceC7394b.mo15842f(abstractC7007p0Mo15824Q2)) {
                            AbstractC6978b1 abstractC6978b1Mo15846h = interfaceC7394b.mo15846h(abstractC7007p0Mo15824Q);
                            AbstractC6405j.m14275c(abstractC6978b1Mo15846h);
                            AbstractC6978b1 abstractC6978b1Mo15846h2 = interfaceC7394b.mo15846h(abstractC7007p0Mo15824Q2);
                            AbstractC6405j.m14275c(abstractC6978b1Mo15846h2);
                            if (!m15164z(interfaceC7394b, abstractC6978b1Mo15846h, abstractC6978b1Mo15846h2)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m15164z(InterfaceC7394b interfaceC7394b, InterfaceC8062d interfaceC8062d, InterfaceC8062d interfaceC8062d2) {
        if (interfaceC8062d == interfaceC8062d2) {
            return true;
        }
        AbstractC6977b0 abstractC6977b0Mo15811D = interfaceC7394b.mo15811D(interfaceC8062d);
        AbstractC6977b0 abstractC6977b0Mo15811D2 = interfaceC7394b.mo15811D(interfaceC8062d2);
        if (abstractC6977b0Mo15811D != null && abstractC6977b0Mo15811D2 != null) {
            return m15163y(interfaceC7394b, abstractC6977b0Mo15811D, abstractC6977b0Mo15811D2);
        }
        AbstractC7010r abstractC7010rMo15814G = interfaceC7394b.mo15814G(interfaceC8062d);
        AbstractC7010r abstractC7010rMo15814G2 = interfaceC7394b.mo15814G(interfaceC8062d2);
        return abstractC7010rMo15814G != null && abstractC7010rMo15814G2 != null && m15163y(interfaceC7394b, interfaceC7394b.mo15843f0(abstractC7010rMo15814G), interfaceC7394b.mo15843f0(abstractC7010rMo15814G2)) && m15163y(interfaceC7394b, interfaceC7394b.mo15827T(abstractC7010rMo15814G), interfaceC7394b.mo15827T(abstractC7010rMo15814G2));
    }

    /* JADX INFO: renamed from: E */
    public abstract InterfaceC8063e mo15165E(C6999l0 c6999l0, InterfaceC8062d interfaceC8062d);
}
