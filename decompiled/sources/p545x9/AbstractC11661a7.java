package p545x9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p295lx.AbstractC6977b0;
import p295lx.C6991h0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9224s0;

/* JADX INFO: renamed from: x9.a7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11661a7 {
    /* JADX INFO: renamed from: a */
    public static final C6991h0 m20948a(InterfaceC9196f from, InterfaceC9196f to) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        from.mo13448p().size();
        to.mo13448p().size();
        List listMo13448p = from.mo13448p();
        AbstractC6405j.m14277e(listMo13448p, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listMo13448p, 10));
        Iterator it = listMo13448p.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC9224s0) it.next()).mo13451s());
        }
        List listMo13448p2 = to.mo13448p();
        AbstractC6405j.m14277e(listMo13448p2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(listMo13448p2, 10));
        Iterator it2 = listMo13448p2.iterator();
        while (it2.hasNext()) {
            AbstractC6977b0 abstractC6977b0Mo14055n = ((InterfaceC9224s0) it2.next()).mo14055n();
            AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
            arrayList2.add(AbstractC11732g6.m21023a(abstractC6977b0Mo14055n));
        }
        return new C6991h0(1, AbstractC7313b0.m15645l(AbstractC7332o.m15715C0(arrayList, arrayList2)));
    }
}
