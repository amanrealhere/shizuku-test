package p545x9;

import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10470c;
import sv.InterfaceC9536b;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: x9.d9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11699d9 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC9536b m20979a(InterfaceC9542h interfaceC9542h, C10470c fqName) {
        Object next;
        AbstractC6405j.m14278f(fqName, "fqName");
        Iterator it = interfaceC9542h.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC6405j.m14274b(((InterfaceC9536b) next).mo12356a(), fqName)) {
                return (InterfaceC9536b) next;
            }
        }
        next = null;
        return (InterfaceC9536b) next;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20980b(InterfaceC9542h interfaceC9542h, C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        return interfaceC9542h.mo13019u(fqName) != null;
    }
}
