package p545x9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;
import p038bx.AbstractC1226e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p358ov.AbstractC8047q;
import p378pv.AbstractC8284l;
import p378pv.C8280h;
import p378pv.C8283k;
import p378pv.C8285m;
import p378pv.C8286n;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p489uw.C10470c;
import p489uw.C10471d;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import sv.C9541g;
import sv.C9543i;
import sv.C9544j;
import sv.InterfaceC9536b;
import sv.InterfaceC9542h;
import zw.AbstractC13195g;
import zw.C13199k;
import zw.C13213y;

/* JADX INFO: renamed from: x9.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11738h0 {
    /* JADX INFO: renamed from: a */
    public static final int m21039a(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        InterfaceC9536b interfaceC9536bMo13019u = abstractC7022x.getAnnotations().mo13019u(AbstractC8046p.f34078q);
        if (interfaceC9536bMo13019u == null) {
            return 0;
        }
        AbstractC13195g abstractC13195g = (AbstractC13195g) AbstractC7313b0.m15637d(AbstractC8047q.f34092e, interfaceC9536bMo13019u.mo12357b());
        AbstractC6405j.m14276d(abstractC13195g, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((C13199k) abstractC13195g).f48430a).intValue();
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC6977b0 m21040b(AbstractC8039i abstractC8039i, InterfaceC9542h interfaceC9542h, AbstractC7022x abstractC7022x, List list, ArrayList arrayList, AbstractC7022x abstractC7022x2, boolean z9) {
        InterfaceC9196f interfaceC9196fM17090k;
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (abstractC7022x != null ? 1 : 0) + 1);
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(AbstractC11732g6.m21023a((AbstractC7022x) it.next()));
        }
        arrayList2.addAll(arrayList3);
        AbstractC10488k.m19782a(arrayList2, abstractC7022x != null ? AbstractC11732g6.m21023a(abstractC7022x) : null);
        int i11 = 0;
        for (Object obj : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            arrayList2.add(AbstractC11732g6.m21023a((AbstractC7022x) obj));
            i11 = i12;
        }
        arrayList2.add(AbstractC11732g6.m21023a(abstractC7022x2));
        int size = list.size() + arrayList.size() + (abstractC7022x == null ? 0 : 1);
        if (z9) {
            interfaceC9196fM17090k = abstractC8039i.m17099v(size);
        } else {
            C10473f c10473f = AbstractC8047q.f34088a;
            interfaceC9196fM17090k = abstractC8039i.m17090k("Function" + size);
        }
        AbstractC6405j.m14275c(interfaceC9196fM17090k);
        InterfaceC9542h c9543i = C9541g.f39176a;
        if (abstractC7022x != null) {
            C10470c c10470c = AbstractC8046p.f34077p;
            if (!interfaceC9542h.mo13018n(c10470c)) {
                ArrayList arrayListM15743e0 = AbstractC7332o.m15743e0(interfaceC9542h, new C9544j(abstractC8039i, c10470c, C7340w.f30922a));
                interfaceC9542h = arrayListM15743e0.isEmpty() ? c9543i : new C9543i(0, arrayListM15743e0);
            }
        }
        if (!list.isEmpty()) {
            int size2 = list.size();
            C10470c c10470c2 = AbstractC8046p.f34078q;
            if (!interfaceC9542h.mo13018n(c10470c2)) {
                ArrayList arrayListM15743e1 = AbstractC7332o.m15743e0(interfaceC9542h, new C9544j(abstractC8039i, c10470c2, AbstractC7315c0.m15648b(new Pair(AbstractC8047q.f34092e, new C13199k(size2)))));
                if (!arrayListM15743e1.isEmpty()) {
                    c9543i = new C9543i(0, arrayListM15743e1);
                }
                interfaceC9542h = c9543i;
            }
        }
        return AbstractC6979c.m15158t(AbstractC6979c.m15135D(interfaceC9542h), interfaceC9196fM17090k, arrayList2);
    }

    /* JADX INFO: renamed from: c */
    public static final C10473f m21041c(AbstractC7022x abstractC7022x) {
        String str;
        InterfaceC9536b interfaceC9536bMo13019u = abstractC7022x.getAnnotations().mo13019u(AbstractC8046p.f34079r);
        if (interfaceC9536bMo13019u != null) {
            Object objM15750l0 = AbstractC7332o.m15750l0(interfaceC9536bMo13019u.mo12357b().values());
            C13213y c13213y = objM15750l0 instanceof C13213y ? (C13213y) objM15750l0 : null;
            if (c13213y != null && (str = (String) c13213y.f48430a) != null) {
                if (!C10473f.m19774f(str)) {
                    str = null;
                }
                if (str != null) {
                    return C10473f.m19773e(str);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final List m21042d(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        m21046h(abstractC7022x);
        int iM21039a = m21039a(abstractC7022x);
        if (iM21039a == 0) {
            return C7339v.f30921a;
        }
        List listSubList = abstractC7022x.mo15166R().subList(0, iM21039a);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC7007p0) it.next()).mo15190b());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC8284l m21043e(C10471d c10471d) {
        if (!c10471d.m19766d() || c10471d.m19765c()) {
            return null;
        }
        C8286n c8286n = C8286n.f34865c;
        C10470c c10470cM19761b = c10471d.m19770i().m19761b();
        String strM19776b = c10471d.m19768g().m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        c8286n.getClass();
        C8285m c8285mM17375a = c8286n.m17375a(strM19776b, c10470cM19761b);
        if (c8285mM17375a != null) {
            return c8285mM17375a.f34863a;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC7022x m21044f(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        m21046h(abstractC7022x);
        if (abstractC7022x.getAnnotations().mo13019u(AbstractC8046p.f34077p) == null) {
            return null;
        }
        return ((AbstractC7007p0) abstractC7022x.mo15166R().get(m21039a(abstractC7022x))).mo15190b();
    }

    /* JADX INFO: renamed from: g */
    public static final List m21045g(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        m21046h(abstractC7022x);
        List listMo15166R = abstractC7022x.mo15166R();
        return listMo15166R.subList(((!m21046h(abstractC7022x) || abstractC7022x.getAnnotations().mo13019u(AbstractC8046p.f34077p) == null) ? 0 : 1) + m21039a(abstractC7022x), listMo15166R.size() - 1);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m21046h(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f == null) {
            return false;
        }
        AbstractC8284l abstractC8284lM21043e = ((interfaceC9203iMo13435f instanceof InterfaceC9196f) && AbstractC8039i.m17074I(interfaceC9203iMo13435f)) ? m21043e(AbstractC1226e.m2947h(interfaceC9203iMo13435f)) : null;
        return AbstractC6405j.m14274b(abstractC8284lM21043e, C8280h.f34857c) || AbstractC6405j.m14274b(abstractC8284lM21043e, C8283k.f34860c);
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m21047i(AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
        AbstractC8284l abstractC8284lM21043e = null;
        if (interfaceC9203iMo13435f != null && (interfaceC9203iMo13435f instanceof InterfaceC9196f) && AbstractC8039i.m17074I(interfaceC9203iMo13435f)) {
            abstractC8284lM21043e = m21043e(AbstractC1226e.m2947h(interfaceC9203iMo13435f));
        }
        return AbstractC6405j.m14274b(abstractC8284lM21043e, C8283k.f34860c);
    }
}
