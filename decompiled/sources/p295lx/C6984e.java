package p295lx;

import androidx.fragment.app.C0436e0;
import aq.C0726b0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import mx.C7400h;
import mx.C7401i;
import mx.C7405m;
import mx.InterfaceC7394b;
import p130ex.C4353n;
import p251jx.C6228u;
import p271kx.C6455o;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p360ox.C8059a;
import p360ox.EnumC8060b;
import p360ox.EnumC8069k;
import p360ox.InterfaceC8061c;
import p360ox.InterfaceC8062d;
import p360ox.InterfaceC8063e;
import p360ox.InterfaceC8065g;
import p360ox.InterfaceC8066h;
import p379px.C8347a;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9224s0;
import p488uv.AbstractC10433f;
import p488uv.AbstractC10447m;
import p488uv.C10431e;
import p488uv.C10452o0;
import p490ux.AbstractC10488k;
import p490ux.C10482e;
import p490ux.C10485h;
import p545x9.AbstractC11711e9;
import p545x9.AbstractC11750i0;
import sv.InterfaceC9535a;
import sv.InterfaceC9536b;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: lx.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6984e {

    /* JADX INFO: renamed from: a */
    public static final C6984e f30058a = new C6984e();

    /* JADX INFO: renamed from: b */
    public static final boolean m15171b(InterfaceC7394b c11, InterfaceC8063e interfaceC8063e) {
        AbstractC6405j.m14278f(c11, "c");
        if (!c11.mo15865q0(interfaceC8063e)) {
            if (!(interfaceC8063e instanceof InterfaceC8061c)) {
                return false;
            }
            C7401i c7401iMo15860o = c11.mo15860o((InterfaceC8061c) interfaceC8063e);
            AbstractC6405j.m14278f(c7401iMo15860o, "<this>");
            InterfaceC8062d interfaceC8062dM21061c = AbstractC11750i0.m21061c(c11, c11.mo15844g(c7401iMo15860o));
            if (interfaceC8062dM21061c == null || !c11.mo15865q0(c11.mo15863p0(interfaceC8062dM21061c))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m15172c(InterfaceC7394b c11, C6999l0 c6999l0, InterfaceC8063e interfaceC8063e, InterfaceC8063e interfaceC8063e2, boolean z9) {
        AbstractC6405j.m14278f(c11, "c");
        Collection<InterfaceC8062d> collectionMo15849i0 = c11.mo15849i0(interfaceC8063e);
        if ((collectionMo15849i0 instanceof Collection) && collectionMo15849i0.isEmpty()) {
            return false;
        }
        for (InterfaceC8062d interfaceC8062d : collectionMo15849i0) {
            if (AbstractC6405j.m14274b(AbstractC11750i0.m21065g(c11, interfaceC8062d), AbstractC11750i0.m21066h(c11, interfaceC8063e2))) {
                return true;
            }
            if (z9 && m15179n(f30058a, c6999l0, interfaceC8063e2, interfaceC8062d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static List m15173d(C6999l0 c6999l0, InterfaceC7394b c11, InterfaceC8063e interfaceC8063e, InterfaceC8066h interfaceC8066h) {
        AbstractC6979c abstractC6979cMo15853k0;
        C6997k0 c6997k0 = C6997k0.f30080c;
        AbstractC6405j.m14278f(c11, "c");
        c11.mo15831X(interfaceC8063e, interfaceC8066h);
        if (c11.mo15836b(interfaceC8066h) || !c11.mo15871u(interfaceC8063e)) {
            if (!c11.mo15810C(interfaceC8066h)) {
                C10482e c10482e = new C10482e();
                c6999l0.m15206c();
                InterfaceC7394b interfaceC7394b = c6999l0.f30086c;
                ArrayDeque arrayDeque = c6999l0.f30090g;
                AbstractC6405j.m14275c(arrayDeque);
                C10485h c10485h = c6999l0.f30091h;
                AbstractC6405j.m14275c(c10485h);
                arrayDeque.push(interfaceC8063e);
                while (!arrayDeque.isEmpty()) {
                    InterfaceC8063e interfaceC8063e2 = (InterfaceC8063e) arrayDeque.pop();
                    AbstractC6405j.m14275c(interfaceC8063e2);
                    if (c10485h.add(interfaceC8063e2)) {
                        InterfaceC8063e interfaceC8063eMo15820M = c11.mo15820M(interfaceC8063e2, EnumC8060b.FOR_SUBTYPING);
                        if (interfaceC8063eMo15820M == null) {
                            interfaceC8063eMo15820M = interfaceC8063e2;
                        }
                        if (c11.mo15813F(AbstractC11750i0.m21066h(c11, interfaceC8063eMo15820M), interfaceC8066h)) {
                            c10482e.add(interfaceC8063eMo15820M);
                            abstractC6979cMo15853k0 = c6997k0;
                        } else {
                            abstractC6979cMo15853k0 = c11.mo15874x(interfaceC8063eMo15820M) == 0 ? C6997k0.f30079b : interfaceC7394b.mo15853k0(interfaceC8063eMo15820M);
                        }
                        if (abstractC6979cMo15853k0.equals(c6997k0)) {
                            abstractC6979cMo15853k0 = null;
                        }
                        if (abstractC6979cMo15853k0 != null) {
                            Iterator it = interfaceC7394b.mo15845g0(interfaceC7394b.mo15861o0(interfaceC8063e2)).iterator();
                            while (it.hasNext()) {
                                arrayDeque.add(abstractC6979cMo15853k0.mo15165E(c6999l0, (InterfaceC8062d) it.next()));
                            }
                        }
                    }
                }
                c6999l0.m15204a();
                return c10482e;
            }
            if (c11.mo15813F(AbstractC11750i0.m21066h(c11, interfaceC8063e), interfaceC8066h)) {
                AbstractC6977b0 abstractC6977b0Mo15820M = c11.mo15820M(interfaceC8063e, EnumC8060b.FOR_SUBTYPING);
                if (abstractC6977b0Mo15820M != null) {
                    interfaceC8063e = abstractC6977b0Mo15820M;
                }
                return AbstractC7333p.m15779i(interfaceC8063e);
            }
        }
        return C7339v.f30921a;
    }

    /* JADX INFO: renamed from: e */
    public static List m15174e(C6999l0 c6999l0, InterfaceC7394b interfaceC7394b, InterfaceC8063e interfaceC8063e, InterfaceC8066h interfaceC8066h) {
        List listM15173d = m15173d(c6999l0, interfaceC7394b, interfaceC8063e, interfaceC8066h);
        if (listM15173d.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM15173d) {
                InterfaceC8065g interfaceC8065gM21059a = AbstractC11750i0.m21059a(interfaceC7394b, (InterfaceC8063e) obj);
                int iMo15876z = interfaceC7394b.mo15876z(interfaceC8065gM21059a);
                int i11 = 0;
                while (true) {
                    if (i11 >= iMo15876z) {
                        arrayList.add(obj);
                        break;
                    }
                    InterfaceC8062d interfaceC8062dM21061c = AbstractC11750i0.m21061c(interfaceC7394b, interfaceC7394b.mo15835a0(interfaceC8065gM21059a, i11));
                    if ((interfaceC8062dM21061c != null ? interfaceC7394b.mo15814G(interfaceC8062dM21061c) : null) != null) {
                        break;
                    }
                    i11++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return listM15173d;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m15175h(C6999l0 c6999l0, InterfaceC8062d a11, InterfaceC8062d b9) {
        AbstractC6405j.m14278f(a11, "a");
        AbstractC6405j.m14278f(b9, "b");
        InterfaceC7394b interfaceC7394b = c6999l0.f30086c;
        if (a11 == b9) {
            return true;
        }
        if (m15177l(interfaceC7394b, a11) && m15177l(interfaceC7394b, b9)) {
            AbstractC6978b1 abstractC6978b1M15207d = c6999l0.m15207d(c6999l0.m15208e(a11));
            AbstractC6978b1 abstractC6978b1M15207d2 = c6999l0.m15207d(c6999l0.m15208e(b9));
            AbstractC6977b0 abstractC6977b0Mo15823P = interfaceC7394b.mo15823P(abstractC6978b1M15207d);
            if (!interfaceC7394b.mo15813F(interfaceC7394b.mo15819L(abstractC6978b1M15207d), interfaceC7394b.mo15819L(abstractC6978b1M15207d2))) {
                return false;
            }
            if (interfaceC7394b.mo15874x(abstractC6977b0Mo15823P) == 0) {
                return interfaceC7394b.mo15815H(abstractC6978b1M15207d) || interfaceC7394b.mo15815H(abstractC6978b1M15207d2) || interfaceC7394b.mo15837b0(abstractC6977b0Mo15823P) == interfaceC7394b.mo15837b0(interfaceC7394b.mo15823P(abstractC6978b1M15207d2));
            }
        }
        C6984e c6984e = f30058a;
        return m15179n(c6984e, c6999l0, a11, b9) && m15179n(c6984e, c6999l0, b9, a11);
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC9224s0 m15176k(InterfaceC7394b c11, InterfaceC8062d interfaceC8062d, InterfaceC8063e interfaceC8063e) {
        InterfaceC8062d interfaceC8062dM21061c;
        AbstractC6405j.m14278f(c11, "c");
        int iMo15874x = c11.mo15874x(interfaceC8062d);
        int i11 = 0;
        while (true) {
            if (i11 >= iMo15874x) {
                return null;
            }
            AbstractC7007p0 abstractC7007p0Mo15824Q = c11.mo15824Q(interfaceC8062d, i11);
            AbstractC6405j.m14278f(abstractC7007p0Mo15824Q, "<this>");
            AbstractC7007p0 abstractC7007p0 = c11.mo15852k(abstractC7007p0Mo15824Q) ? null : abstractC7007p0Mo15824Q;
            if (abstractC7007p0 != null && (interfaceC8062dM21061c = AbstractC11750i0.m21061c(c11, abstractC7007p0)) != null) {
                boolean z9 = c11.mo15818K(AbstractC11750i0.m21063e(c11, interfaceC8062dM21061c)) && c11.mo15818K(AbstractC11750i0.m21063e(c11, interfaceC8063e));
                if (interfaceC8062dM21061c.equals(interfaceC8063e) || (z9 && AbstractC6405j.m14274b(AbstractC11750i0.m21065g(c11, interfaceC8062dM21061c), AbstractC11750i0.m21065g(c11, interfaceC8063e)))) {
                    InterfaceC8066h interfaceC8066hM21065g = AbstractC11750i0.m21065g(c11, interfaceC8062d);
                    AbstractC6405j.m14278f(interfaceC8066hM21065g, "<this>");
                    return c11.mo15816I(interfaceC8066hM21065g, i11);
                }
                InterfaceC9224s0 interfaceC9224s0M15176k = m15176k(c11, interfaceC8062dM21061c, interfaceC8063e);
                if (interfaceC9224s0M15176k != null) {
                    return interfaceC9224s0M15176k;
                }
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m15177l(InterfaceC7394b interfaceC7394b, InterfaceC8062d interfaceC8062d) {
        InterfaceC8066h interfaceC8066hM21065g = AbstractC11750i0.m21065g(interfaceC7394b, interfaceC8062d);
        AbstractC6405j.m14278f(interfaceC8066hM21065g, "<this>");
        if (!interfaceC7394b.mo15841e0(interfaceC8066hM21065g)) {
            return false;
        }
        interfaceC7394b.mo15847h0(interfaceC8062d);
        return (interfaceC7394b.mo15834a(interfaceC8062d) || interfaceC7394b.mo15812E(interfaceC8062d) || interfaceC7394b.mo15854l(interfaceC8062d)) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m15178m(C6999l0 c6999l0, InterfaceC7394b c11, InterfaceC8065g capturedSubArguments, InterfaceC8063e interfaceC8063e) {
        boolean zM15175h;
        AbstractC6405j.m14278f(c11, "c");
        AbstractC6405j.m14278f(capturedSubArguments, "capturedSubArguments");
        InterfaceC8066h interfaceC8066hM21066h = AbstractC11750i0.m21066h(c11, interfaceC8063e);
        int iMo15876z = c11.mo15876z(capturedSubArguments);
        int iM21064f = AbstractC11750i0.m21064f(c11, interfaceC8066hM21066h);
        if (iMo15876z == iM21064f && iMo15876z == c11.mo15874x(interfaceC8063e)) {
            for (int i11 = 0; i11 < iM21064f; i11++) {
                AbstractC7007p0 abstractC7007p0Mo15824Q = c11.mo15824Q(interfaceC8063e, i11);
                InterfaceC8062d interfaceC8062dM21061c = AbstractC11750i0.m21061c(c11, abstractC7007p0Mo15824Q);
                if (interfaceC8062dM21061c != null) {
                    AbstractC7007p0 abstractC7007p0Mo15835a0 = c11.mo15835a0(capturedSubArguments, i11);
                    AbstractC6405j.m14278f(abstractC7007p0Mo15835a0, "<this>");
                    c11.mo15842f(abstractC7007p0Mo15835a0);
                    EnumC8069k enumC8069k = EnumC8069k.INV;
                    InterfaceC8062d interfaceC8062dM21061c2 = AbstractC11750i0.m21061c(c11, abstractC7007p0Mo15835a0);
                    AbstractC6405j.m14275c(interfaceC8062dM21061c2);
                    EnumC8069k declared = c11.mo15825R(c11.mo15816I(interfaceC8066hM21066h, i11));
                    EnumC8069k useSite = c11.mo15842f(abstractC7007p0Mo15824Q);
                    AbstractC6405j.m14278f(declared, "declared");
                    AbstractC6405j.m14278f(useSite, "useSite");
                    if (declared == enumC8069k) {
                        declared = useSite;
                    } else if (useSite != enumC8069k && declared != useSite) {
                        declared = null;
                    }
                    if (declared == null) {
                        return c6999l0.f30084a;
                    }
                    if (declared == enumC8069k) {
                        m15180o(c11, interfaceC8062dM21061c2, interfaceC8062dM21061c);
                        m15180o(c11, interfaceC8062dM21061c, interfaceC8062dM21061c2);
                    }
                    int i12 = c6999l0.f30089f;
                    if (i12 > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + interfaceC8062dM21061c2).toString());
                    }
                    c6999l0.f30089f = i12 + 1;
                    int i13 = AbstractC6982d.f30055a[declared.ordinal()];
                    if (i13 != 1) {
                        C6984e c6984e = f30058a;
                        if (i13 == 2) {
                            zM15175h = m15179n(c6984e, c6999l0, interfaceC8062dM21061c2, interfaceC8062dM21061c);
                        } else {
                            if (i13 != 3) {
                                throw new C0436e0(7);
                            }
                            zM15175h = m15179n(c6984e, c6999l0, interfaceC8062dM21061c, interfaceC8062dM21061c2);
                        }
                    } else {
                        zM15175h = m15175h(c6999l0, interfaceC8062dM21061c2, interfaceC8062dM21061c);
                    }
                    c6999l0.f30089f--;
                    if (!zM15175h) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m15179n(C6984e c6984e, C6999l0 c6999l0, InterfaceC8062d subType, InterfaceC8062d superType) {
        AbstractC6405j.m14278f(subType, "subType");
        AbstractC6405j.m14278f(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (!c6999l0.m15205b(subType, superType)) {
            return false;
        }
        return f30058a.m15183f(c6999l0, c6999l0.f30086c, subType, superType);
    }

    /* JADX INFO: renamed from: o */
    public static void m15180o(InterfaceC7394b interfaceC7394b, InterfaceC8062d interfaceC8062d, InterfaceC8062d interfaceC8062d2) {
        InterfaceC8063e interfaceC8063eM21060b = AbstractC11750i0.m21060b(interfaceC7394b, interfaceC8062d);
        if (interfaceC8063eM21060b instanceof InterfaceC8061c) {
            InterfaceC8061c interfaceC8061c = (InterfaceC8061c) interfaceC8063eM21060b;
            if (interfaceC7394b.mo15850j(interfaceC8061c)) {
                return;
            }
            C7401i c7401iMo15860o = interfaceC7394b.mo15860o(interfaceC8061c);
            AbstractC6405j.m14278f(c7401iMo15860o, "<this>");
            AbstractC7007p0 abstractC7007p0Mo15844g = interfaceC7394b.mo15844g(c7401iMo15860o);
            AbstractC6405j.m14278f(abstractC7007p0Mo15844g, "<this>");
            if (interfaceC7394b.mo15852k(abstractC7007p0Mo15844g) && interfaceC7394b.mo15851j0(interfaceC8061c) == EnumC8060b.FOR_SUBTYPING) {
                AbstractC11750i0.m21065g(interfaceC7394b, interfaceC8062d2);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static C7000m m15181p(AbstractC6978b1 type, boolean z9) {
        boolean zM15230e;
        AbstractC6405j.m14278f(type, "type");
        if (type instanceof C7000m) {
            return (C7000m) type;
        }
        type.mo15168i0();
        if ((type.mo15168i0().mo13435f() instanceof InterfaceC9224s0) || (type instanceof C7400h)) {
            InterfaceC9203i interfaceC9203iMo13435f = type.mo15168i0().mo13435f();
            C10452o0 c10452o0 = interfaceC9203iMo13435f instanceof C10452o0 ? (C10452o0) interfaceC9203iMo13435f : null;
            zM15230e = true;
            if (c10452o0 == null || c10452o0.f41784Y) {
                zM15230e = (z9 && (type.mo15168i0().mo13435f() instanceof InterfaceC9224s0)) ? AbstractC7027z0.m15230e(type) : true ^ AbstractC6979c.m15146h(C7405m.f31036a.m15939c(), AbstractC6979c.m15151m(type), C6997k0.f30079b);
            }
        } else {
            zM15230e = false;
        }
        if (!zM15230e) {
            return null;
        }
        if (type instanceof AbstractC7010r) {
            AbstractC7010r abstractC7010r = (AbstractC7010r) type;
            AbstractC6405j.m14274b(abstractC7010r.f30101b.mo15168i0(), abstractC7010r.f30102c.mo15168i0());
        }
        return new C7000m(AbstractC6979c.m15151m(type).mo14021u0(false), z9);
    }

    /* JADX INFO: renamed from: a */
    public void m15182a(InterfaceC9542h interfaceC9542h, InterfaceC9542h interfaceC9542h2) {
        HashSet hashSet = new HashSet();
        Iterator it = interfaceC9542h.iterator();
        while (it.hasNext()) {
            hashSet.add(((InterfaceC9536b) it.next()).mo12356a());
        }
        Iterator it2 = interfaceC9542h2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(((InterfaceC9536b) it2.next()).mo12356a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x022d  */
    /* JADX WARN: Code duplicated, block: B:161:0x028c  */
    /* JADX WARN: Code duplicated, block: B:211:0x038a  */
    /* JADX WARN: Code duplicated, block: B:214:0x039b  */
    /* JADX WARN: Code duplicated, block: B:218:0x03a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:221:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:226:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:228:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:231:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:233:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:236:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:244:0x044c  */
    /* JADX WARN: Code duplicated, block: B:254:0x0471  */
    /* JADX WARN: Code duplicated, block: B:259:0x0485  */
    /* JADX WARN: Code duplicated, block: B:261:0x0494  */
    /* JADX WARN: Code duplicated, block: B:263:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:265:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:268:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:271:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:275:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:276:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:280:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:286:0x0501  */
    /* JADX WARN: Code duplicated, block: B:290:0x051c A[LOOP:7: B:284:0x04fb->B:290:0x051c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:306:0x039c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0411 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x047a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x046b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x04ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0518 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x04c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x04c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:? A[LOOP:12: B:40:0x00bc->B:343:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:? A[LOOP:13: B:56:0x0100->B:346:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0106  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:63:0x0117  */
    /* JADX WARN: Code duplicated, block: B:66:0x0124  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [mx.b] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX INFO: renamed from: f */
    public boolean m15183f(C6999l0 c6999l0, InterfaceC7394b interfaceC7394b, InterfaceC8062d interfaceC8062d, InterfaceC8062d interfaceC8062d2) {
        Boolean boolValueOf;
        Boolean bool;
        boolean z9;
        List<InterfaceC8063e> listM15173d;
        C6997k0 c6997k0;
        ArrayList<InterfaceC8063e> arrayList;
        int i11;
        int size;
        InterfaceC8066h interfaceC8066hM21066h;
        InterfaceC8066h interfaceC8066hM21066h2;
        ArrayDeque arrayDeque;
        C10485h c10485h;
        InterfaceC8063e interfaceC8063e;
        C6997k0 c6997k1;
        Iterator it;
        InterfaceC8063e interfaceC8063eMo15165E;
        InterfaceC8066h interfaceC8066hM21066h3;
        C8059a c8059a;
        int iM21064f;
        boolean z11;
        ?? r11;
        boolean zM15178m;
        boolean z12;
        int i12;
        boolean z13;
        AbstractC7007p0 abstractC7007p0Mo15867r0;
        InterfaceC8062d interfaceC8062dM21061c;
        InterfaceC8063e interfaceC8063eM21060b;
        InterfaceC8066h interfaceC8066hM21066h4;
        InterfaceC8066h interfaceC8066hM21066h5;
        InterfaceC9224s0 interfaceC9224s0M15176k;
        Collection collectionMo15845g0;
        Iterator it2;
        Collection collectionMo15845g1;
        Iterator it3;
        boolean z14;
        AbstractC6978b1 abstractC6978b1M15207d = c6999l0.m15207d(c6999l0.m15208e(interfaceC8062d));
        AbstractC6978b1 abstractC6978b1M15207d2 = c6999l0.m15207d(c6999l0.m15208e(interfaceC8062d2));
        InterfaceC8063e interfaceC8063eM21063e = AbstractC11750i0.m21063e(interfaceC7394b, abstractC6978b1M15207d);
        AbstractC6405j.m14278f(abstractC6978b1M15207d2, "<this>");
        AbstractC6977b0 abstractC6977b0Mo15863p0 = interfaceC7394b.mo15863p0(abstractC6978b1M15207d2);
        boolean z15 = true;
        boolean z16 = false;
        if (!interfaceC7394b.mo15870t(interfaceC8063eM21063e) && !interfaceC7394b.mo15870t(abstractC6977b0Mo15863p0)) {
            interfaceC7394b.mo15826S(interfaceC8063eM21063e);
            interfaceC7394b.mo15832Y(interfaceC8063eM21063e);
            interfaceC7394b.mo15832Y(abstractC6977b0Mo15863p0);
            InterfaceC8061c interfaceC8061cMo15809B = interfaceC7394b.mo15809B(abstractC6977b0Mo15863p0);
            InterfaceC8062d interfaceC8062dMo15869s0 = interfaceC8061cMo15809B != null ? interfaceC7394b.mo15869s0(interfaceC8061cMo15809B) : null;
            if (interfaceC8061cMo15809B == null || interfaceC8062dMo15869s0 == null) {
                interfaceC8066hM21066h4 = AbstractC11750i0.m21066h(interfaceC7394b, abstractC6977b0Mo15863p0);
                AbstractC6405j.m14278f(interfaceC8066hM21066h4, "<this>");
                if (interfaceC7394b.mo15856m(interfaceC8066hM21066h4)) {
                    AbstractC11750i0.m21062d(interfaceC7394b, abstractC6977b0Mo15863p0);
                    collectionMo15845g1 = interfaceC7394b.mo15845g0(interfaceC8066hM21066h4);
                    if (!(collectionMo15845g1 instanceof Collection) && collectionMo15845g1.isEmpty()) {
                        z14 = true;
                        break;
                    }
                    it3 = collectionMo15845g1.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z14 = true;
                            break;
                        }
                        if (!m15179n(f30058a, c6999l0, interfaceC8063eM21063e, (InterfaceC8062d) it3.next())) {
                            z14 = false;
                            break;
                        }
                    }
                    boolValueOf = Boolean.valueOf(z14);
                } else {
                    interfaceC8066hM21066h5 = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eM21063e);
                    if (interfaceC8063eM21063e instanceof InterfaceC8061c) {
                        interfaceC9224s0M15176k = m15176k(interfaceC7394b, abstractC6977b0Mo15863p0, interfaceC8063eM21063e);
                        if (interfaceC9224s0M15176k == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = null;
                        }
                    } else {
                        AbstractC6405j.m14278f(interfaceC8066hM21066h5, "<this>");
                        if (interfaceC7394b.mo15856m(interfaceC8066hM21066h5)) {
                            collectionMo15845g0 = interfaceC7394b.mo15845g0(interfaceC8066hM21066h5);
                            if ((collectionMo15845g0 instanceof Collection) || !collectionMo15845g0.isEmpty()) {
                                it2 = collectionMo15845g0.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        interfaceC9224s0M15176k = m15176k(interfaceC7394b, abstractC6977b0Mo15863p0, interfaceC8063eM21063e);
                                        if (interfaceC9224s0M15176k == null && interfaceC7394b.mo15875y(interfaceC9224s0M15176k, AbstractC11750i0.m21066h(interfaceC7394b, abstractC6977b0Mo15863p0))) {
                                            boolValueOf = Boolean.TRUE;
                                        }
                                    } else if (!(((InterfaceC8062d) it2.next()) instanceof InterfaceC8061c)) {
                                    }
                                }
                            } else {
                                interfaceC9224s0M15176k = m15176k(interfaceC7394b, abstractC6977b0Mo15863p0, interfaceC8063eM21063e);
                                if (interfaceC9224s0M15176k == null) {
                                }
                            }
                        }
                        boolValueOf = null;
                    }
                }
            } else {
                if (AbstractC11750i0.m21062d(interfaceC7394b, abstractC6977b0Mo15863p0)) {
                    interfaceC8062dMo15869s0 = interfaceC7394b.mo15838c0(interfaceC8062dMo15869s0);
                } else if (interfaceC7394b.mo15830W(abstractC6977b0Mo15863p0)) {
                    interfaceC8062dMo15869s0 = interfaceC7394b.mo15862p(interfaceC8062dMo15869s0);
                }
                int i13 = AbstractC6982d.f30056b[EnumC6995j0.CHECK_SUBTYPE_AND_LOWER.ordinal()];
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            throw new C0436e0(7);
                        }
                    } else if (m15179n(this, c6999l0, interfaceC8063eM21063e, interfaceC8062dMo15869s0)) {
                        boolValueOf = Boolean.TRUE;
                    }
                    interfaceC8066hM21066h4 = AbstractC11750i0.m21066h(interfaceC7394b, abstractC6977b0Mo15863p0);
                    AbstractC6405j.m14278f(interfaceC8066hM21066h4, "<this>");
                    if (interfaceC7394b.mo15856m(interfaceC8066hM21066h4)) {
                        AbstractC11750i0.m21062d(interfaceC7394b, abstractC6977b0Mo15863p0);
                        collectionMo15845g1 = interfaceC7394b.mo15845g0(interfaceC8066hM21066h4);
                        if (!(collectionMo15845g1 instanceof Collection)) {
                            it3 = collectionMo15845g1.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z14 = true;
                                    break;
                                }
                                if (!m15179n(f30058a, c6999l0, interfaceC8063eM21063e, (InterfaceC8062d) it3.next())) {
                                    z14 = false;
                                    break;
                                }
                            }
                        } else {
                            it3 = collectionMo15845g1.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z14 = true;
                                    break;
                                }
                                if (!m15179n(f30058a, c6999l0, interfaceC8063eM21063e, (InterfaceC8062d) it3.next())) {
                                    z14 = false;
                                    break;
                                }
                            }
                        }
                        boolValueOf = Boolean.valueOf(z14);
                    } else {
                        interfaceC8066hM21066h5 = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eM21063e);
                        if (interfaceC8063eM21063e instanceof InterfaceC8061c) {
                            AbstractC6405j.m14278f(interfaceC8066hM21066h5, "<this>");
                            if (interfaceC7394b.mo15856m(interfaceC8066hM21066h5)) {
                                collectionMo15845g0 = interfaceC7394b.mo15845g0(interfaceC8066hM21066h5);
                                if (collectionMo15845g0 instanceof Collection) {
                                    it2 = collectionMo15845g0.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            interfaceC9224s0M15176k = m15176k(interfaceC7394b, abstractC6977b0Mo15863p0, interfaceC8063eM21063e);
                                            if (interfaceC9224s0M15176k == null) {
                                            }
                                        } else if (!(((InterfaceC8062d) it2.next()) instanceof InterfaceC8061c)) {
                                        }
                                    }
                                } else {
                                    it2 = collectionMo15845g0.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            interfaceC9224s0M15176k = m15176k(interfaceC7394b, abstractC6977b0Mo15863p0, interfaceC8063eM21063e);
                                            if (interfaceC9224s0M15176k == null) {
                                            }
                                        } else if (!(((InterfaceC8062d) it2.next()) instanceof InterfaceC8061c)) {
                                        }
                                    }
                                }
                            }
                            boolValueOf = null;
                        } else {
                            interfaceC9224s0M15176k = m15176k(interfaceC7394b, abstractC6977b0Mo15863p0, interfaceC8063eM21063e);
                            if (interfaceC9224s0M15176k == null) {
                                boolValueOf = null;
                            } else {
                                boolValueOf = null;
                            }
                        }
                    }
                } else {
                    boolValueOf = Boolean.valueOf(m15179n(this, c6999l0, interfaceC8063eM21063e, interfaceC8062dMo15869s0));
                }
            }
        } else if (c6999l0.f30084a) {
            boolValueOf = Boolean.TRUE;
        } else if (!AbstractC11750i0.m21062d(interfaceC7394b, interfaceC8063eM21063e) || AbstractC11750i0.m21062d(interfaceC7394b, abstractC6977b0Mo15863p0)) {
            AbstractC6977b0 a11 = interfaceC7394b.mo15866r(interfaceC8063eM21063e);
            AbstractC6977b0 b9 = interfaceC7394b.mo15866r(abstractC6977b0Mo15863p0);
            AbstractC6405j.m14278f(a11, "a");
            AbstractC6405j.m14278f(b9, "b");
            boolValueOf = Boolean.valueOf(AbstractC6979c.m15164z(interfaceC7394b, a11, b9));
        } else {
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        InterfaceC8063e interfaceC8063eM21063e2 = AbstractC11750i0.m21063e(interfaceC7394b, abstractC6978b1M15207d);
        AbstractC6977b0 abstractC6977b0Mo15863p1 = interfaceC7394b.mo15863p0(abstractC6978b1M15207d2);
        C6997k0 c6997k2 = C6997k0.f30080c;
        C6997k0 c6997k3 = C6997k0.f30079b;
        InterfaceC7394b interfaceC7394b2 = c6999l0.f30086c;
        if (!interfaceC7394b2.mo15837b0(abstractC6977b0Mo15863p1) && !interfaceC7394b2.mo15812E(interfaceC8063eM21063e2) && !interfaceC7394b2.mo15830W(interfaceC8063eM21063e2) && ((!(interfaceC8063eM21063e2 instanceof InterfaceC8061c) || !interfaceC7394b2.mo15858n((InterfaceC8061c) interfaceC8063eM21063e2)) && !AbstractC6979c.m15146h(c6999l0, interfaceC8063eM21063e2, c6997k3))) {
            if (interfaceC7394b2.mo15830W(abstractC6977b0Mo15863p1) || AbstractC6979c.m15146h(c6999l0, abstractC6977b0Mo15863p1, C6997k0.f30081d) || interfaceC7394b2.mo15871u(interfaceC8063eM21063e2)) {
                return false;
            }
            InterfaceC7001m0 end = interfaceC7394b2.mo15861o0(abstractC6977b0Mo15863p1);
            AbstractC6405j.m14278f(end, "end");
            if (!AbstractC6979c.m15148j(c6999l0, interfaceC8063eM21063e2, end)) {
                c6999l0.m15206c();
                ArrayDeque arrayDeque2 = c6999l0.f30090g;
                AbstractC6405j.m14275c(arrayDeque2);
                C10485h c10485h2 = c6999l0.f30091h;
                AbstractC6405j.m14275c(c10485h2);
                arrayDeque2.push(interfaceC8063eM21063e2);
                loop0: while (true) {
                    if (arrayDeque2.isEmpty()) {
                        c6999l0.m15204a();
                        return false;
                    }
                    InterfaceC8063e interfaceC8063e2 = (InterfaceC8063e) arrayDeque2.pop();
                    AbstractC6405j.m14275c(interfaceC8063e2);
                    if (c10485h2.add(interfaceC8063e2)) {
                        C6997k0 c6997k4 = interfaceC7394b2.mo15837b0(interfaceC8063e2) ? c6997k2 : c6997k3;
                        if (c6997k4.equals(c6997k2)) {
                            c6997k4 = null;
                        }
                        if (c6997k4 == null) {
                            continue;
                        } else {
                            Iterator it4 = interfaceC7394b2.mo15845g0(interfaceC7394b2.mo15861o0(interfaceC8063e2)).iterator();
                            while (it4.hasNext()) {
                                InterfaceC8063e interfaceC8063eMo15165E2 = c6997k4.mo15165E(c6999l0, (InterfaceC8062d) it4.next());
                                if (AbstractC6979c.m15148j(c6999l0, interfaceC8063eMo15165E2, end)) {
                                    c6999l0.m15204a();
                                    break loop0;
                                }
                                arrayDeque2.add(interfaceC8063eMo15165E2);
                            }
                        }
                    }
                }
            }
        }
        if (!interfaceC7394b.mo15865q0(interfaceC8063eM21063e2) && !interfaceC7394b.mo15865q0(abstractC6977b0Mo15863p1)) {
            bool = null;
        } else if (m15171b(interfaceC7394b, interfaceC8063eM21063e2) && m15171b(interfaceC7394b, abstractC6977b0Mo15863p1)) {
            bool = Boolean.TRUE;
        } else if (interfaceC7394b.mo15865q0(interfaceC8063eM21063e2)) {
            if (m15172c(interfaceC7394b, c6999l0, interfaceC8063eM21063e2, abstractC6977b0Mo15863p1, false)) {
                bool = Boolean.TRUE;
            } else {
                bool = null;
            }
        } else if (interfaceC7394b.mo15865q0(abstractC6977b0Mo15863p1)) {
            InterfaceC8066h interfaceC8066hM21066h6 = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eM21063e2);
            if (interfaceC8066hM21066h6 instanceof C7020w) {
                Collection collectionMo15845g2 = interfaceC7394b.mo15845g0(interfaceC8066hM21066h6);
                if (!(collectionMo15845g2 instanceof Collection) || !collectionMo15845g2.isEmpty()) {
                    Iterator it5 = collectionMo15845g2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            InterfaceC8063e interfaceC8063eM21060b2 = AbstractC11750i0.m21060b(interfaceC7394b, (InterfaceC8062d) it5.next());
                            if (interfaceC8063eM21060b2 == null || !interfaceC7394b.mo15865q0(interfaceC8063eM21060b2)) {
                            }
                        } else if (!m15172c(interfaceC7394b, c6999l0, abstractC6977b0Mo15863p1, interfaceC8063eM21063e2, true)) {
                            bool = null;
                        }
                    }
                } else if (!m15172c(interfaceC7394b, c6999l0, abstractC6977b0Mo15863p1, interfaceC8063eM21063e2, true)) {
                    bool = null;
                }
            } else if (!m15172c(interfaceC7394b, c6999l0, abstractC6977b0Mo15863p1, interfaceC8063eM21063e2, true)) {
                bool = null;
            }
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        InterfaceC8066h superConstructor = AbstractC11750i0.m21066h(interfaceC7394b, abstractC6977b0Mo15863p1);
        if (!interfaceC7394b.mo15813F(AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eM21063e2), superConstructor) || AbstractC11750i0.m21064f(interfaceC7394b, superConstructor) != 0) {
            InterfaceC8066h interfaceC8066hM21066h7 = AbstractC11750i0.m21066h(interfaceC7394b, abstractC6977b0Mo15863p1);
            AbstractC6405j.m14278f(interfaceC8066hM21066h7, "<this>");
            if (!interfaceC7394b.mo15873w(interfaceC8066hM21066h7)) {
                AbstractC6405j.m14278f(superConstructor, "superConstructor");
                if (!interfaceC7394b2.mo15871u(interfaceC8063eM21063e2)) {
                    if (interfaceC7394b2.mo15836b(superConstructor) || interfaceC7394b2.mo15868s(superConstructor)) {
                        C10482e<InterfaceC8063e> c10482e = new C10482e();
                        c6999l0.m15206c();
                        ArrayDeque arrayDeque3 = c6999l0.f30090g;
                        AbstractC6405j.m14275c(arrayDeque3);
                        C10485h c10485h3 = c6999l0.f30091h;
                        AbstractC6405j.m14275c(c10485h3);
                        arrayDeque3.push(interfaceC8063eM21063e2);
                        while (!arrayDeque3.isEmpty()) {
                            InterfaceC8063e interfaceC8063e3 = (InterfaceC8063e) arrayDeque3.pop();
                            AbstractC6405j.m14275c(interfaceC8063e3);
                            if (c10485h3.add(interfaceC8063e3)) {
                                if (interfaceC7394b2.mo15871u(interfaceC8063e3)) {
                                    c10482e.add(interfaceC8063e3);
                                    c6997k0 = c6997k2;
                                } else {
                                    c6997k0 = c6997k3;
                                }
                                if (c6997k0.equals(c6997k2)) {
                                    c6997k0 = null;
                                }
                                if (c6997k0 != null) {
                                    Iterator it6 = interfaceC7394b2.mo15845g0(interfaceC7394b2.mo15861o0(interfaceC8063e3)).iterator();
                                    while (it6.hasNext()) {
                                        arrayDeque3.add(c6997k0.mo15165E(c6999l0, (InterfaceC8062d) it6.next()));
                                        z16 = z16;
                                    }
                                }
                            }
                        }
                        z9 = z16;
                        c6999l0.m15204a();
                        ArrayList arrayList2 = new ArrayList();
                        for (InterfaceC8063e interfaceC8063e4 : c10482e) {
                            AbstractC6405j.m14275c(interfaceC8063e4);
                            AbstractC7337t.m15788r(arrayList2, m15174e(c6999l0, interfaceC7394b2, interfaceC8063e4, superConstructor));
                        }
                        listM15173d = arrayList2;
                    } else {
                        listM15173d = m15173d(c6999l0, interfaceC7394b2, interfaceC8063eM21063e2, superConstructor);
                    }
                    listM15173d.size();
                    i11 = 10;
                    arrayList = new ArrayList(AbstractC7333p.m15774d(listM15173d, 10));
                    for (InterfaceC8063e interfaceC8063e5 : listM15173d) {
                        interfaceC8063eM21060b = AbstractC11750i0.m21060b(interfaceC7394b, c6999l0.m15207d(interfaceC8063e5));
                        if (interfaceC8063eM21060b == null) {
                            interfaceC8063e5 = interfaceC8063eM21060b;
                        }
                        arrayList.add(interfaceC8063e5);
                    }
                    size = arrayList.size();
                    if (size != 0) {
                        interfaceC8066hM21066h = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eM21063e2);
                        AbstractC6405j.m14278f(interfaceC8066hM21066h, "<this>");
                        if (interfaceC7394b.mo15836b(interfaceC8066hM21066h)) {
                            return interfaceC7394b.mo15872v(interfaceC8066hM21066h);
                        }
                        interfaceC8066hM21066h2 = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eM21063e2);
                        AbstractC6405j.m14278f(interfaceC8066hM21066h2, "<this>");
                        if (interfaceC7394b.mo15872v(interfaceC8066hM21066h2)) {
                            return true;
                        }
                        c6999l0.m15206c();
                        arrayDeque = c6999l0.f30090g;
                        AbstractC6405j.m14275c(arrayDeque);
                        c10485h = c6999l0.f30091h;
                        AbstractC6405j.m14275c(c10485h);
                        arrayDeque.push(interfaceC8063eM21063e2);
                        while (!arrayDeque.isEmpty()) {
                            interfaceC8063e = (InterfaceC8063e) arrayDeque.pop();
                            AbstractC6405j.m14275c(interfaceC8063e);
                            if (!c10485h.add(interfaceC8063e)) {
                                if (interfaceC7394b.mo15871u(interfaceC8063e)) {
                                    c6997k1 = c6997k2;
                                } else {
                                    c6997k1 = c6997k3;
                                }
                                if (c6997k1.equals(c6997k2)) {
                                    c6997k1 = null;
                                }
                                if (c6997k1 == null) {
                                    continue;
                                } else {
                                    it = interfaceC7394b2.mo15845g0(interfaceC7394b2.mo15861o0(interfaceC8063e)).iterator();
                                    while (it.hasNext()) {
                                        interfaceC8063eMo15165E = c6997k1.mo15165E(c6999l0, (InterfaceC8062d) it.next());
                                        interfaceC8066hM21066h3 = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eMo15165E);
                                        AbstractC6405j.m14278f(interfaceC8066hM21066h3, "<this>");
                                        if (interfaceC7394b.mo15872v(interfaceC8066hM21066h3)) {
                                            c6999l0.m15204a();
                                            return true;
                                        }
                                        arrayDeque.add(interfaceC8063eMo15165E);
                                    }
                                }
                            }
                        }
                        c6999l0.m15204a();
                        return z9;
                    }
                    if (size != 1) {
                        return m15178m(c6999l0, interfaceC7394b, AbstractC11750i0.m21059a(interfaceC7394b, (InterfaceC8063e) AbstractC7332o.m15719G(arrayList)), abstractC6977b0Mo15863p1);
                    }
                    c8059a = new C8059a(AbstractC11750i0.m21064f(interfaceC7394b, superConstructor));
                    iM21064f = AbstractC11750i0.m21064f(interfaceC7394b, superConstructor);
                    boolean z17 = z9;
                    z11 = z17;
                    r11 = z17;
                    while (r11 < iM21064f) {
                        if (z11 && interfaceC7394b.mo15825R(interfaceC7394b.mo15816I(superConstructor, r11)) == EnumC8069k.OUT) {
                            z12 = z9;
                        } else {
                            z12 = z15;
                        }
                        if (z12) {
                            i12 = iM21064f;
                            z13 = z15;
                        } else {
                            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, i11));
                            for (InterfaceC8063e interfaceC8063e6 : arrayList) {
                                AbstractC6405j.m14278f(interfaceC8063e6, "<this>");
                                boolean z18 = z15;
                                abstractC7007p0Mo15867r0 = interfaceC7394b.mo15867r0(interfaceC8063e6, r11);
                                if (abstractC7007p0Mo15867r0 != null) {
                                    int i14 = iM21064f;
                                    if (interfaceC7394b.mo15842f(abstractC7007p0Mo15867r0) != EnumC8069k.INV) {
                                        abstractC7007p0Mo15867r0 = null;
                                    }
                                    if (abstractC7007p0Mo15867r0 == null && (interfaceC8062dM21061c = AbstractC11750i0.m21061c(interfaceC7394b, abstractC7007p0Mo15867r0)) != null) {
                                        arrayList3.add(interfaceC8062dM21061c);
                                        z15 = z18;
                                        iM21064f = i14;
                                    }
                                }
                                throw new IllegalStateException(("Incorrect type: " + interfaceC8063e6 + ", subType: " + interfaceC8063eM21063e2 + ", superType: " + abstractC6977b0Mo15863p1).toString());
                            }
                            i12 = iM21064f;
                            z13 = z15;
                            AbstractC6978b1 abstractC6978b1Mo15829V = interfaceC7394b.mo15829V(arrayList3);
                            AbstractC6405j.m14278f(abstractC6978b1Mo15829V, "<this>");
                            c8059a.add(interfaceC7394b.mo15855l0(abstractC6978b1Mo15829V));
                        }
                        z15 = z13;
                        iM21064f = i12;
                        i11 = 10;
                        r11++;
                        z11 = z12;
                    }
                    boolean z19 = z15;
                    if (z11 && m15178m(c6999l0, interfaceC7394b, c8059a, abstractC6977b0Mo15863p1)) {
                        return z19;
                    }
                    zM15178m = z9;
                    for (InterfaceC8063e interfaceC8063e7 : arrayList) {
                        if (zM15178m) {
                            zM15178m = m15178m(c6999l0, interfaceC7394b, AbstractC11750i0.m21059a(interfaceC7394b, interfaceC8063e7), abstractC6977b0Mo15863p1);
                        }
                    }
                    return zM15178m;
                }
                listM15173d = m15174e(c6999l0, interfaceC7394b2, interfaceC8063eM21063e2, superConstructor);
                z9 = false;
                listM15173d.size();
                i11 = 10;
                arrayList = new ArrayList(AbstractC7333p.m15774d(listM15173d, 10));
                while (r10.hasNext()) {
                    interfaceC8063eM21060b = AbstractC11750i0.m21060b(interfaceC7394b, c6999l0.m15207d(interfaceC8063e5));
                    if (interfaceC8063eM21060b == null) {
                        interfaceC8063e5 = interfaceC8063eM21060b;
                    }
                    arrayList.add(interfaceC8063e5);
                }
                size = arrayList.size();
                if (size != 0) {
                    interfaceC8066hM21066h = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eM21063e2);
                    AbstractC6405j.m14278f(interfaceC8066hM21066h, "<this>");
                    if (interfaceC7394b.mo15836b(interfaceC8066hM21066h)) {
                        return interfaceC7394b.mo15872v(interfaceC8066hM21066h);
                    }
                    interfaceC8066hM21066h2 = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eM21063e2);
                    AbstractC6405j.m14278f(interfaceC8066hM21066h2, "<this>");
                    if (interfaceC7394b.mo15872v(interfaceC8066hM21066h2)) {
                        return true;
                    }
                    c6999l0.m15206c();
                    arrayDeque = c6999l0.f30090g;
                    AbstractC6405j.m14275c(arrayDeque);
                    c10485h = c6999l0.f30091h;
                    AbstractC6405j.m14275c(c10485h);
                    arrayDeque.push(interfaceC8063eM21063e2);
                    while (!arrayDeque.isEmpty()) {
                        interfaceC8063e = (InterfaceC8063e) arrayDeque.pop();
                        AbstractC6405j.m14275c(interfaceC8063e);
                        if (!c10485h.add(interfaceC8063e)) {
                            if (interfaceC7394b.mo15871u(interfaceC8063e)) {
                                c6997k1 = c6997k2;
                            } else {
                                c6997k1 = c6997k3;
                            }
                            if (c6997k1.equals(c6997k2)) {
                                c6997k1 = null;
                            }
                            if (c6997k1 == null) {
                                continue;
                            } else {
                                it = interfaceC7394b2.mo15845g0(interfaceC7394b2.mo15861o0(interfaceC8063e)).iterator();
                                while (it.hasNext()) {
                                    interfaceC8063eMo15165E = c6997k1.mo15165E(c6999l0, (InterfaceC8062d) it.next());
                                    interfaceC8066hM21066h3 = AbstractC11750i0.m21066h(interfaceC7394b, interfaceC8063eMo15165E);
                                    AbstractC6405j.m14278f(interfaceC8066hM21066h3, "<this>");
                                    if (interfaceC7394b.mo15872v(interfaceC8066hM21066h3)) {
                                        c6999l0.m15204a();
                                        return true;
                                    }
                                    arrayDeque.add(interfaceC8063eMo15165E);
                                }
                            }
                        }
                    }
                    c6999l0.m15204a();
                    return z9;
                }
                if (size != 1) {
                    return m15178m(c6999l0, interfaceC7394b, AbstractC11750i0.m21059a(interfaceC7394b, (InterfaceC8063e) AbstractC7332o.m15719G(arrayList)), abstractC6977b0Mo15863p1);
                }
                c8059a = new C8059a(AbstractC11750i0.m21064f(interfaceC7394b, superConstructor));
                iM21064f = AbstractC11750i0.m21064f(interfaceC7394b, superConstructor);
                boolean z110 = z9;
                z11 = z110;
                r11 = z110;
                while (r11 < iM21064f) {
                    if (z11) {
                        z12 = z15;
                    } else {
                        z12 = z15;
                    }
                    if (z12) {
                        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList, i11));
                        while (r14.hasNext()) {
                            AbstractC6405j.m14278f(interfaceC8063e6, "<this>");
                            boolean z111 = z15;
                            abstractC7007p0Mo15867r0 = interfaceC7394b.mo15867r0(interfaceC8063e6, r11);
                            if (abstractC7007p0Mo15867r0 != null) {
                                int i15 = iM21064f;
                                if (interfaceC7394b.mo15842f(abstractC7007p0Mo15867r0) != EnumC8069k.INV) {
                                    abstractC7007p0Mo15867r0 = null;
                                }
                                if (abstractC7007p0Mo15867r0 == null) {
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + interfaceC8063e6 + ", subType: " + interfaceC8063eM21063e2 + ", superType: " + abstractC6977b0Mo15863p1).toString());
                        }
                        i12 = iM21064f;
                        z13 = z15;
                        AbstractC6978b1 abstractC6978b1Mo15829V2 = interfaceC7394b.mo15829V(arrayList4);
                        AbstractC6405j.m14278f(abstractC6978b1Mo15829V2, "<this>");
                        c8059a.add(interfaceC7394b.mo15855l0(abstractC6978b1Mo15829V2));
                    } else {
                        i12 = iM21064f;
                        z13 = z15;
                    }
                    z15 = z13;
                    iM21064f = i12;
                    i11 = 10;
                    r11++;
                    z11 = z12;
                }
                boolean z112 = z15;
                if (z11) {
                }
                zM15178m = z9;
                while (r0.hasNext()) {
                    if (zM15178m) {
                        zM15178m = m15178m(c6999l0, interfaceC7394b, AbstractC11750i0.m21059a(interfaceC7394b, interfaceC8063e7), abstractC6977b0Mo15863p1);
                    }
                }
                return zM15178m;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC7013s0 m15184g(InterfaceC7001m0 typeConstructor, List arguments) {
        AbstractC6405j.m14278f(typeConstructor, "typeConstructor");
        AbstractC6405j.m14278f(arguments, "arguments");
        List parameters = typeConstructor.getParameters();
        AbstractC6405j.m14277e(parameters, "getParameters(...)");
        InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) AbstractC7332o.m15730R(parameters);
        if (interfaceC9224s0 == null || !interfaceC9224s0.mo18459e0()) {
            return new C7016u((InterfaceC9224s0[]) parameters.toArray(new InterfaceC9224s0[0]), (AbstractC7007p0[]) arguments.toArray(new AbstractC7007p0[0]), false);
        }
        List parameters2 = typeConstructor.getParameters();
        AbstractC6405j.m14277e(parameters2, "getParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters2, 10));
        Iterator it = parameters2.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC9224s0) it.next()).mo13451s());
        }
        return new C6991h0(1, AbstractC7313b0.m15645l(AbstractC7332o.m15715C0(arrayList, arguments)));
    }

    /* JADX INFO: renamed from: i */
    public AbstractC6977b0 m15185i(C0726b0 c0726b0, C6993i0 c6993i0, boolean z9, int i11, boolean z11) {
        C6993i0 c6993i0M14342m;
        EnumC6981c1 enumC6981c1 = EnumC6981c1.INVARIANT;
        InterfaceC9222r0 interfaceC9222r0 = (InterfaceC9222r0) c0726b0.f3520c;
        AbstractC7007p0 abstractC7007p0M15186j = m15186j(new C6989g0(((C6228u) interfaceC9222r0).m14052b1(), enumC6981c1), c0726b0, null, i11);
        AbstractC7022x abstractC7022xMo15190b = abstractC7007p0M15186j.mo15190b();
        AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
        AbstractC6977b0 abstractC6977b0M15140b = AbstractC6979c.m15140b(abstractC7022xMo15190b);
        if (AbstractC6979c.m15149k(abstractC6977b0M15140b)) {
            return abstractC6977b0M15140b;
        }
        abstractC7007p0M15186j.mo15189a();
        m15182a(abstractC6977b0M15140b.getAnnotations(), AbstractC6992i.m15200a(c6993i0));
        if (!AbstractC6979c.m15149k(abstractC6977b0M15140b)) {
            if (AbstractC6979c.m15149k(abstractC6977b0M15140b)) {
                c6993i0M14342m = abstractC6977b0M15140b.mo15167a0();
            } else {
                C6993i0 other = abstractC6977b0M15140b.mo15167a0();
                C6455o c6455o = C6993i0.f30074b;
                AbstractC6405j.m14278f(other, "other");
                if (c6993i0.isEmpty() && other.isEmpty()) {
                    c6993i0M14342m = c6993i0;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) c6455o.f28242b).values();
                    AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        C6990h c6990h = (C6990h) c6993i0.f38177a.get(iIntValue);
                        C6990h c6990h2 = (C6990h) other.f38177a.get(iIntValue);
                        if (c6990h != null) {
                            if (c6990h2 != null) {
                                c6990h = new C6990h(AbstractC11711e9.m20985a(c6990h.f30069a, c6990h2.f30069a));
                            }
                            c6990h2 = c6990h;
                        } else if (c6990h2 == null) {
                            c6990h2 = null;
                        } else if (c6990h != null) {
                            c6990h2 = new C6990h(AbstractC11711e9.m20985a(c6990h2.f30069a, c6990h.f30069a));
                        }
                        AbstractC10488k.m19782a(arrayList, c6990h2);
                    }
                    c6993i0M14342m = C6455o.m14342m(arrayList);
                }
            }
            abstractC6977b0M15140b = AbstractC6979c.m15156r(abstractC6977b0M15140b, null, c6993i0M14342m, 1);
        }
        AbstractC6977b0 abstractC6977b0M15234i = AbstractC7027z0.m15234i(abstractC6977b0M15140b, z9);
        if (!z11) {
            return abstractC6977b0M15234i;
        }
        C10431e c10431e = ((AbstractC10433f) interfaceC9222r0).f41705L;
        AbstractC6405j.m14277e(c10431e, "getTypeConstructor(...)");
        return AbstractC6979c.m15137G(abstractC6977b0M15234i, AbstractC6979c.m15160v(C4353n.f21720b, (List) c0726b0.f3521d, c6993i0, c10431e, z9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public AbstractC7007p0 m15186j(AbstractC7007p0 abstractC7007p0, C0726b0 c0726b0, InterfaceC9224s0 interfaceC9224s0, int i11) {
        EnumC6981c1 enumC6981c1Mo18457G;
        EnumC6981c1 enumC6981c1;
        EnumC6981c1 enumC6981c2;
        InterfaceC9535a interfaceC9535a = (InterfaceC9222r0) c0726b0.f3520c;
        if (i11 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + ((AbstractC10447m) interfaceC9535a).getName());
        }
        if (abstractC7007p0.mo15191c()) {
            AbstractC6405j.m14275c(interfaceC9224s0);
            return AbstractC7027z0.m15235j(interfaceC9224s0);
        }
        AbstractC7022x abstractC7022xMo15190b = abstractC7007p0.mo15190b();
        AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
        InterfaceC7001m0 constructor = abstractC7022xMo15190b.mo15168i0();
        AbstractC6405j.m14278f(constructor, "constructor");
        InterfaceC9203i interfaceC9203iMo13435f = constructor.mo13435f();
        AbstractC7007p0 abstractC7007p1 = interfaceC9203iMo13435f instanceof InterfaceC9224s0 ? (AbstractC7007p0) ((Map) c0726b0.f3522e).get(interfaceC9203iMo13435f) : null;
        if (abstractC7007p1 != null) {
            if (abstractC7007p1.mo15191c()) {
                AbstractC6405j.m14275c(interfaceC9224s0);
                return AbstractC7027z0.m15235j(interfaceC9224s0);
            }
            AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7007p1.mo15190b().mo15131s0();
            EnumC6981c1 enumC6981c1Mo15189a = abstractC7007p1.mo15189a();
            AbstractC6405j.m14277e(enumC6981c1Mo15189a, "getProjectionKind(...)");
            EnumC6981c1 enumC6981c1Mo15189a2 = abstractC7007p0.mo15189a();
            AbstractC6405j.m14277e(enumC6981c1Mo15189a2, "getProjectionKind(...)");
            if (enumC6981c1Mo15189a2 != enumC6981c1Mo15189a && enumC6981c1Mo15189a2 != (enumC6981c2 = EnumC6981c1.INVARIANT) && enumC6981c1Mo15189a == enumC6981c2) {
                enumC6981c1Mo15189a = enumC6981c1Mo15189a2;
            }
            if (interfaceC9224s0 == null || (enumC6981c1Mo18457G = interfaceC9224s0.mo18457G()) == null) {
                enumC6981c1Mo18457G = EnumC6981c1.INVARIANT;
            }
            if (enumC6981c1Mo18457G != enumC6981c1Mo15189a && enumC6981c1Mo18457G != (enumC6981c1 = EnumC6981c1.INVARIANT) && enumC6981c1Mo15189a == enumC6981c1) {
                enumC6981c1Mo15189a = enumC6981c1;
            }
            m15182a(abstractC7022xMo15190b.getAnnotations(), abstractC6978b1Mo15131s0.getAnnotations());
            AbstractC6977b0 abstractC6977b0M15234i = AbstractC7027z0.m15234i(AbstractC6979c.m15140b(abstractC6978b1Mo15131s0), abstractC7022xMo15190b.mo15124k0());
            C6993i0 c6993i0Mo15167a0 = abstractC7022xMo15190b.mo15167a0();
            if (!AbstractC6979c.m15149k(abstractC6977b0M15234i)) {
                if (AbstractC6979c.m15149k(abstractC6977b0M15234i)) {
                    c6993i0Mo15167a0 = abstractC6977b0M15234i.mo15167a0();
                } else {
                    C6993i0 other = abstractC6977b0M15234i.mo15167a0();
                    c6993i0Mo15167a0.getClass();
                    C6455o c6455o = C6993i0.f30074b;
                    AbstractC6405j.m14278f(other, "other");
                    if (!c6993i0Mo15167a0.isEmpty() || !other.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Collection collectionValues = ((ConcurrentHashMap) c6455o.f28242b).values();
                        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            C6990h c6990h = (C6990h) c6993i0Mo15167a0.f38177a.get(iIntValue);
                            C6990h c6990h2 = (C6990h) other.f38177a.get(iIntValue);
                            if (c6990h != null) {
                                if (c6990h2 != null) {
                                    c6990h = new C6990h(AbstractC11711e9.m20985a(c6990h.f30069a, c6990h2.f30069a));
                                }
                                c6990h2 = c6990h;
                            } else if (c6990h2 == null) {
                                c6990h2 = null;
                            } else if (c6990h != null) {
                                c6990h2 = new C6990h(AbstractC11711e9.m20985a(c6990h2.f30069a, c6990h.f30069a));
                            }
                            AbstractC10488k.m19782a(arrayList, c6990h2);
                        }
                        c6993i0Mo15167a0 = C6455o.m14342m(arrayList);
                    }
                }
                abstractC6977b0M15234i = AbstractC6979c.m15156r(abstractC6977b0M15234i, null, c6993i0Mo15167a0, 1);
            }
            return new C6989g0(abstractC6977b0M15234i, enumC6981c1Mo15189a);
        }
        AbstractC6977b0 abstractC6977b0M15140b = AbstractC6979c.m15140b(abstractC7007p0.mo15190b().mo15131s0());
        if (!AbstractC6979c.m15149k(abstractC6977b0M15140b) && AbstractC7027z0.m15228c(abstractC6977b0M15140b, C8347a.f35370c, null)) {
            InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC6977b0M15140b.mo15168i0();
            InterfaceC9203i interfaceC9203iMo13435f2 = interfaceC7001m0Mo15168i0.mo13435f();
            interfaceC7001m0Mo15168i0.getParameters().size();
            abstractC6977b0M15140b.mo15166R().size();
            if (!(interfaceC9203iMo13435f2 instanceof InterfaceC9224s0)) {
                int i12 = 0;
                if (!(interfaceC9203iMo13435f2 instanceof InterfaceC9222r0)) {
                    AbstractC6977b0 abstractC6977b0M15187q = m15187q(abstractC6977b0M15140b, c0726b0, i11);
                    C7021w0.m15217d(abstractC6977b0M15187q);
                    for (Object obj : abstractC6977b0M15187q.mo15166R()) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        AbstractC7007p0 abstractC7007p2 = (AbstractC7007p0) obj;
                        if (!abstractC7007p2.mo15191c()) {
                            AbstractC7022x abstractC7022xMo15190b2 = abstractC7007p2.mo15190b();
                            AbstractC6405j.m14277e(abstractC7022xMo15190b2, "getType(...)");
                            if (!AbstractC7027z0.m15228c(abstractC7022xMo15190b2, C8347a.f35369b, null)) {
                            }
                        }
                        i12 = i13;
                    }
                    return new C6989g0(abstractC6977b0M15187q, abstractC7007p0.mo15189a());
                }
                InterfaceC9222r0 interfaceC9222r0 = (InterfaceC9222r0) interfaceC9203iMo13435f2;
                if (c0726b0.m2242a0(interfaceC9222r0)) {
                    EnumC6981c1 enumC6981c3 = EnumC6981c1.INVARIANT;
                    EnumC7693k enumC7693k = EnumC7693k.RECURSIVE_TYPE_ALIAS;
                    String str = ((AbstractC10447m) interfaceC9222r0).getName().f41892a;
                    AbstractC6405j.m14277e(str, "toString(...)");
                    return new C6989g0(C7694l.m16251c(enumC7693k, str), enumC6981c3);
                }
                List listMo15166R = abstractC6977b0M15140b.mo15166R();
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(listMo15166R, 10));
                for (Object obj2 : listMo15166R) {
                    int i14 = i12 + 1;
                    if (i12 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    arrayList2.add(m15186j((AbstractC7007p0) obj2, c0726b0, (InterfaceC9224s0) interfaceC7001m0Mo15168i0.getParameters().get(i12), i11 + 1));
                    i12 = i14;
                }
                List parameters = ((AbstractC10433f) interfaceC9222r0).f41705L.getParameters();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
                Iterator it2 = parameters.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((InterfaceC9224s0) it2.next()).mo16224a());
                }
                return new C6989g0(AbstractC6979c.m15137G(m15185i(new C0726b0(c0726b0, interfaceC9222r0, arrayList2, AbstractC7313b0.m15645l(AbstractC7332o.m15715C0(arrayList3, arrayList2)), 19), abstractC6977b0M15140b.mo15167a0(), abstractC6977b0M15140b.mo15124k0(), i11 + 1, false), m15187q(abstractC6977b0M15140b, c0726b0, i11)), abstractC7007p0.mo15189a());
            }
        }
        return abstractC7007p0;
    }

    /* JADX INFO: renamed from: q */
    public AbstractC6977b0 m15187q(AbstractC6977b0 abstractC6977b0, C0726b0 c0726b0, int i11) {
        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC6977b0.mo15168i0();
        List listMo15166R = abstractC6977b0.mo15166R();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listMo15166R, 10));
        int i12 = 0;
        for (Object obj : listMo15166R) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) obj;
            AbstractC7007p0 abstractC7007p0M15186j = m15186j(abstractC7007p0, c0726b0, (InterfaceC9224s0) interfaceC7001m0Mo15168i0.getParameters().get(i12), i11 + 1);
            if (!abstractC7007p0M15186j.mo15191c()) {
                abstractC7007p0M15186j = new C6989g0(AbstractC7027z0.m15233h(abstractC7007p0M15186j.mo15190b(), abstractC7007p0.mo15190b().mo15124k0()), abstractC7007p0M15186j.mo15189a());
            }
            arrayList.add(abstractC7007p0M15186j);
            i12 = i13;
        }
        return AbstractC6979c.m15156r(abstractC6977b0, arrayList, null, 2);
    }
}
