package p600z;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: z.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12929b implements Set {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12935e f47840a;

    public C12929b(C12935e c12935e) {
        this.f47840a = c12935e;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f47840a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f47840a.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f47840a.m22423j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        C12935e c12935e = this.f47840a;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return c12935e.f47858c == set.size() && c12935e.m22423j(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C12935e c12935e = this.f47840a;
        int iHashCode = 0;
        for (int i11 = c12935e.f47858c - 1; i11 >= 0; i11--) {
            Object objM22432f = c12935e.m22432f(i11);
            iHashCode += objM22432f == null ? 0 : objM22432f.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f47840a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C12927a(this.f47840a, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C12935e c12935e = this.f47840a;
        int iM22430d = c12935e.m22430d(obj);
        if (iM22430d < 0) {
            return false;
        }
        c12935e.m22433g(iM22430d);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f47840a.m22424k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f47840a.m22425l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f47840a.f47858c;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C12935e c12935e = this.f47840a;
        int i11 = c12935e.f47858c;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = c12935e.m22432f(i12);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C12935e c12935e = this.f47840a;
        int i11 = c12935e.f47858c;
        if (objArr.length < i11) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i11);
        }
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = c12935e.m22432f(i12);
        }
        if (objArr.length > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }
}
