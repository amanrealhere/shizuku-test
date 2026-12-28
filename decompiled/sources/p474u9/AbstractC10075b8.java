package p474u9;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;
import p130ex.C4340a;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p490ux.C10482e;

/* JADX INFO: renamed from: u9.b8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10075b8 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4354o m19331a(String debugName, List list) {
        C4353n c4353n;
        AbstractC6405j.m14278f(debugName, "debugName");
        C10482e c10482e = new C10482e();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c4353n = C4353n.f21720b;
            if (!zHasNext) {
                break;
            }
            InterfaceC4354o interfaceC4354o = (InterfaceC4354o) it.next();
            if (interfaceC4354o != c4353n) {
                if (interfaceC4354o instanceof C4340a) {
                    AbstractC7337t.m15789s(c10482e, ((C4340a) interfaceC4354o).f21679c);
                } else {
                    c10482e.add(interfaceC4354o);
                }
            }
        }
        int i11 = c10482e.f41933a;
        if (i11 != 0) {
            return i11 != 1 ? new C4340a(debugName, (InterfaceC4354o[]) c10482e.toArray(new InterfaceC4354o[0])) : (InterfaceC4354o) c10482e.get(0);
        }
        return c4353n;
    }
}
