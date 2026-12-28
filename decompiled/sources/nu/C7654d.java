package nu;

import com.google.protobuf.EnumC1814f0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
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

/* JADX INFO: renamed from: nu.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7654d extends AbstractC7322g implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d */
    public static final C7654d f32079d;

    /* JADX INFO: renamed from: a */
    public Object[] f32080a;

    /* JADX INFO: renamed from: b */
    public int f32081b;

    /* JADX INFO: renamed from: c */
    public boolean f32082c;

    static {
        C7654d c7654d = new C7654d(0);
        c7654d.f32082c = true;
        f32079d = c7654d;
    }

    public C7654d(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f32080a = new Object[i11];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m16179l();
        int i11 = this.f32081b;
        ((AbstractList) this).modCount++;
        m16180q(i11, 1);
        this.f32080a[i11] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        m16179l();
        int size = elements.size();
        m16177j(this.f32081b, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m16179l();
        m16182s(0, this.f32081b);
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: e */
    public final int mo15650e() {
        return this.f32081b;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f32080a;
            int i11 = this.f32081b;
            if (i11 == list.size()) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (AbstractC6405j.m14274b(objArr[i12], list.get(i12))) {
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
        m16179l();
        int i12 = this.f32081b;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        return m16181r(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        int i12 = this.f32081b;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        return this.f32080a[i11];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f32080a;
        int i11 = this.f32081b;
        int iHashCode = 1;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[i12];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i11 = 0; i11 < this.f32081b; i11++) {
            if (AbstractC6405j.m14274b(this.f32080a[i11], obj)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f32081b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final void m16177j(int i11, Collection collection, int i12) {
        ((AbstractList) this).modCount++;
        m16180q(i11, i12);
        Iterator it = collection.iterator();
        for (int i13 = 0; i13 < i12; i13++) {
            this.f32080a[i11 + i13] = it.next();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m16178k(int i11, Object obj) {
        ((AbstractList) this).modCount++;
        m16180q(i11, 1);
        this.f32080a[i11] = obj;
    }

    /* JADX INFO: renamed from: l */
    public final void m16179l() {
        if (this.f32082c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i11 = this.f32081b - 1; i11 >= 0; i11--) {
            if (AbstractC6405j.m14274b(this.f32080a[i11], obj)) {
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
    public final void m16180q(int i11, int i12) {
        int i13 = this.f32081b + i12;
        if (i13 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f32080a;
        if (i13 > objArr.length) {
            int length = objArr.length;
            int i14 = length + (length >> 1);
            if (i14 - i13 < 0) {
                i14 = i13;
            }
            if (i14 - 2147483639 > 0) {
                i14 = i13 > 2147483639 ? EnumC1814f0.EDITION_MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i14);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            this.f32080a = objArrCopyOf;
        }
        Object[] objArr2 = this.f32080a;
        AbstractC7329l.m15691h(i11 + i12, i11, this.f32081b, objArr2, objArr2);
        this.f32081b += i12;
    }

    /* JADX INFO: renamed from: r */
    public final Object m16181r(int i11) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f32080a;
        Object obj = objArr[i11];
        AbstractC7329l.m15691h(i11, i11 + 1, this.f32081b, objArr, objArr);
        Object[] objArr2 = this.f32080a;
        int i12 = this.f32081b - 1;
        AbstractC6405j.m14278f(objArr2, "<this>");
        objArr2[i12] = null;
        this.f32081b--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m16179l();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo15651f(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        m16179l();
        return m16183t(0, this.f32081b, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        m16179l();
        return m16183t(0, this.f32081b, elements, true) > 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m16182s(int i11, int i12) {
        if (i12 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f32080a;
        AbstractC7329l.m15691h(i11, i11 + i12, this.f32081b, objArr, objArr);
        Object[] objArr2 = this.f32080a;
        int i13 = this.f32081b;
        AbstractC11136jg.m20435b(i13 - i12, i13, objArr2);
        this.f32081b -= i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        m16179l();
        int i12 = this.f32081b;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        Object[] objArr = this.f32080a;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i11, int i12) {
        AbstractC11287rf.m20551b(i11, i12, this.f32081b);
        return new C7652b(this.f32080a, i11, i12 - i11, null, this);
    }

    /* JADX INFO: renamed from: t */
    public final int m16183t(int i11, int i12, Collection collection, boolean z9) {
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i11 + i13;
            if (collection.contains(this.f32080a[i15]) == z9) {
                Object[] objArr = this.f32080a;
                i13++;
                objArr[i14 + i11] = objArr[i15];
                i14++;
            } else {
                i13++;
            }
        }
        int i16 = i12 - i14;
        Object[] objArr2 = this.f32080a;
        AbstractC7329l.m15691h(i11 + i14, i12 + i11, this.f32081b, objArr2, objArr2);
        Object[] objArr3 = this.f32080a;
        int i17 = this.f32081b;
        AbstractC11136jg.m20435b(i17 - i16, i17, objArr3);
        if (i16 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f32081b -= i16;
        return i16;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        int length = array.length;
        int i11 = this.f32081b;
        if (length < i11) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f32080a, 0, i11, array.getClass());
            AbstractC6405j.m14277e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        AbstractC7329l.m15691h(0, 0, i11, this.f32080a, array);
        int i12 = this.f32081b;
        if (i12 < array.length) {
            array[i12] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC11136jg.m20434a(this.f32080a, 0, this.f32081b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        int i12 = this.f32081b;
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
        }
        return new C7653c(this, i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        m16179l();
        int i12 = this.f32081b;
        if (i11 >= 0 && i11 <= i12) {
            int size = elements.size();
            m16177j(i11, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        m16179l();
        int i12 = this.f32081b;
        if (i11 >= 0 && i11 <= i12) {
            ((AbstractList) this).modCount++;
            m16180q(i11, 1);
            this.f32080a[i11] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return AbstractC7329l.m15698o(0, this.f32081b, this.f32080a);
    }
}
