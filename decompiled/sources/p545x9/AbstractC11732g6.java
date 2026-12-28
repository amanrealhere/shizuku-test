package p545x9;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7311a0;
import mu.C7343z;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6989g0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p358ov.AbstractC8039i;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9224s0;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: x9.g6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11732g6 {
    /* JADX INFO: renamed from: a */
    public static final C6989g0 m21023a(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        return new C6989g0(abstractC7022x);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m21024b(AbstractC7022x abstractC7022x, InterfaceC7001m0 interfaceC7001m0, Set set) {
        boolean zM21024b;
        if (AbstractC6405j.m14274b(abstractC7022x.mo15168i0(), interfaceC7001m0)) {
            return true;
        }
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        InterfaceC9205j interfaceC9205j = interfaceC9203iMo13435f instanceof InterfaceC9205j ? (InterfaceC9205j) interfaceC9203iMo13435f : null;
        List listMo13448p = interfaceC9205j != null ? interfaceC9205j.mo13448p() : null;
        Iterable iterableM15713B0 = AbstractC7332o.m15713B0(abstractC7022x.mo15166R());
        if (!(iterableM15713B0 instanceof Collection) || !((Collection) iterableM15713B0).isEmpty()) {
            Iterator it = iterableM15713B0.iterator();
            do {
                C7311a0 c7311a0 = (C7311a0) it;
                if (c7311a0.f30896b.hasNext()) {
                    C7343z c7343z = (C7343z) c7311a0.next();
                    int i11 = c7343z.f30924a;
                    AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) c7343z.f30925b;
                    InterfaceC9224s0 interfaceC9224s0 = listMo13448p != null ? (InterfaceC9224s0) AbstractC7332o.m15723K(i11, listMo13448p) : null;
                    if ((interfaceC9224s0 == null || set == null || !set.contains(interfaceC9224s0)) && !abstractC7007p0.mo15191c()) {
                        AbstractC7022x abstractC7022xMo15190b = abstractC7007p0.mo15190b();
                        AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                        zM21024b = m21024b(abstractC7022xMo15190b, interfaceC7001m0, set);
                    } else {
                        zM21024b = false;
                    }
                }
            } while (!zM21024b);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static final C6989g0 m21025c(AbstractC7022x type, EnumC6981c1 projectionKind, InterfaceC9224s0 interfaceC9224s0) {
        AbstractC6405j.m14278f(type, "type");
        AbstractC6405j.m14278f(projectionKind, "projectionKind");
        if ((interfaceC9224s0 != null ? interfaceC9224s0.mo18457G() : null) == projectionKind) {
            projectionKind = EnumC6981c1.INVARIANT;
        }
        return new C6989g0(type, projectionKind);
    }

    /* JADX INFO: renamed from: d */
    public static final void m21026d(AbstractC7022x abstractC7022x, AbstractC6977b0 abstractC6977b0, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f instanceof InterfaceC9224s0) {
            if (!AbstractC6405j.m14274b(abstractC7022x.mo15168i0(), abstractC6977b0.mo15168i0())) {
                linkedHashSet.add(interfaceC9203iMo13435f);
                return;
            }
            for (AbstractC7022x abstractC7022x2 : ((InterfaceC9224s0) interfaceC9203iMo13435f).getUpperBounds()) {
                AbstractC6405j.m14275c(abstractC7022x2);
                m21026d(abstractC7022x2, abstractC6977b0, linkedHashSet, set);
            }
            return;
        }
        InterfaceC9203i interfaceC9203iMo13435f2 = abstractC7022x.mo15168i0().mo13435f();
        InterfaceC9205j interfaceC9205j = interfaceC9203iMo13435f2 instanceof InterfaceC9205j ? (InterfaceC9205j) interfaceC9203iMo13435f2 : null;
        List listMo13448p = interfaceC9205j != null ? interfaceC9205j.mo13448p() : null;
        int i11 = 0;
        for (AbstractC7007p0 abstractC7007p0 : abstractC7022x.mo15166R()) {
            int i12 = i11 + 1;
            InterfaceC9224s0 interfaceC9224s0 = listMo13448p != null ? (InterfaceC9224s0) AbstractC7332o.m15723K(i11, listMo13448p) : null;
            if ((interfaceC9224s0 == null || set == null || !set.contains(interfaceC9224s0)) && !abstractC7007p0.mo15191c() && !AbstractC7332o.m15710A(linkedHashSet, abstractC7007p0.mo15190b().mo15168i0().mo13435f()) && !AbstractC6405j.m14274b(abstractC7007p0.mo15190b().mo15168i0(), abstractC6977b0.mo15168i0())) {
                AbstractC7022x abstractC7022xMo15190b = abstractC7007p0.mo15190b();
                AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                m21026d(abstractC7022xMo15190b, abstractC6977b0, linkedHashSet, set);
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC8039i m21027e(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        AbstractC8039i abstractC8039iMo15129e = abstractC7022x.mo15168i0().mo15129e();
        AbstractC6405j.m14277e(abstractC8039iMo15129e, "getBuiltIns(...)");
        return abstractC8039iMo15129e;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC7022x m21028f(InterfaceC9224s0 interfaceC9224s0) {
        Object obj;
        AbstractC6405j.m14278f(interfaceC9224s0, "<this>");
        List upperBounds = interfaceC9224s0.getUpperBounds();
        AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = interfaceC9224s0.getUpperBounds();
        AbstractC6405j.m14277e(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC9203i interfaceC9203iMo13435f = ((AbstractC7022x) next).mo15168i0().mo13435f();
            InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
            if (interfaceC9196f != null && interfaceC9196f.mo13444f() != EnumC9199g.INTERFACE && interfaceC9196f.mo13444f() != EnumC9199g.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        AbstractC7022x abstractC7022x = (AbstractC7022x) obj;
        if (abstractC7022x != null) {
            return abstractC7022x;
        }
        List upperBounds3 = interfaceC9224s0.getUpperBounds();
        AbstractC6405j.m14277e(upperBounds3, "getUpperBounds(...)");
        Object objM15720H = AbstractC7332o.m15720H(upperBounds3);
        AbstractC6405j.m14277e(objM15720H, "first(...)");
        return (AbstractC7022x) objM15720H;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m21029g(InterfaceC9224s0 typeParameter, InterfaceC7001m0 interfaceC7001m0, Set set) {
        AbstractC6405j.m14278f(typeParameter, "typeParameter");
        List<AbstractC7022x> upperBounds = typeParameter.getUpperBounds();
        AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
        if (upperBounds.isEmpty()) {
            return false;
        }
        for (AbstractC7022x abstractC7022x : upperBounds) {
            AbstractC6405j.m14275c(abstractC7022x);
            if (m21024b(abstractC7022x, typeParameter.mo14055n().mo15168i0(), set) && (interfaceC7001m0 == null || AbstractC6405j.m14274b(abstractC7022x.mo15168i0(), interfaceC7001m0))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC6978b1 m21030h(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        AbstractC6978b1 abstractC6978b1M15232g = AbstractC7027z0.m15232g(abstractC7022x, true);
        AbstractC6405j.m14277e(abstractC6978b1M15232g, "makeNullable(...)");
        return abstractC6978b1M15232g;
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC7022x m21031i(AbstractC7022x abstractC7022x, InterfaceC9542h interfaceC9542h) {
        return (abstractC7022x.getAnnotations().isEmpty() && interfaceC9542h.isEmpty()) ? abstractC7022x : abstractC7022x.mo15131s0().mo14016A0(AbstractC6979c.m15157s(abstractC7022x.mo15167a0(), interfaceC9542h));
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC6978b1 m21032j(AbstractC7022x abstractC7022x) {
        AbstractC6978b1 abstractC6978b1M15156r;
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) {
            AbstractC7010r abstractC7010r = (AbstractC7010r) abstractC6978b1Mo15131s0;
            AbstractC6977b0 abstractC6977b0M15156r = abstractC7010r.f30101b;
            if (!abstractC6977b0M15156r.mo15168i0().getParameters().isEmpty() && abstractC6977b0M15156r.mo15168i0().mo13435f() != null) {
                List parameters = abstractC6977b0M15156r.mo15168i0().getParameters();
                AbstractC6405j.m14277e(parameters, "getParameters(...)");
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C6989g0((InterfaceC9224s0) it.next()));
                }
                abstractC6977b0M15156r = AbstractC6979c.m15156r(abstractC6977b0M15156r, arrayList, null, 2);
            }
            AbstractC6977b0 abstractC6977b0M15156r2 = abstractC7010r.f30102c;
            if (!abstractC6977b0M15156r2.mo15168i0().getParameters().isEmpty() && abstractC6977b0M15156r2.mo15168i0().mo13435f() != null) {
                List parameters2 = abstractC6977b0M15156r2.mo15168i0().getParameters();
                AbstractC6405j.m14277e(parameters2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(parameters2, 10));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C6989g0((InterfaceC9224s0) it2.next()));
                }
                abstractC6977b0M15156r2 = AbstractC6979c.m15156r(abstractC6977b0M15156r2, arrayList2, null, 2);
            }
            abstractC6978b1M15156r = AbstractC6979c.m15144f(abstractC6977b0M15156r, abstractC6977b0M15156r2);
        } else {
            if (!(abstractC6978b1Mo15131s0 instanceof AbstractC6977b0)) {
                throw new C0436e0(7);
            }
            AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) abstractC6978b1Mo15131s0;
            boolean zIsEmpty = abstractC6977b0.mo15168i0().getParameters().isEmpty();
            abstractC6978b1M15156r = abstractC6977b0;
            if (!zIsEmpty) {
                InterfaceC9203i interfaceC9203iMo13435f = abstractC6977b0.mo15168i0().mo13435f();
                abstractC6978b1M15156r = abstractC6977b0;
                if (interfaceC9203iMo13435f != null) {
                    List parameters3 = abstractC6977b0.mo15168i0().getParameters();
                    AbstractC6405j.m14277e(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(parameters3, 10));
                    Iterator it3 = parameters3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new C6989g0((InterfaceC9224s0) it3.next()));
                    }
                    abstractC6978b1M15156r = AbstractC6979c.m15156r(abstractC6977b0, arrayList3, null, 2);
                }
            }
        }
        return AbstractC6979c.m15147i(abstractC6978b1M15156r, abstractC6978b1Mo15131s0);
    }
}
