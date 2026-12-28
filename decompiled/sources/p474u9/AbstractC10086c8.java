package p474u9;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import mu.AbstractC7337t;
import p130ex.InterfaceC4354o;

/* JADX INFO: renamed from: u9.c8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10086c8 {
    /* JADX INFO: renamed from: a */
    public static final HashSet m19338a(Iterable iterable) {
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setMo11797d = ((InterfaceC4354o) it.next()).mo11797d();
            if (setMo11797d == null) {
                return null;
            }
            AbstractC7337t.m15788r(hashSet, setMo11797d);
        }
        return hashSet;
    }
}
