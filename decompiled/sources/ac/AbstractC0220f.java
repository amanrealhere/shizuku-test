package ac;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;
import p578y9.AbstractC12580pf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ac.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0220f extends AbstractC0217c implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final C0216b f671b = new C0216b(C0231q.f701e, 0);

    /* JADX INFO: renamed from: q */
    public static C0231q m520q(int i11, Object[] objArr) {
        return i11 == 0 ? C0231q.f701e : new C0231q(i11, objArr);
    }

    /* JADX INFO: renamed from: r */
    public static C0231q m521r(Object... objArr) {
        int length = objArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(AbstractC8471a.m17545f(i11, "at index "));
            }
        }
        return m520q(objArr.length, objArr);
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC0220f m522s(Collection collection) {
        if (!(collection instanceof AbstractC0217c)) {
            return m521r(collection.toArray());
        }
        AbstractC0220f abstractC0220fMo506e = ((AbstractC0217c) collection).mo506e();
        if (!abstractC0220fMo506e.mo511l()) {
            return abstractC0220fMo506e;
        }
        Object[] array = abstractC0220fMo506e.toArray(AbstractC0217c.f664a);
        return m520q(array.length, array);
    }

    /* JADX INFO: renamed from: v */
    public static C0231q m523v(Object obj) {
        return m521r(obj);
    }

    @Override // java.util.List
    public final void add(int i11, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // ac.AbstractC0217c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: e */
    public final AbstractC0220f mo506e() {
        return this;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && Objects.equals(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i11 = 0; i11 < size; i11++) {
                        if (Objects.equals(get(i11), list.get(i11))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: f */
    public int mo507f(int i11, Object[] objArr) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            objArr[i11 + i12] = get(i12);
        }
        return i11 + size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i11 = 1;
        for (int i12 = 0; i12 < size; i12++) {
            i11 = ~(~(get(i12).hashCode() + (i11 * 31)));
        }
        return i11;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (obj.equals(get(i11))) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final Object remove(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final C0216b listIterator(int i11) {
        AbstractC12580pf.m22113j(i11, size());
        return isEmpty() ? f671b : new C0216b(this, i11);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: w */
    public AbstractC0220f subList(int i11, int i12) {
        AbstractC12580pf.m22114k(i11, i12, size());
        int i13 = i12 - i11;
        if (i13 == size()) {
            return this;
        }
        return i13 == 0 ? C0231q.f701e : new C0219e(this, i11, i13);
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
