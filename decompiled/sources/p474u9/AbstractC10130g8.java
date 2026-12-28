package p474u9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.SequencedCollection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p130ex.C4340a;
import p130ex.C4350k;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC7022x;
import p490ux.C10482e;
import p545x9.AbstractC11688ca;

/* JADX INFO: renamed from: u9.g8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10130g8 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4354o m19374a(String message, SequencedCollection types) {
        InterfaceC4354o c4340a;
        AbstractC6405j.m14278f(message, "message");
        AbstractC6405j.m14278f(types, "types");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(types, 10));
        Iterator it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC7022x) it.next()).mo14019O());
        }
        C10482e c10482eM20968b = AbstractC11688ca.m20968b(arrayList);
        int i11 = c10482eM20968b.f41933a;
        if (i11 != 0) {
            c4340a = i11 != 1 ? new C4340a(message, (InterfaceC4354o[]) c10482eM20968b.toArray(new InterfaceC4354o[0])) : (InterfaceC4354o) c10482eM20968b.get(0);
        } else {
            c4340a = C4353n.f21720b;
        }
        return c10482eM20968b.f41933a <= 1 ? c4340a : new C4350k(c4340a);
    }
}
