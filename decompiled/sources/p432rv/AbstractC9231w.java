package p432rv;

import aq.C0726b0;
import bd.C1106b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p038bx.AbstractC1226e;
import p038bx.C1223b;
import p083d4.C3903p0;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC6977b0;
import p295lx.InterfaceC7001m0;
import p306m8.C7238b;
import p329nx.C7694l;
import p488uv.C10464w;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p534wx.AbstractC11564l;
import p534wx.C11559g;
import p534wx.C11566n;
import p565xw.AbstractC12138e;
import p565xw.AbstractC12149p;
import p622zv.EnumC13187c;
import p622zv.InterfaceC13185a;

/* JADX INFO: renamed from: rv.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9231w {

    /* JADX INFO: renamed from: a */
    public static final C1106b f38107a = new C1106b("InvalidModuleNotifier", 5);

    /* JADX INFO: renamed from: a */
    public static final C7238b m18474a(AbstractC6977b0 abstractC6977b0, InterfaceC9205j interfaceC9205j, int i11) {
        if (interfaceC9205j == null || C7694l.m16254f(interfaceC9205j)) {
            return null;
        }
        int size = interfaceC9205j.mo13448p().size() + i11;
        if (interfaceC9205j.mo13440F()) {
            List listSubList = abstractC6977b0.mo15166R().subList(i11, size);
            InterfaceC9209l interfaceC9209lMo14041j = interfaceC9205j.mo14041j();
            return new C7238b(interfaceC9205j, listSubList, m18474a(abstractC6977b0, interfaceC9209lMo14041j instanceof InterfaceC9205j ? (InterfaceC9205j) interfaceC9209lMo14041j : null, size));
        }
        if (size != abstractC6977b0.mo15166R().size()) {
            AbstractC12138e.m21579n(interfaceC9205j);
        }
        return new C7238b(interfaceC9205j, abstractC6977b0.mo15166R().subList(i11, abstractC6977b0.mo15166R().size()), (C7238b) null);
    }

    /* JADX INFO: renamed from: b */
    public static final void m18475b(InterfaceC9204i0 interfaceC9204i0, C10470c fqName, ArrayList arrayList) {
        AbstractC6405j.m14278f(interfaceC9204i0, "<this>");
        AbstractC6405j.m14278f(fqName, "fqName");
        interfaceC9204i0.mo13020a(fqName, arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static final List m18476c(InterfaceC9205j interfaceC9205j) {
        List parameters;
        Object next;
        InterfaceC7001m0 interfaceC7001m0Mo13451s;
        List listMo13448p = interfaceC9205j.mo13448p();
        AbstractC6405j.m14277e(listMo13448p, "getDeclaredTypeParameters(...)");
        if (!interfaceC9205j.mo13440F() && !(interfaceC9205j.mo14041j() instanceof InterfaceC9184b)) {
            return listMo13448p;
        }
        int i11 = AbstractC1226e.f5141a;
        C1223b c1223b = C1223b.f5135b;
        List listM20819l = AbstractC11564l.m20819l(new C11559g(AbstractC11564l.m20811d(new C3903p0(6, AbstractC11564l.m20810c(AbstractC11564l.m20814g(interfaceC9205j, c1223b), 1)), C9221r.f38101d), C9221r.f38102e, C11566n.f44681a));
        Iterator it = AbstractC11564l.m20810c(AbstractC11564l.m20814g(interfaceC9205j, c1223b), 1).iterator();
        do {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof InterfaceC9196f));
        InterfaceC9196f interfaceC9196f = (InterfaceC9196f) next;
        if (interfaceC9196f != null && (interfaceC7001m0Mo13451s = interfaceC9196f.mo13451s()) != null) {
            parameters = interfaceC7001m0Mo13451s.getParameters();
        }
        if (parameters == null) {
            parameters = C7339v.f30921a;
        }
        if (listM20819l.isEmpty() && parameters.isEmpty()) {
            List listMo13448p2 = interfaceC9205j.mo13448p();
            AbstractC6405j.m14277e(listMo13448p2, "getDeclaredTypeParameters(...)");
            return listMo13448p2;
        }
        ArrayList<InterfaceC9224s0> arrayListM15744f0 = AbstractC7332o.m15744f0(listM20819l, parameters);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM15744f0, 10));
        for (InterfaceC9224s0 interfaceC9224s0 : arrayListM15744f0) {
            AbstractC6405j.m14275c(interfaceC9224s0);
            arrayList.add(new C9193e(interfaceC9224s0, interfaceC9205j, listMo13448p.size()));
        }
        return AbstractC7332o.m15744f0(listMo13448p, arrayList);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC9196f m18477d(InterfaceC9182a0 interfaceC9182a0, C10469b classId) {
        AbstractC6405j.m14278f(interfaceC9182a0, "<this>");
        AbstractC6405j.m14278f(classId, "classId");
        InterfaceC9203i interfaceC9203iM18478e = m18478e(interfaceC9182a0, classId);
        if (interfaceC9203iM18478e instanceof InterfaceC9196f) {
            return (InterfaceC9196f) interfaceC9203iM18478e;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC9203i m18478e(InterfaceC9182a0 interfaceC9182a0, C10469b classId) {
        AbstractC6405j.m14278f(interfaceC9182a0, "<this>");
        AbstractC6405j.m14278f(classId, "classId");
        if (interfaceC9182a0.mo16222T(AbstractC12149p.f46088a) != null) {
            throw new ClassCastException();
        }
        InterfaceC9206j0 interfaceC9206j0Mo16221E = interfaceC9182a0.mo16221E(classId.f41880a);
        C10471d c10471d = classId.f41881b.f41884a;
        c10471d.getClass();
        List listM19762f = C10471d.m19762f(c10471d);
        InterfaceC9203i interfaceC9203iMo11798e = ((C10464w) interfaceC9206j0Mo16221E).f41858H.mo11798e((C10473f) AbstractC7332o.m15720H(listM19762f), EnumC13187c.FROM_DESERIALIZATION);
        if (interfaceC9203iMo11798e != null) {
            for (C10473f c10473f : listM19762f.subList(1, listM19762f.size())) {
                if (interfaceC9203iMo11798e instanceof InterfaceC9196f) {
                    InterfaceC9203i interfaceC9203iMo11798e2 = ((InterfaceC9196f) interfaceC9203iMo11798e).mo13449q0().mo11798e(c10473f, EnumC13187c.FROM_DESERIALIZATION);
                    interfaceC9203iMo11798e = interfaceC9203iMo11798e2 instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo11798e2 : null;
                    if (interfaceC9203iMo11798e != null) {
                    }
                }
            }
            return interfaceC9203iMo11798e;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC9196f m18479f(InterfaceC9182a0 interfaceC9182a0, C10469b classId, C0726b0 notFoundClasses) {
        AbstractC6405j.m14278f(interfaceC9182a0, "<this>");
        AbstractC6405j.m14278f(classId, "classId");
        AbstractC6405j.m14278f(notFoundClasses, "notFoundClasses");
        InterfaceC9196f interfaceC9196fM18477d = m18477d(interfaceC9182a0, classId);
        return interfaceC9196fM18477d != null ? interfaceC9196fM18477d : notFoundClasses.m2235U(classId, AbstractC11564l.m20819l(AbstractC11564l.m20817j(AbstractC11564l.m20814g(classId, C9223s.f38104b), C9221r.f38099b)));
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC9203i m18480g(InterfaceC9209l interfaceC9209l) {
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9209l.mo14041j();
        if (interfaceC9209lMo14041j == null || (interfaceC9209l instanceof InterfaceC9197f0)) {
            return null;
        }
        if (!(interfaceC9209lMo14041j.mo14041j() instanceof InterfaceC9197f0)) {
            return m18480g(interfaceC9209lMo14041j);
        }
        if (interfaceC9209lMo14041j instanceof InterfaceC9203i) {
            return (InterfaceC9203i) interfaceC9209lMo14041j;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m18481h(InterfaceC9204i0 interfaceC9204i0, C10470c fqName) {
        AbstractC6405j.m14278f(interfaceC9204i0, "<this>");
        AbstractC6405j.m14278f(fqName, "fqName");
        return interfaceC9204i0.mo13021b(fqName);
    }

    /* JADX INFO: renamed from: i */
    public static final ArrayList m18482i(InterfaceC9204i0 interfaceC9204i0, C10470c fqName) {
        AbstractC6405j.m14278f(interfaceC9204i0, "<this>");
        AbstractC6405j.m14278f(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        m18475b(interfaceC9204i0, fqName, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC9196f m18483j(InterfaceC9182a0 interfaceC9182a0, C10470c fqName, InterfaceC13185a lookupLocation) {
        InterfaceC4354o interfaceC4354oMo13449q0;
        AbstractC6405j.m14278f(interfaceC9182a0, "<this>");
        AbstractC6405j.m14278f(fqName, "fqName");
        AbstractC6405j.m14278f(lookupLocation, "lookupLocation");
        C10471d c10471d = fqName.f41884a;
        if (!c10471d.m19765c()) {
            InterfaceC9203i interfaceC9203iMo11798e = ((C10464w) interfaceC9182a0.mo16221E(fqName.m19761b())).f41858H.mo11798e(c10471d.m19768g(), lookupLocation);
            InterfaceC9196f interfaceC9196f = interfaceC9203iMo11798e instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo11798e : null;
            if (interfaceC9196f != null) {
                return interfaceC9196f;
            }
            InterfaceC9196f interfaceC9196fM18483j = m18483j(interfaceC9182a0, fqName.m19761b(), lookupLocation);
            InterfaceC9203i interfaceC9203iMo11798e2 = (interfaceC9196fM18483j == null || (interfaceC4354oMo13449q0 = interfaceC9196fM18483j.mo13449q0()) == null) ? null : interfaceC4354oMo13449q0.mo11798e(c10471d.m19768g(), lookupLocation);
            if (interfaceC9203iMo11798e2 instanceof InterfaceC9196f) {
                return (InterfaceC9196f) interfaceC9203iMo11798e2;
            }
        }
        return null;
    }
}
