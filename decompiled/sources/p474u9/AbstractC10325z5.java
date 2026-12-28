package p474u9;

import cw.C3567d;
import cw.InterfaceC3566c;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: u9.z5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10325z5 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC3566c m19578a(Collection collection, C3567d c3567d) {
        Iterator it = collection.iterator();
        InterfaceC3566c interfaceC3566c = null;
        while (it.hasNext()) {
            InterfaceC3566c interfaceC3566c2 = (InterfaceC3566c) it.next();
            if (AbstractC6405j.m14274b(interfaceC3566c2.getType(), c3567d)) {
                if (interfaceC3566c != null) {
                    throw new IllegalStateException("Multiple extensions handle the same extension type: " + c3567d);
                }
                interfaceC3566c = interfaceC3566c2;
            }
        }
        if (interfaceC3566c != null) {
            return interfaceC3566c;
        }
        throw new IllegalStateException("No extensions handle the extension type: " + c3567d);
    }
}
