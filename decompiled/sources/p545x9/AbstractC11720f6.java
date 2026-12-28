package p545x9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7311a0;
import mu.C7331n;
import mu.C7339v;
import mu.C7343z;
import p129ew.C4328o;
import p295lx.AbstractC6977b0;
import p295lx.EnumC6981c1;
import p378pv.C8275c;
import p378pv.C8279g;
import p432rv.AbstractC9217p;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9224s0;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10473f;
import sv.C9541g;

/* JADX INFO: renamed from: x9.f6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11720f6 {
    /* JADX INFO: renamed from: a */
    public static C8279g m20995a(C8275c functionClass, boolean z9) {
        String lowerCase;
        AbstractC6405j.m14278f(functionClass, "functionClass");
        List list = functionClass.f34853Q;
        C8279g c8279g = new C8279g(functionClass, null, EnumC9187c.DECLARATION, z9);
        C10462u c10462uMo18460D0 = functionClass.mo18460D0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC9224s0) obj).mo18457G() != EnumC6981c1.IN_VARIANCE) {
                break;
            }
            arrayList.add(obj);
        }
        C7331n c7331nM15713B0 = AbstractC7332o.m15713B0(arrayList);
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c7331nM15713B0, 10));
        Iterator it = c7331nM15713B0.iterator();
        while (true) {
            C7311a0 c7311a0 = (C7311a0) it;
            if (!c7311a0.f30896b.hasNext()) {
                AbstractC6977b0 abstractC6977b0Mo14055n = ((InterfaceC9224s0) AbstractC7332o.m15729Q(list)).mo14055n();
                EnumC9237z enumC9237z = EnumC9237z.ABSTRACT;
                C4328o c4328o = AbstractC9217p.f38084e;
                C7339v c7339v = C7339v.f30921a;
                c8279g.mo19716e1(null, c10462uMo18460D0, c7339v, c7339v, arrayList2, abstractC6977b0Mo14055n, enumC9237z, c4328o);
                C8279g c8279g2 = c8279g;
                c8279g2.f41844p2 = true;
                return c8279g2;
            }
            C7343z c7343z = (C7343z) c7311a0.next();
            int i11 = c7343z.f30924a;
            InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) c7343z.f30925b;
            String strM19776b = interfaceC9224s0.getName().m19776b();
            AbstractC6405j.m14277e(strM19776b, "asString(...)");
            if (strM19776b.equals("T")) {
                lowerCase = "instance";
            } else if (strM19776b.equals("E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strM19776b.toLowerCase(Locale.ROOT);
                AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            }
            C8279g c8279g3 = c8279g;
            C10473f c10473fM19773e = C10473f.m19773e(lowerCase);
            AbstractC6977b0 abstractC6977b0Mo14055n2 = interfaceC9224s0.mo14055n();
            AbstractC6405j.m14277e(abstractC6977b0Mo14055n2, "getDefaultType(...)");
            arrayList2.add(new C10458r0(c8279g3, null, i11, C9541g.f39176a, c10473fM19773e, abstractC6977b0Mo14055n2, false, false, false, null, InterfaceC9216o0.f38079L0));
            c8279g = c8279g3;
        }
    }
}
