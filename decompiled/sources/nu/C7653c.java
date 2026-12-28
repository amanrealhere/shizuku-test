package nu;

import bv.InterfaceC1205a;
import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: nu.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7653c implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final C7654d f32075a;

    /* JADX INFO: renamed from: b */
    public int f32076b;

    /* JADX INFO: renamed from: c */
    public int f32077c = -1;

    /* JADX INFO: renamed from: d */
    public int f32078d;

    public C7653c(C7654d c7654d, int i11) {
        this.f32075a = c7654d;
        this.f32076b = i11;
        this.f32078d = ((AbstractList) c7654d).modCount;
    }

    /* JADX INFO: renamed from: a */
    public final void m16175a() {
        if (((AbstractList) this.f32075a).modCount != this.f32078d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        m16175a();
        int i11 = this.f32076b;
        this.f32076b = i11 + 1;
        C7654d c7654d = this.f32075a;
        c7654d.add(i11, obj);
        this.f32077c = -1;
        this.f32078d = ((AbstractList) c7654d).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f32076b < this.f32075a.f32081b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f32076b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m16175a();
        int i11 = this.f32076b;
        C7654d c7654d = this.f32075a;
        if (i11 >= c7654d.f32081b) {
            throw new NoSuchElementException();
        }
        this.f32076b = i11 + 1;
        this.f32077c = i11;
        return c7654d.f32080a[i11];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f32076b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m16175a();
        int i11 = this.f32076b;
        if (i11 <= 0) {
            throw new NoSuchElementException();
        }
        int i12 = i11 - 1;
        this.f32076b = i12;
        this.f32077c = i12;
        return this.f32075a.f32080a[i12];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f32076b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m16175a();
        int i11 = this.f32077c;
        if (i11 == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        C7654d c7654d = this.f32075a;
        c7654d.mo15651f(i11);
        this.f32076b = this.f32077c;
        this.f32077c = -1;
        this.f32078d = ((AbstractList) c7654d).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m16175a();
        int i11 = this.f32077c;
        if (i11 == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        this.f32075a.set(i11, obj);
    }
}
