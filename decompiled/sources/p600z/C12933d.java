package p600z;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: z.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12933d implements Collection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12935e f47847a;

    public C12933d(C12935e c12935e) {
        this.f47847a = c12935e;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f47847a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f47847a.m22427a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f47847a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C12927a(this.f47847a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C12935e c12935e = this.f47847a;
        int iM22427a = c12935e.m22427a(obj);
        if (iM22427a < 0) {
            return false;
        }
        c12935e.m22433g(iM22427a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C12935e c12935e = this.f47847a;
        int i11 = c12935e.f47858c;
        int i12 = 0;
        boolean z9 = false;
        while (i12 < i11) {
            if (collection.contains(c12935e.m22435i(i12))) {
                c12935e.m22433g(i12);
                i12--;
                i11--;
                z9 = true;
            }
            i12++;
        }
        return z9;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C12935e c12935e = this.f47847a;
        int i11 = c12935e.f47858c;
        int i12 = 0;
        boolean z9 = false;
        while (i12 < i11) {
            if (!collection.contains(c12935e.m22435i(i12))) {
                c12935e.m22433g(i12);
                i12--;
                i11--;
                z9 = true;
            }
            i12++;
        }
        return z9;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f47847a.f47858c;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C12935e c12935e = this.f47847a;
        int i11 = c12935e.f47858c;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = c12935e.m22435i(i12);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C12935e c12935e = this.f47847a;
        int i11 = c12935e.f47858c;
        if (objArr.length < i11) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i11);
        }
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = c12935e.m22435i(i12);
        }
        if (objArr.length > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }
}
