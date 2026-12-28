package p522w9;

import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import cx.C3576b;
import cx.EnumC3577c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mx.AbstractC7399g;
import p038bx.AbstractC1226e;
import p129ew.AbstractC4336w;
import p251jx.C6228u;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.C6993i0;
import p295lx.C7020w;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p328nw.AbstractC7673l;
import p328nw.AbstractC7674m;
import p328nw.AbstractC7681t;
import p328nw.C7668g;
import p328nw.C7671j;
import p328nw.C7672k;
import p328nw.C7682u;
import p329nx.C7694l;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8048r;
import p358ov.EnumC8042l;
import p406qv.C8707c;
import p406qv.C8708d;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9224s0;
import p488uv.AbstractC10426b0;
import p488uv.C10424a0;
import p489uw.AbstractC10475h;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p490ux.C10480c;
import p545x9.AbstractC11732g6;
import p545x9.AbstractC11737h;
import p545x9.AbstractC11738h0;
import p565xw.AbstractC12142i;
import p566xx.AbstractC12172v;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: w9.mg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11193mg {
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX INFO: renamed from: a */
    public static final String m20492a(InterfaceC9196f klass, C7668g typeMappingConfiguration) {
        AbstractC6405j.m14278f(klass, "klass");
        AbstractC6405j.m14278f(typeMappingConfiguration, "typeMappingConfiguration");
        InterfaceC9209l interfaceC9209lMo14041j = klass.mo14041j();
        AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
        C10473f name = klass.getName();
        if (name != null) {
            C10473f c10473f = AbstractC10475h.f41896a;
            if (name.f41893b) {
                name = AbstractC10475h.f41898c;
            }
        } else {
            name = AbstractC10475h.f41898c;
        }
        String strM19777c = name.m19777c();
        if (interfaceC9209lMo14041j instanceof InterfaceC9197f0) {
            C10470c c10470c = ((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209lMo14041j)).f41696f;
            if (c10470c.f41884a.m19765c()) {
                return strM19777c;
            }
            return AbstractC12172v.m21692m(c10470c.f41884a.f41887a, '.', '/') + '/' + strM19777c;
        }
        InterfaceC9196f interfaceC9196f = interfaceC9209lMo14041j instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209lMo14041j : null;
        if (interfaceC9196f == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC9209lMo14041j + " for " + klass);
        }
        return m20492a(interfaceC9196f, typeMappingConfiguration) + '$' + strM19777c;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX INFO: renamed from: b */
    public static final Object m20493b(AbstractC7022x kotlinType, C7682u c7682u, Function3 writeGenericType) {
        AbstractC7022x abstractC7022x;
        C7682u c7682u2;
        Object objM20493b;
        List list;
        C7672k c7672k;
        boolean z9;
        AbstractC7010r abstractC7010rM15915g;
        C7668g c7668g = C7668g.f32124c;
        AbstractC6405j.m14278f(kotlinType, "kotlinType");
        AbstractC6405j.m14278f(writeGenericType, "writeGenericType");
        if (AbstractC11738h0.m21047i(kotlinType)) {
            C10424a0 c10424a0 = AbstractC8048r.f34106a;
            AbstractC11738h0.m21047i(kotlinType);
            AbstractC8039i abstractC8039iM21027e = AbstractC11732g6.m21027e(kotlinType);
            InterfaceC9542h annotations = kotlinType.getAnnotations();
            AbstractC7022x abstractC7022xM21044f = AbstractC11738h0.m21044f(kotlinType);
            List listM21042d = AbstractC11738h0.m21042d(kotlinType);
            List listM21045g = AbstractC11738h0.m21045g(kotlinType);
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21045g, 10));
            Iterator it = listM21045g.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC7007p0) it.next()).mo15190b());
            }
            C6993i0.f30074b.getClass();
            C6993i0 c6993i0 = C6993i0.f30075c;
            InterfaceC7001m0 interfaceC7001m0Mo13451s = AbstractC8048r.f34106a.mo13451s();
            AbstractC11738h0.m21046h(kotlinType);
            AbstractC7022x abstractC7022xMo15190b = ((AbstractC7007p0) AbstractC7332o.m15729Q(kotlinType.mo15166R())).mo15190b();
            AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
            return m20493b(AbstractC11738h0.m21040b(abstractC8039iM21027e, annotations, abstractC7022xM21044f, listM21042d, AbstractC7332o.m15745g0(arrayList, AbstractC6979c.m15159u(AbstractC7333p.m15779i(AbstractC11732g6.m21023a(abstractC7022xMo15190b)), c6993i0, interfaceC7001m0Mo13451s, false)), AbstractC11732g6.m21027e(kotlinType).m17094o(), false).mo14021u0(kotlinType.mo15124k0()), c7682u, writeGenericType);
        }
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(kotlinType);
        if (abstractC6977b0M15916h == null && ((abstractC7010rM15915g = AbstractC7399g.m15915g(kotlinType)) == null || (abstractC6977b0M15916h = AbstractC7399g.m15895Q(abstractC7010rM15915g)) == null)) {
            abstractC6977b0M15916h = AbstractC7399g.m15916h(kotlinType);
            AbstractC6405j.m14275c(abstractC6977b0M15916h);
        }
        InterfaceC7001m0 receiver = AbstractC7399g.m15904Z(abstractC6977b0M15916h);
        Object objM16206t0 = null;
        if (AbstractC7399g.m15880B(receiver)) {
            AbstractC6405j.m14278f(receiver, "$receiver");
            if (!(receiver instanceof InterfaceC7001m0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(ArcCommonLog.TAG_COMMA);
                throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb2).toString());
            }
            InterfaceC9203i interfaceC9203iMo13435f = receiver.mo13435f();
            AbstractC6405j.m14276d(interfaceC9203iMo13435f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            EnumC8042l enumC8042lM17078t = AbstractC8039i.m17078t((InterfaceC9196f) interfaceC9203iMo13435f);
            if (enumC8042lM17078t != null) {
                switch (AbstractC7674m.f32139a[enumC8042lM17078t.ordinal()]) {
                    case 1:
                        c7672k = AbstractC7673l.f32131a;
                        break;
                    case 2:
                        c7672k = AbstractC7673l.f32132b;
                        break;
                    case 3:
                        c7672k = AbstractC7673l.f32133c;
                        break;
                    case 4:
                        c7672k = AbstractC7673l.f32134d;
                        break;
                    case 5:
                        c7672k = AbstractC7673l.f32135e;
                        break;
                    case 6:
                        c7672k = AbstractC7673l.f32136f;
                        break;
                    case 7:
                        c7672k = AbstractC7673l.f32137g;
                        break;
                    case 8:
                        c7672k = AbstractC7673l.f32138h;
                        break;
                    default:
                        throw new C0436e0(7);
                }
                if (AbstractC7399g.m15889K(kotlinType)) {
                    z9 = true;
                } else {
                    C10470c ENHANCED_NULLABILITY_ANNOTATION = AbstractC4336w.f21657p;
                    AbstractC6405j.m14277e(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                    if (AbstractC7399g.m15932x(kotlinType, ENHANCED_NULLABILITY_ANNOTATION)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                objM16206t0 = AbstractC11737h.m21038a(c7672k, z9);
            } else {
                AbstractC6405j.m14278f(receiver, "$receiver");
                if (!(receiver instanceof InterfaceC7001m0)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(receiver);
                    sb3.append(ArcCommonLog.TAG_COMMA);
                    throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb3).toString());
                }
                InterfaceC9203i interfaceC9203iMo13435f2 = receiver.mo13435f();
                AbstractC6405j.m14276d(interfaceC9203iMo13435f2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                EnumC8042l enumC8042lM17077r = AbstractC8039i.m17077r((InterfaceC9196f) interfaceC9203iMo13435f2);
                if (enumC8042lM17077r != null) {
                    objM16206t0 = C7668g.m16204A("[" + EnumC3577c.m10795c(enumC8042lM17077r).m10796d());
                } else {
                    AbstractC6405j.m14278f(receiver, "$receiver");
                    if (!(receiver instanceof InterfaceC7001m0)) {
                        StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb4.append(receiver);
                        sb4.append(ArcCommonLog.TAG_COMMA);
                        throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb4).toString());
                    }
                    InterfaceC9203i interfaceC9203iMo13435f3 = receiver.mo13435f();
                    if (interfaceC9203iMo13435f3 != null && AbstractC8039i.m17074I(interfaceC9203iMo13435f3)) {
                        AbstractC6405j.m14278f(receiver, "$receiver");
                        if (!(receiver instanceof InterfaceC7001m0)) {
                            StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb5.append(receiver);
                            sb5.append(ArcCommonLog.TAG_COMMA);
                            throw new IllegalArgumentException(AbstractC2834b.m8498o(AbstractC6416u.f28156a, receiver.getClass(), sb5).toString());
                        }
                        InterfaceC9203i interfaceC9203iMo13435f4 = receiver.mo13435f();
                        AbstractC6405j.m14276d(interfaceC9203iMo13435f4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        C10471d c10471dM2947h = AbstractC1226e.m2947h((InterfaceC9196f) interfaceC9203iMo13435f4);
                        String str = C8708d.f36538a;
                        C10469b c10469bM17865f = C8708d.m17865f(c10471dM2947h);
                        if (c10469bM17865f != null) {
                            if (!c7682u.f32148d && ((list = C8708d.f36551n) == null || !list.isEmpty())) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        objM16206t0 = C7668g.m16206t0(C3576b.m10791e(c10469bM17865f));
                                        break;
                                    }
                                } while (!((C8707c) it2.next()).f36535a.equals(c10469bM17865f));
                            } else {
                                objM16206t0 = C7668g.m16206t0(C3576b.m10791e(c10469bM17865f));
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (objM16206t0 != null) {
            Object objM21038a = AbstractC11737h.m21038a(objM16206t0, c7682u.f32145a);
            writeGenericType.invoke(kotlinType, objM21038a, c7682u);
            return objM21038a;
        }
        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = kotlinType.mo15168i0();
        if (interfaceC7001m0Mo15168i0 instanceof C7020w) {
            C7020w c7020w = (C7020w) interfaceC7001m0Mo15168i0;
            AbstractC7022x abstractC7022x2 = c7020w.f30114a;
            if (abstractC7022x2 != null) {
                return m20493b(AbstractC11732g6.m21032j(abstractC7022x2), c7682u, writeGenericType);
            }
            LinkedHashSet types = c7020w.f30115b;
            AbstractC6405j.m14278f(types, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + AbstractC7332o.m15727O(types, null, null, null, null, 63));
        }
        InterfaceC9203i interfaceC9203iMo13435f5 = interfaceC7001m0Mo15168i0.mo13435f();
        if (interfaceC9203iMo13435f5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (C7694l.m16254f(interfaceC9203iMo13435f5)) {
            return C7668g.m16206t0("error/NonExistentClass");
        }
        boolean z11 = interfaceC9203iMo13435f5 instanceof InterfaceC9196f;
        if (z11 && AbstractC8039i.m17080y(kotlinType)) {
            if (kotlinType.mo15166R().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) kotlinType.mo15166R().get(0);
            AbstractC7022x abstractC7022xMo15190b2 = abstractC7007p0.mo15190b();
            AbstractC6405j.m14277e(abstractC7022xMo15190b2, "getType(...)");
            if (abstractC7007p0.mo15189a() == EnumC6981c1.IN_VARIANCE) {
                objM20493b = C7668g.m16206t0("java/lang/Object");
            } else {
                EnumC6981c1 enumC6981c1Mo15189a = abstractC7007p0.mo15189a();
                AbstractC6405j.m14277e(enumC6981c1Mo15189a, "getProjectionKind(...)");
                int i11 = AbstractC7681t.f32143a[enumC6981c1Mo15189a.ordinal()];
                if (i11 == 1 ? (c7682u2 = c7682u.f32149e) == null : !(i11 == 2 ? (c7682u2 = c7682u.f32150f) != null : (c7682u2 = c7682u.f32147c) != null)) {
                    c7682u2 = c7682u;
                }
                objM20493b = m20493b(abstractC7022xMo15190b2, c7682u2, writeGenericType);
            }
            return C7668g.m16204A("[" + C7668g.m16210z0((AbstractC7673l) objM20493b));
        }
        if (!z11) {
            if (interfaceC9203iMo13435f5 instanceof InterfaceC9224s0) {
                AbstractC7022x abstractC7022xM21028f = AbstractC11732g6.m21028f((InterfaceC9224s0) interfaceC9203iMo13435f5);
                if (kotlinType.mo15124k0()) {
                    abstractC7022xM21028f = AbstractC11732g6.m21030h(abstractC7022xM21028f);
                }
                return m20493b(abstractC7022xM21028f, c7682u, C10480c.f41931a);
            }
            if ((interfaceC9203iMo13435f5 instanceof InterfaceC9222r0) && c7682u.f32151g) {
                return m20493b(((C6228u) ((InterfaceC9222r0) interfaceC9203iMo13435f5)).m14051a1(), c7682u, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (AbstractC12142i.m21586b(interfaceC9203iMo13435f5) && !c7682u.f32146b && (abstractC7022x = (AbstractC7022x) AbstractC6979c.m15143e(new C7668g(), kotlinType, new HashSet())) != null) {
            return m20493b(abstractC7022x, new C7682u(c7682u.f32145a, true, c7682u.f32147c, c7682u.f32148d, c7682u.f32149e, c7682u.f32150f, c7682u.f32151g, c7682u.f32152h), writeGenericType);
        }
        InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC9203iMo13435f5;
        AbstractC6405j.m14277e(interfaceC9196f.mo16224a(), "getOriginal(...)");
        if (interfaceC9196f.mo13444f() == EnumC9199g.ENUM_ENTRY) {
            InterfaceC9209l interfaceC9209lMo14041j = interfaceC9196f.mo14041j();
            AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            interfaceC9196f = (InterfaceC9196f) interfaceC9209lMo14041j;
        }
        InterfaceC9196f interfaceC9196fMo16224a = interfaceC9196f.mo16224a();
        AbstractC6405j.m14277e(interfaceC9196fMo16224a, "getOriginal(...)");
        C7671j c7671jM16206t0 = C7668g.m16206t0(m20492a(interfaceC9196fMo16224a, c7668g));
        writeGenericType.invoke(kotlinType, c7671jM16206t0, c7682u);
        return c7671jM16206t0;
    }
}
