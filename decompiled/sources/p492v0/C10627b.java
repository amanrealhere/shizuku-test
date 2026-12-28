package p492v0;

import bv.InterfaceC1207c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12753z9;

/* JADX INFO: renamed from: v0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10627b implements List, InterfaceC1207c {

    /* JADX INFO: renamed from: a */
    public final Object f42450a;

    /* JADX INFO: renamed from: b */
    public final int f42451b;

    /* JADX INFO: renamed from: c */
    public int f42452c;

    public C10627b(int i11, int i12, List list) {
        this.f42450a = list;
        this.f42451b = i11;
        this.f42452c = i12;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i11 = this.f42452c;
        this.f42452c = i11 + 1;
        this.f42450a.add(i11, obj);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        this.f42450a.addAll(i11 + this.f42451b, collection);
        this.f42452c = collection.size() + this.f42452c;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i11 = this.f42452c - 1;
        int i12 = this.f42451b;
        if (i12 <= i11) {
            while (true) {
                this.f42450a.remove(i11);
                if (i11 == i12) {
                    break;
                } else {
                    i11--;
                }
            }
        }
        this.f42452c = i12;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i11 = this.f42452c;
        for (int i12 = this.f42451b; i12 < i11; i12++) {
            if (AbstractC6405j.m14274b(this.f42450a.get(i12), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12753z9.m22253a(i11, this);
        return this.f42450a.get(i11 + this.f42451b);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i11 = this.f42452c;
        int i12 = this.f42451b;
        for (int i13 = i12; i13 < i11; i13++) {
            if (AbstractC6405j.m14274b(this.f42450a.get(i13), obj)) {
                return i13 - i12;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f42452c == this.f42451b;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C10628c(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i11 = this.f42452c - 1;
        int i12 = this.f42451b;
        if (i12 > i11) {
            return -1;
        }
        while (!AbstractC6405j.m14274b(this.f42450a.get(i11), obj)) {
            if (i11 == i12) {
                return -1;
            }
            i11--;
        }
        return i11 - i12;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C10628c(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i11 = this.f42452c;
        for (int i12 = this.f42451b; i12 < i11; i12++) {
            ?? r5 = this.f42450a;
            if (AbstractC6405j.m14274b(r5.get(i12), obj)) {
                r5.remove(i12);
                this.f42452c--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i11 = this.f42452c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i11 != this.f42452c;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i11 = this.f42452c;
        int i12 = i11 - 1;
        int i13 = this.f42451b;
        if (i13 <= i12) {
            while (true) {
                ?? r5 = this.f42450a;
                if (!collection.contains(r5.get(i12))) {
                    r5.remove(i12);
                    this.f42452c--;
                }
                if (i12 == i13) {
                    break;
                }
                i12--;
            }
        }
        return i11 != this.f42452c;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        AbstractC12753z9.m22253a(i11, this);
        return this.f42450a.set(i11 + this.f42451b, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f42452c - this.f42451b;
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        AbstractC12753z9.m22254b(i11, i12, this);
        return new C10627b(i11, i12, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i11, Object obj) {
        this.f42450a.add(i11 + this.f42451b, obj);
        this.f42452c++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        return new C10628c(i11, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC6404i.m14272b(this, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f42450a.addAll(this.f42452c, collection);
        this.f42452c = collection.size() + this.f42452c;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i11) {
        AbstractC12753z9.m22253a(i11, this);
        Object objRemove = this.f42450a.remove(i11 + this.f42451b);
        this.f42452c--;
        return objRemove;
    }
}
