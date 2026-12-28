package p545x9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p077ct.InterfaceC3560u;
import p355os.AbstractC7972b;
import p355os.C7990n;
import p355os.InterfaceC8001y;

/* JADX INFO: renamed from: x9.e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11702e0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8001y m20981a(InterfaceC3560u parameters) {
        AbstractC6405j.m14278f(parameters, "parameters");
        C7990n c7990n = new C7990n(1);
        for (String str : parameters.names()) {
            List listMo2560n0 = parameters.mo2560n0(str);
            if (listMo2560n0 == null) {
                listMo2560n0 = C7339v.f30921a;
            }
            String strM17042e = AbstractC7972b.m17042e(str, 0, 0, 15);
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listMo2560n0, 10));
            Iterator it = listMo2560n0.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC7972b.m17042e((String) it.next(), 0, 0, 11));
            }
            c7990n.mo2546I(strM17042e, arrayList);
        }
        return c7990n.m17053X0();
    }
}
