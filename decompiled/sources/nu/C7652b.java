package nu;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7322g;
import mu.AbstractC7329l;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11136jg;
import p522w9.AbstractC11287rf;

/* JADX INFO: renamed from: nu.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7652b extends AbstractC7322g implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public Object[] f32070a;

    /* JADX INFO: renamed from: b */
    public final int f32071b;

    /* JADX INFO: renamed from: c */
    public int f32072c;

    /* JADX INFO: renamed from: d */
    public final C7652b f32073d;

    /* JADX INFO: renamed from: e */
    public final C7654d f32074e;

    public C7652b(Object[] backing, int i11, int i12, C7652b c7652b, C7654d root) {
        AbstractC6405j.m14278f(backing, "backing");
        AbstractC6405j.m14278f(root, "root");
        this.f32070a = backing;
        this.f32071b = i11;
        this.f32072c = i12;
        this.f32073d = c7652b;
        this.f32074e = root;
        ((AbstractList) this).modCount = ((AbstractList) root).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m16171q();
        m16170l();
        m16169k(this.f32071b + this.f32072c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        m16171q();
        m16170l();
        int size = elements.size();
        m16168j(this.f32071b + this.f32072c, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m16171q();
        m16170l();
        m16173s(this.f32071b, this.f32072c);
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: e */
    public final int mo15650e() {
        m16170l();
        return this.f32072c;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m16170l();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f32070a;
            int i11 = this.f32072c;
            if (i11 == list.size()) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (AbstractC6405j.m14274b(objArr[this.f32071b + i12], list.get(i12))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: f */
    public final Object mo15651f(int i11) {
        m16171q();
        m16170l();
        int i12 = this.f32072c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        return m16172r(this.f32071b + i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        m16170l();
        int i12 = this.f32072c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        return this.f32070a[this.f32071b + i11];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m16170l();
        Object[] objArr = this.f32070a;
        int i11 = this.f32072c;
        int iHashCode = 1;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[this.f32071b + i12];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m16170l();
        for (int i11 = 0; i11 < this.f32072c; i11++) {
            if (AbstractC6405j.m14274b(this.f32070a[this.f32071b + i11], obj)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m16170l();
        return this.f32072c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final void m16168j(int i11, Collection collection, int i12) {
        ((AbstractList) this).modCount++;
        C7654d c7654d = this.f32074e;
        C7652b c7652b = this.f32073d;
        if (c7652b != null) {
            c7652b.m16168j(i11, collection, i12);
        } else {
            C7654d c7654d2 = C7654d.f32079d;
            c7654d.m16177j(i11, collection, i12);
        }
        this.f32070a = c7654d.f32080a;
        this.f32072c += i12;
    }

    /* JADX INFO: renamed from: k */
    public final void m16169k(int i11, Object obj) {
        ((AbstractList) this).modCount++;
        C7654d c7654d = this.f32074e;
        C7652b c7652b = this.f32073d;
        if (c7652b != null) {
            c7652b.m16169k(i11, obj);
        } else {
            C7654d c7654d2 = C7654d.f32079d;
            c7654d.m16178k(i11, obj);
        }
        this.f32070a = c7654d.f32080a;
        this.f32072c++;
    }

    /* JADX INFO: renamed from: l */
    public final void m16170l() {
        if (((AbstractList) this.f32074e).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m16170l();
        for (int i11 = this.f32072c - 1; i11 >= 0; i11--) {
            if (AbstractC6405j.m14274b(this.f32070a[this.f32071b + i11], obj)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: q */
    public final void m16171q() {
        if (this.f32074e.f32082c) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: r */
    public final Object m16172r(int i11) {
        Object objM16181r;
        ((AbstractList) this).modCount++;
        C7652b c7652b = this.f32073d;
        if (c7652b != null) {
            objM16181r = c7652b.m16172r(i11);
        } else {
            C7654d c7654d = C7654d.f32079d;
            objM16181r = this.f32074e.m16181r(i11);
        }
        this.f32072c--;
        return objM16181r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m16171q();
        m16170l();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo15651f(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        m16171q();
        m16170l();
        return m16174t(this.f32071b, this.f32072c, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        m16171q();
        m16170l();
        return m16174t(this.f32071b, this.f32072c, elements, true) > 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m16173s(int i11, int i12) {
        if (i12 > 0) {
            ((AbstractList) this).modCount++;
        }
        C7652b c7652b = this.f32073d;
        if (c7652b != null) {
            c7652b.m16173s(i11, i12);
        } else {
            C7654d c7654d = C7654d.f32079d;
            this.f32074e.m16182s(i11, i12);
        }
        this.f32072c -= i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        m16171q();
        m16170l();
        int i12 = this.f32072c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        Object[] objArr = this.f32070a;
        int i13 = this.f32071b;
        Object obj2 = objArr[i13 + i11];
        objArr[i13 + i11] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i11, int i12) {
        AbstractC11287rf.m20551b(i11, i12, this.f32072c);
        return new C7652b(this.f32070a, this.f32071b + i11, i12 - i11, this, this.f32074e);
    }

    /* JADX INFO: renamed from: t */
    public final int m16174t(int i11, int i12, Collection collection, boolean z9) {
        int iM16183t;
        C7652b c7652b = this.f32073d;
        if (c7652b != null) {
            iM16183t = c7652b.m16174t(i11, i12, collection, z9);
        } else {
            C7654d c7654d = C7654d.f32079d;
            iM16183t = this.f32074e.m16183t(i11, i12, collection, z9);
        }
        if (iM16183t > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f32072c -= iM16183t;
        return iM16183t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        m16170l();
        int length = array.length;
        int i11 = this.f32072c;
        int i12 = this.f32071b;
        if (length < i11) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f32070a, i12, i11 + i12, array.getClass());
            AbstractC6405j.m14277e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        AbstractC7329l.m15691h(0, i12, i11 + i12, this.f32070a, array);
        int i13 = this.f32072c;
        if (i13 < array.length) {
            array[i13] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m16170l();
        return AbstractC11136jg.m20434a(this.f32070a, this.f32071b, this.f32072c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        m16170l();
        int i12 = this.f32072c;
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        return new C7651a(this, i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        m16171q();
        m16170l();
        int i12 = this.f32072c;
        if (i11 >= 0 && i11 <= i12) {
            m16169k(this.f32071b + i11, obj);
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        m16171q();
        m16170l();
        int i12 = this.f32072c;
        if (i11 >= 0 && i11 <= i12) {
            int size = elements.size();
            m16168j(this.f32071b + i11, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m16170l();
        Object[] objArr = this.f32070a;
        int i11 = this.f32072c;
        int i12 = this.f32071b;
        return AbstractC7329l.m15698o(i12, i11 + i12, objArr);
    }
}
