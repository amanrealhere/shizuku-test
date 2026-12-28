package p474u9;

import gw.InterfaceC5192c;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mx.AbstractC7399g;
import mx.C7406n;
import p038bx.AbstractC1226e;
import p129ew.AbstractC4311c;
import p129ew.AbstractC4315e;
import p129ew.AbstractC4317f;
import p129ew.AbstractC4320g0;
import p129ew.C4313d;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7003n0;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6984e;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9210l0;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9227u;
import p488uv.C10444k0;
import p489uw.C10473f;
import p545x9.AbstractC11685c7;
import p545x9.AbstractC11725g;
import p565xw.AbstractC12138e;
import p578y9.AbstractC12525me;

/* JADX INFO: renamed from: u9.z7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10327z7 {
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static final String m19580a(InterfaceC9227u interfaceC9227u) {
        C10473f c10473f;
        InterfaceC9190d interfaceC9190dM19581b = AbstractC8039i.m17081z(interfaceC9227u) ? m19581b(interfaceC9227u) : null;
        if (interfaceC9190dM19581b != null) {
            InterfaceC9190d interfaceC9190dM2950k = AbstractC1226e.m2950k(interfaceC9190dM19581b);
            if (interfaceC9190dM2950k instanceof InterfaceC9212m0) {
                AbstractC8039i.m17081z(interfaceC9190dM2950k);
                InterfaceC9190d interfaceC9190dM2941b = AbstractC1226e.m2941b(AbstractC1226e.m2950k(interfaceC9190dM2950k), C4313d.f21587d);
                if (interfaceC9190dM2941b != null && (c10473f = (C10473f) AbstractC4317f.f21593a.get(AbstractC1226e.m2946g(interfaceC9190dM2941b))) != null) {
                    return c10473f.m19776b();
                }
            } else if (interfaceC9190dM2950k instanceof C10444k0) {
                int i11 = AbstractC4311c.f21578l;
                LinkedHashMap linkedHashMap = AbstractC4320g0.f21605i;
                String strM21019b = AbstractC11725g.m21019b((C10444k0) interfaceC9190dM2950k);
                C10473f c10473f2 = strM21019b == null ? null : (C10473f) linkedHashMap.get(strM21019b);
                if (c10473f2 != null) {
                    return c10473f2.m19776b();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC9190d m19581b(InterfaceC9190d interfaceC9190d) {
        AbstractC6405j.m14278f(interfaceC9190d, "<this>");
        if (!AbstractC4320g0.f21606j.contains(interfaceC9190d.getName()) && !AbstractC4317f.f21596d.contains(AbstractC1226e.m2950k(interfaceC9190d).getName())) {
            return null;
        }
        if ((interfaceC9190d instanceof InterfaceC9212m0) || (interfaceC9190d instanceof InterfaceC9210l0)) {
            return AbstractC1226e.m2941b(interfaceC9190d, C4313d.f21589f);
        }
        if (interfaceC9190d instanceof C10444k0) {
            return AbstractC1226e.m2941b(interfaceC9190d, C4313d.f21590s);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC9190d m19582c(InterfaceC9190d interfaceC9190d) {
        AbstractC6405j.m14278f(interfaceC9190d, "<this>");
        InterfaceC9190d interfaceC9190dM19581b = m19581b(interfaceC9190d);
        if (interfaceC9190dM19581b != null) {
            return interfaceC9190dM19581b;
        }
        int i11 = AbstractC4315e.f21592l;
        C10473f name = interfaceC9190d.getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        if (AbstractC4315e.m11781b(name)) {
            return AbstractC1226e.m2941b(interfaceC9190d, C4313d.f21584H);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19583d(InterfaceC9196f interfaceC9196f, InterfaceC9190d specialCallableDescriptor) {
        AbstractC6405j.m14278f(interfaceC9196f, "<this>");
        AbstractC6405j.m14278f(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC9209l interfaceC9209lMo14041j = specialCallableDescriptor.mo14041j();
        AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        AbstractC6977b0 abstractC6977b0Mo14055n = ((InterfaceC9196f) interfaceC9209lMo14041j).mo14055n();
        AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
        for (InterfaceC9196f interfaceC9196fM21575j = AbstractC12138e.m21575j(interfaceC9196f); interfaceC9196fM21575j != null; interfaceC9196fM21575j = AbstractC12138e.m21575j(interfaceC9196fM21575j)) {
            if (!(interfaceC9196fM21575j instanceof InterfaceC5192c)) {
                AbstractC6977b0 abstractC6977b0Mo14055n2 = interfaceC9196fM21575j.mo14055n();
                if (abstractC6977b0Mo14055n2 == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                AbstractC6978b1 abstractC6978b1M15232g = null;
                arrayDeque.add(new C7406n(abstractC6977b0Mo14055n2, null));
                InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC6977b0Mo14055n.mo15168i0();
                while (!arrayDeque.isEmpty()) {
                    C7406n c7406n = (C7406n) arrayDeque.poll();
                    AbstractC7022x abstractC7022xM15221g = c7406n.f31037a;
                    InterfaceC7001m0 interfaceC7001m0Mo15168i1 = abstractC7022xM15221g.mo15168i0();
                    if (interfaceC7001m0Mo15168i1 == null) {
                        AbstractC7399g.m15905a(3);
                        throw null;
                    }
                    if (interfaceC7001m0Mo15168i0 == null) {
                        AbstractC7399g.m15905a(4);
                        throw null;
                    }
                    if (interfaceC7001m0Mo15168i1.equals(interfaceC7001m0Mo15168i0)) {
                        boolean zMo15124k0 = abstractC7022xM15221g.mo15124k0();
                        for (C7406n c7406n2 = c7406n.f31038b; c7406n2 != null; c7406n2 = c7406n2.f31038b) {
                            AbstractC7022x abstractC7022x = c7406n2.f31037a;
                            List listMo15166R = abstractC7022x.mo15166R();
                            C6984e c6984e = AbstractC7003n0.f30094b;
                            if (listMo15166R != null && listMo15166R.isEmpty()) {
                                abstractC7022xM15221g = new C7021w0(c6984e.m15184g(abstractC7022x.mo15168i0(), abstractC7022x.mo15166R())).m15221g(abstractC7022xM15221g, EnumC6981c1.INVARIANT);
                                break;
                            }
                            Iterator it = listMo15166R.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    abstractC7022xM15221g = new C7021w0(c6984e.m15184g(abstractC7022x.mo15168i0(), abstractC7022x.mo15166R())).m15221g(abstractC7022xM15221g, EnumC6981c1.INVARIANT);
                                    break;
                                }
                                EnumC6981c1 enumC6981c1Mo15189a = ((AbstractC7007p0) it.next()).mo15189a();
                                EnumC6981c1 enumC6981c1 = EnumC6981c1.INVARIANT;
                                if (enumC6981c1Mo15189a != enumC6981c1) {
                                    abstractC7022xM15221g = (AbstractC7022x) AbstractC11685c7.m20964a(new C7021w0(AbstractC12525me.m22044b(c6984e.m15184g(abstractC7022x.mo15168i0(), abstractC7022x.mo15166R()))).m15221g(abstractC7022xM15221g, enumC6981c1)).f36607b;
                                    break;
                                }
                            }
                            zMo15124k0 = zMo15124k0 || abstractC7022x.mo15124k0();
                        }
                        InterfaceC7001m0 interfaceC7001m0Mo15168i2 = abstractC7022xM15221g.mo15168i0();
                        if (interfaceC7001m0Mo15168i2 == null) {
                            AbstractC7399g.m15905a(3);
                            throw null;
                        }
                        if (interfaceC7001m0Mo15168i2.equals(interfaceC7001m0Mo15168i0)) {
                            abstractC6978b1M15232g = AbstractC7027z0.m15232g(abstractC7022xM15221g, zMo15124k0);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + AbstractC7399g.m15922n(interfaceC7001m0Mo15168i2) + ", \n\nsupertype: " + AbstractC7399g.m15922n(interfaceC7001m0Mo15168i0) + " \n" + interfaceC7001m0Mo15168i2.equals(interfaceC7001m0Mo15168i0));
                    }
                    for (AbstractC7022x abstractC7022x2 : interfaceC7001m0Mo15168i1.mo15193g()) {
                        AbstractC6405j.m14275c(abstractC7022x2);
                        arrayDeque.add(new C7406n(abstractC7022x2, c7406n));
                    }
                }
                if (abstractC6978b1M15232g != null) {
                    return !AbstractC8039i.m17081z(interfaceC9196fM21575j);
                }
            }
        }
        return false;
    }
}
