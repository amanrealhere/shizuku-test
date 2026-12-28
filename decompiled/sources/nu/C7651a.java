package nu;

import bv.InterfaceC1205a;
import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: nu.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7651a implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final C7652b f32066a;

    /* JADX INFO: renamed from: b */
    public int f32067b;

    /* JADX INFO: renamed from: c */
    public int f32068c = -1;

    /* JADX INFO: renamed from: d */
    public int f32069d;

    public C7651a(C7652b c7652b, int i11) {
        this.f32066a = c7652b;
        this.f32067b = i11;
        this.f32069d = ((AbstractList) c7652b).modCount;
    }

    /* JADX INFO: renamed from: a */
    public final void m16166a() {
        if (((AbstractList) this.f32066a.f32074e).modCount != this.f32069d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        m16166a();
        int i11 = this.f32067b;
        this.f32067b = i11 + 1;
        C7652b c7652b = this.f32066a;
        c7652b.add(i11, obj);
        this.f32068c = -1;
        this.f32069d = ((AbstractList) c7652b).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f32067b < this.f32066a.f32072c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f32067b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m16166a();
        int i11 = this.f32067b;
        C7652b c7652b = this.f32066a;
        if (i11 >= c7652b.f32072c) {
            throw new NoSuchElementException();
        }
        this.f32067b = i11 + 1;
        this.f32068c = i11;
        return c7652b.f32070a[c7652b.f32071b + i11];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f32067b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m16166a();
        int i11 = this.f32067b;
        if (i11 <= 0) {
            throw new NoSuchElementException();
        }
        int i12 = i11 - 1;
        this.f32067b = i12;
        this.f32068c = i12;
        C7652b c7652b = this.f32066a;
        return c7652b.f32070a[c7652b.f32071b + i12];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f32067b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m16166a();
        int i11 = this.f32068c;
        if (i11 == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        C7652b c7652b = this.f32066a;
        c7652b.mo15651f(i11);
        this.f32067b = this.f32068c;
        this.f32068c = -1;
        this.f32069d = ((AbstractList) c7652b).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m16166a();
        int i11 = this.f32068c;
        if (i11 == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        this.f32066a.set(i11, obj);
    }
}
