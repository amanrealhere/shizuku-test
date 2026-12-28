package p206i0;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p041c1.InterfaceC1318c;

/* JADX INFO: renamed from: i0.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5561i0 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public static final C5561i0 f25467b = new C5561i0(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C5563j0 c5563j0 = (C5563j0) obj2;
        InterfaceC1318c interfaceC1318c = (InterfaceC1318c) c5563j0.f25469b.getValue();
        if (interfaceC1318c != null) {
            Iterator it = c5563j0.f25470c.iterator();
            while (it.hasNext()) {
                interfaceC1318c.mo3038e(it.next());
            }
        }
        Map mapM3042d = c5563j0.f25468a.m3042d();
        if (mapM3042d.isEmpty()) {
            return null;
        }
        return mapM3042d;
    }
}
