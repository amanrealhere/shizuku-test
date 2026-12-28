package mu;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.SequencedCollection;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3903p0;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p200hv.C5479h;
import p233j4.C6078q0;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12166p;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: mu.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7332o extends AbstractC7337t {
    /* JADX INFO: renamed from: A */
    public static boolean m15710A(Iterable iterable, Object obj) {
        int iIndexOf;
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i11 = 0;
            for (Object obj2 : iterable) {
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                if (AbstractC6405j.m14274b(obj, obj2)) {
                    iIndexOf = i11;
                } else {
                    i11++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    /* JADX INFO: renamed from: A0 */
    public static Set m15711A0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return AbstractC7325h0.m15659g(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(collection.size()));
                m15757s0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            m15757s0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : AbstractC7325h0.m15659g(linkedHashSet2.iterator().next());
            }
        }
        return C7341x.f30923a;
    }

    /* JADX INFO: renamed from: B */
    public static List m15712B(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        return m15762v0(m15770z0(iterable));
    }

    /* JADX INFO: renamed from: B0 */
    public static C7331n m15713B0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        return new C7331n(1, new C6078q0(6, iterable));
    }

    /* JADX INFO: renamed from: C */
    public static List m15714C(Iterable iterable, int i11) {
        ArrayList arrayList;
        AbstractC6405j.m14278f(iterable, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Requested element count ", " is less than zero.").toString());
        }
        if (i11 == 0) {
            return m15762v0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i11;
            if (size <= 0) {
                return C7339v.f30921a;
            }
            if (size == 1) {
                return AbstractC7333p.m15779i(m15728P(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i11 < size2) {
                        arrayList.add(list.get(i11));
                        i11++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i11);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i12 = 0;
        for (Object obj : iterable) {
            if (i12 >= i11) {
                arrayList.add(obj);
            } else {
                i12++;
            }
        }
        return AbstractC7333p.m15783m(arrayList);
    }

    /* JADX INFO: renamed from: C0 */
    public static ArrayList m15715C0(Iterable iterable, Iterable other) {
        AbstractC6405j.m14278f(iterable, "<this>");
        AbstractC6405j.m14278f(other, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC7333p.m15774d(iterable, 10), AbstractC7333p.m15774d(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    public static List m15716D(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return m15755q0(list, size);
    }

    /* JADX INFO: renamed from: E */
    public static Object m15717E(Iterable iterable, int i11) {
        AbstractC6405j.m14278f(iterable, "<this>");
        boolean z9 = iterable instanceof List;
        if (z9) {
            return ((List) iterable).get(i11);
        }
        C3247b c3247b = new C3247b(i11, 7);
        if (z9) {
            List list = (List) iterable;
            if (i11 >= 0 && i11 < list.size()) {
                return list.get(i11);
            }
            c3247b.invoke(Integer.valueOf(i11));
            throw null;
        }
        if (i11 < 0) {
            c3247b.invoke(Integer.valueOf(i11));
            throw null;
        }
        int i12 = 0;
        for (Object obj : iterable) {
            int i13 = i12 + 1;
            if (i11 == i12) {
                return obj;
            }
            i12 = i13;
        }
        c3247b.invoke(Integer.valueOf(i11));
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public static ArrayList m15718F(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public static Object m15719G(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof List) {
            return m15720H((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: H */
    public static Object m15720H(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: I */
    public static Object m15721I(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public static Object m15722J(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: K */
    public static Object m15723K(int i11, List list) {
        AbstractC6405j.m14278f(list, "<this>");
        if (i11 < 0 || i11 >= list.size()) {
            return null;
        }
        return list.get(i11);
    }

    /* JADX INFO: renamed from: L */
    public static Set m15724L(Iterable iterable, Iterable other) {
        AbstractC6405j.m14278f(iterable, "<this>");
        AbstractC6405j.m14278f(other, "other");
        Set setM15770z0 = m15770z0(iterable);
        setM15770z0.retainAll(other instanceof Collection ? (Collection) other : m15762v0(other));
        return setM15770z0;
    }

    /* JADX INFO: renamed from: M */
    public static final void m15725M(Iterable iterable, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, CharSequence charSequence, Function1 function1) throws IOException {
        AbstractC6405j.m14278f(iterable, "<this>");
        AbstractC6405j.m14278f(buffer, "buffer");
        AbstractC6405j.m14278f(separator, "separator");
        AbstractC6405j.m14278f(prefix, "prefix");
        AbstractC6405j.m14278f(postfix, "postfix");
        buffer.append(prefix);
        int i11 = 0;
        for (Object obj : iterable) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            AbstractC12166p.m21680a(buffer, obj, function1);
        }
        buffer.append(postfix);
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ void m15726N(Iterable iterable, Appendable appendable, String str, String str2, String str3, Function1 function1, int i11) throws IOException {
        if ((i11 & 2) != 0) {
            str = ArcCommonLog.TAG_COMMA;
        }
        String str4 = str;
        String str5 = (i11 & 4) != 0 ? "" : str2;
        String str6 = (i11 & 8) != 0 ? "" : str3;
        if ((i11 & 64) != 0) {
            function1 = null;
        }
        m15725M(iterable, appendable, str4, str5, str6, "...", function1);
    }

    /* JADX INFO: renamed from: O */
    public static String m15727O(Iterable iterable, String str, String str2, String str3, Function1 function1, int i11) {
        if ((i11 & 1) != 0) {
            str = ArcCommonLog.TAG_COMMA;
        }
        String separator = str;
        String prefix = (i11 & 2) != 0 ? "" : str2;
        String str4 = (i11 & 4) != 0 ? "" : str3;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        AbstractC6405j.m14278f(iterable, "<this>");
        AbstractC6405j.m14278f(separator, "separator");
        AbstractC6405j.m14278f(prefix, "prefix");
        StringBuilder sb2 = new StringBuilder();
        m15725M(iterable, sb2, separator, prefix, str4, "...", function1);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: P */
    public static Object m15728P(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof List) {
            return m15729Q((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: Q */
    public static Object m15729Q(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC7333p.m15778h(list));
    }

    /* JADX INFO: renamed from: R */
    public static Object m15730R(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: S */
    public static Comparable m15731S(SequencedCollection sequencedCollection) {
        Iterator it = sequencedCollection.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: T */
    public static double m15732T(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    /* JADX INFO: renamed from: U */
    public static float m15733U(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return fFloatValue;
    }

    /* JADX INFO: renamed from: V */
    public static Comparable m15734V(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: W */
    public static Comparable m15735W(Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: X */
    public static double m15736X(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    /* JADX INFO: renamed from: Y */
    public static float m15737Y(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
        }
        return fFloatValue;
    }

    /* JADX INFO: renamed from: Z */
    public static Comparable m15738Z(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: a0 */
    public static Object m15739a0(Iterable iterable, Comparator comparator) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX INFO: renamed from: b0 */
    public static ArrayList m15740b0(Iterable iterable, Object obj) {
        AbstractC6405j.m14278f(iterable, "<this>");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
        boolean z9 = false;
        for (Object obj2 : iterable) {
            boolean z11 = true;
            if (!z9 && AbstractC6405j.m14274b(obj2, obj)) {
                z9 = true;
                z11 = false;
            }
            if (z11) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c0 */
    public static List m15741c0(Iterable iterable, List list) {
        AbstractC6405j.m14278f(list, "<this>");
        Collection collectionM15762v0 = iterable instanceof Collection ? (Collection) iterable : m15762v0(iterable);
        if (collectionM15762v0.isEmpty()) {
            return m15762v0(list);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!collectionM15762v0.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d0 */
    public static ArrayList m15742d0(Iterable iterable, Iterable iterable2) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m15744f0((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        AbstractC7337t.m15788r(arrayList, iterable);
        AbstractC7337t.m15788r(arrayList, iterable2);
        return arrayList;
    }

    /* JADX INFO: renamed from: e0 */
    public static ArrayList m15743e0(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return m15745g0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        AbstractC7337t.m15788r(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: f0 */
    public static ArrayList m15744f0(Collection collection, Iterable elements) {
        AbstractC6405j.m14278f(collection, "<this>");
        AbstractC6405j.m14278f(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC7337t.m15788r(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: g0 */
    public static ArrayList m15745g0(Collection collection, Object obj) {
        AbstractC6405j.m14278f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: h0 */
    public static Object m15746h0(Collection collection) {
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        AbstractC6405j.m14278f(collection, "<this>");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return m15717E(collection, AbstractC4894d.f23327a.m12351g(collection.size()));
    }

    /* JADX INFO: renamed from: i0 */
    public static List m15747i0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m15762v0(iterable);
        }
        List listM15768y0 = m15768y0(iterable);
        Collections.reverse(listM15768y0);
        return listM15768y0;
    }

    /* JADX INFO: renamed from: j0 */
    public static Object m15748j0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof List) {
            return m15749k0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* JADX INFO: renamed from: k0 */
    public static Object m15749k0(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* JADX INFO: renamed from: l0 */
    public static Object m15750l0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    /* JADX INFO: renamed from: m0 */
    public static Object m15751m0(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public static List m15752n0(List list, C5479h indices) {
        AbstractC6405j.m14278f(list, "<this>");
        AbstractC6405j.m14278f(indices, "indices");
        return indices.isEmpty() ? C7339v.f30921a : m15762v0(list.subList(indices.f25222a, indices.f25223b + 1));
    }

    /* JADX INFO: renamed from: o0 */
    public static List m15753o0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listM15768y0 = m15768y0(iterable);
            if (((ArrayList) listM15768y0).size() > 1) {
                Collections.sort(listM15768y0);
            }
            return listM15768y0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m15762v0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        AbstractC6405j.m14278f(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return AbstractC7329l.m15686c(array);
    }

    /* JADX INFO: renamed from: p0 */
    public static List m15754p0(Iterable iterable, Comparator comparator) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listM15768y0 = m15768y0(iterable);
            AbstractC7336s.m15787q(listM15768y0, comparator);
            return listM15768y0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m15762v0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        AbstractC6405j.m14278f(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return AbstractC7329l.m15686c(array);
    }

    /* JADX INFO: renamed from: q0 */
    public static List m15755q0(Iterable iterable, int i11) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Requested element count ", " is less than zero.").toString());
        }
        if (i11 == 0) {
            return C7339v.f30921a;
        }
        if (iterable instanceof Collection) {
            if (i11 >= ((Collection) iterable).size()) {
                return m15762v0(iterable);
            }
            if (i11 == 1) {
                return AbstractC7333p.m15779i(m15719G(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i11);
        Iterator it = iterable.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i12++;
            if (i12 == i11) {
                break;
            }
        }
        return AbstractC7333p.m15783m(arrayList);
    }

    /* JADX INFO: renamed from: r0 */
    public static byte[] m15756r0(ArrayList arrayList) {
        byte[] bArr = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            bArr[i11] = ((Number) it.next()).byteValue();
            i11++;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: s0 */
    public static void m15757s0(Iterable iterable, AbstractCollection abstractCollection) {
        AbstractC6405j.m14278f(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: t0 */
    public static float[] m15758t0(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        float[] fArr = new float[list.size()];
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            fArr[i11] = ((Number) it.next()).floatValue();
            i11++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: u */
    public static final int m15759u(int i11, List list) {
        if (i11 >= 0 && i11 <= AbstractC7333p.m15778h(list)) {
            return AbstractC7333p.m15778h(list) - i11;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Element index ", " must be in range [");
        sbM19444j.append(new C5479h(0, AbstractC7333p.m15778h(list), 1));
        sbM19444j.append("].");
        throw new IndexOutOfBoundsException(sbM19444j.toString());
    }

    /* JADX INFO: renamed from: u0 */
    public static int[] m15760u0(List list) {
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = ((Number) it.next()).intValue();
            i11++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: v */
    public static final int m15761v(int i11, List list) {
        if (i11 >= 0 && i11 <= list.size()) {
            return list.size() - i11;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Position index ", " must be in range [");
        sbM19444j.append(new C5479h(0, list.size(), 1));
        sbM19444j.append("].");
        throw new IndexOutOfBoundsException(sbM19444j.toString());
    }

    /* JADX INFO: renamed from: v0 */
    public static List m15762v0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return AbstractC7333p.m15783m(m15768y0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C7339v.f30921a;
        }
        if (size != 1) {
            return m15766x0(collection);
        }
        return AbstractC7333p.m15779i(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: w */
    public static boolean m15763w(ArrayList arrayList) {
        return !arrayList.isEmpty();
    }

    /* JADX INFO: renamed from: w0 */
    public static long[] m15764w0(ArrayList arrayList) {
        long[] jArr = new long[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = ((Number) it.next()).longValue();
            i11++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: x */
    public static C3903p0 m15765x(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        return new C3903p0(2, iterable);
    }

    /* JADX INFO: renamed from: x0 */
    public static ArrayList m15766x0(Collection collection) {
        AbstractC6405j.m14278f(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: y */
    public static double m15767y(List list) {
        AbstractC6405j.m14278f(list, "<this>");
        Iterator it = list.iterator();
        double dFloatValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) ((Number) it.next()).floatValue();
            i11++;
            if (i11 < 0) {
                AbstractC7333p.m15784n();
                throw null;
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i11);
    }

    /* JADX INFO: renamed from: y0 */
    public static final List m15768y0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m15766x0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m15757s0(iterable, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public static double m15769z(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double dIntValue = 0.0d;
        int i11 = 0;
        while (it.hasNext()) {
            dIntValue += (double) ((Number) it.next()).intValue();
            i11++;
            if (i11 < 0) {
                AbstractC7333p.m15784n();
                throw null;
            }
        }
        if (i11 == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i11);
    }

    /* JADX INFO: renamed from: z0 */
    public static Set m15770z0(Iterable iterable) {
        AbstractC6405j.m14278f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m15757s0(iterable, linkedHashSet);
        return linkedHashSet;
    }
}
