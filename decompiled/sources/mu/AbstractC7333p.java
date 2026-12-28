package mu;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import nu.C7654d;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p545x9.AbstractC11726g0;

/* JADX INFO: renamed from: mu.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7333p {
    /* JADX INFO: renamed from: a */
    public static ArrayList m15771a(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C7327j(objArr, true));
    }

    /* JADX INFO: renamed from: b */
    public static int m15772b(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        AbstractC6405j.m14278f(arrayList, "<this>");
        int size2 = arrayList.size();
        int i11 = 0;
        if (size < 0) {
            throw new IllegalArgumentException(AbstractC6317a.m14167k("fromIndex (", ") is greater than toIndex (", ").", 0, size));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14167k("toIndex (", ") is greater than size (", ").", size, size2));
        }
        int i12 = size - 1;
        while (i11 <= i12) {
            int i13 = (i11 + i12) >>> 1;
            int iM21021b = AbstractC11726g0.m21021b((Comparable) arrayList.get(i13), comparable);
            if (iM21021b < 0) {
                i11 = i13 + 1;
            } else {
                if (iM21021b <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: renamed from: c */
    public static C7654d m15773c(C7654d c7654d) {
        c7654d.m16179l();
        c7654d.f32082c = true;
        return c7654d.f32081b > 0 ? c7654d : C7654d.f32079d;
    }

    /* JADX INFO: renamed from: d */
    public static int m15774d(Iterable iterable, int i11) {
        AbstractC6405j.m14278f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i11;
    }

    /* JADX INFO: renamed from: e */
    public static C7654d m15775e() {
        return new C7654d(10);
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m15776f(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, (Iterable) it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static C5479h m15777g(Collection collection) {
        AbstractC6405j.m14278f(collection, "<this>");
        return new C5479h(0, collection.size() - 1, 1);
    }

    /* JADX INFO: renamed from: h */
    public static int m15778h(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: i */
    public static List m15779i(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        AbstractC6405j.m14277e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX INFO: renamed from: j */
    public static List m15780j(Object... elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return elements.length > 0 ? AbstractC7329l.m15686c(elements) : C7339v.f30921a;
    }

    /* JADX INFO: renamed from: k */
    public static List m15781k(Object obj) {
        return obj != null ? m15779i(obj) : C7339v.f30921a;
    }

    /* JADX INFO: renamed from: l */
    public static ArrayList m15782l(Object... elements) {
        AbstractC6405j.m14278f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new C7327j(elements, true));
    }

    /* JADX INFO: renamed from: m */
    public static final List m15783m(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : m15779i(list.get(0));
        }
        return C7339v.f30921a;
    }

    /* JADX INFO: renamed from: n */
    public static void m15784n() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: o */
    public static void m15785o() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* JADX INFO: renamed from: p */
    public static Pair m15786p(ArrayList arrayList) {
        int iM15774d = m15774d(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(iM15774d);
        ArrayList arrayList3 = new ArrayList(iM15774d);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList2.add(pair.f28131a);
            arrayList3.add(pair.f28132b);
        }
        return new Pair(arrayList2, arrayList3);
    }
}
