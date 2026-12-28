package mu;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mu.t */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7337t extends AbstractC7336s {
    /* JADX INFO: renamed from: r */
    public static void m15788r(Collection collection, Iterable elements) {
        AbstractC6405j.m14278f(collection, "<this>");
        AbstractC6405j.m14278f(elements, "elements");
        if (elements instanceof Collection) {
            collection.addAll((Collection) elements);
            return;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m15789s(Collection collection, Object[] elements) {
        AbstractC6405j.m14278f(collection, "<this>");
        AbstractC6405j.m14278f(elements, "elements");
        collection.addAll(AbstractC7329l.m15686c(elements));
    }

    /* JADX INFO: renamed from: t */
    public static Object m15790t(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(AbstractC7333p.m15778h(list));
    }
}
