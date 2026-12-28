package p545x9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p004a3.AbstractC0073a;
import sc.C9434a;
import sc.C9439f;
import sc.C9440g;
import sc.C9441h;
import sc.C9442i;

/* JADX INFO: renamed from: x9.w8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11926w8 {
    /* JADX INFO: renamed from: a */
    public static void m21313a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i11 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (C9439f c9439f : (Set) it2.next()) {
                        for (C9441h c9441h : c9439f.f38848a.f38834b) {
                            if (c9441h.f38855c == 0) {
                                Set<C9439f> set = (Set) map.get(new C9440g(c9441h.f38853a, c9441h.f38854b == 2));
                                if (set != null) {
                                    for (C9439f c9439f2 : set) {
                                        c9439f.f38849b.add(c9439f2);
                                        c9439f2.f38850c.add(c9439f);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<C9439f> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (C9439f c9439f3 : hashSet) {
                    if (c9439f3.f38850c.isEmpty()) {
                        hashSet2.add(c9439f3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    C9439f c9439f4 = (C9439f) hashSet2.iterator().next();
                    hashSet2.remove(c9439f4);
                    i11++;
                    for (C9439f c9439f5 : c9439f4.f38849b) {
                        c9439f5.f38850c.remove(c9439f4);
                        if (c9439f5.f38850c.isEmpty()) {
                            hashSet2.add(c9439f5);
                        }
                    }
                }
                if (i11 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (C9439f c9439f6 : hashSet) {
                    if (!c9439f6.f38850c.isEmpty() && !c9439f6.f38849b.isEmpty()) {
                        arrayList2.add(c9439f6.f38848a);
                    }
                }
                throw new C9442i("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()), 12);
            }
            C9434a c9434a = (C9434a) it.next();
            C9439f c9439f7 = new C9439f(c9434a);
            for (Class cls : c9434a.f38833a) {
                boolean z9 = c9434a.f38835c == 0;
                C9440g c9440g = new C9440g(cls, !z9);
                if (!map.containsKey(c9440g)) {
                    map.put(c9440g, new HashSet());
                }
                Set set2 = (Set) map.get(c9440g);
                if (!set2.isEmpty() && z9) {
                    throw new IllegalArgumentException(AbstractC0073a.m161m("Multiple components provide ", cls, "."));
                }
                set2.add(c9439f7);
            }
        }
    }
}
