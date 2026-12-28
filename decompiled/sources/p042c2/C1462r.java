package p042c2;

import bv.InterfaceC1205a;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: c2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1462r implements List, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final int f5899a;

    /* JADX INFO: renamed from: b */
    public final int f5900b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1465s f5901c;

    public C1462r(C1465s c1465s, int i11, int i12) {
        this.f5901c = c1465s;
        this.f5899a = i11;
        this.f5900b = i12;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i11, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC4518k) && indexOf((AbstractC4518k) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC4518k) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        Object obj = this.f5901c.f5904a[i11 + this.f5899a];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC4518k) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC4518k)) {
            return -1;
        }
        AbstractC4518k abstractC4518k = (AbstractC4518k) obj;
        int i11 = this.f5899a;
        int i12 = this.f5900b;
        if (i11 <= i12) {
            int i13 = i11;
            while (!AbstractC6405j.m14274b(this.f5901c.f5904a[i13], abstractC4518k)) {
                if (i13 != i12) {
                    i13++;
                }
            }
            return i13 - i11;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i11 = this.f5899a;
        return new C1459q(this.f5901c, i11, i11, this.f5900b);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC4518k)) {
            return -1;
        }
        AbstractC4518k abstractC4518k = (AbstractC4518k) obj;
        int i11 = this.f5900b;
        int i12 = this.f5899a;
        if (i12 <= i11) {
            while (!AbstractC6405j.m14274b(this.f5901c.f5904a[i11], abstractC4518k)) {
                if (i11 != i12) {
                    i11--;
                }
            }
            return i11 - i12;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int i11 = this.f5899a;
        return new C1459q(this.f5901c, i11, i11, this.f5900b);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i11, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f5900b - this.f5899a;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        int i13 = this.f5899a;
        return new C1462r(this.f5901c, i11 + i13, i13 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        int i12 = this.f5899a;
        int i13 = this.f5900b;
        return new C1459q(this.f5901c, i11 + i12, i12, i13);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC6404i.m14272b(this, objArr);
    }
}
