package p492v0;

import bv.InterfaceC1207c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12753z9;

/* JADX INFO: renamed from: v0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10626a implements List, InterfaceC1207c {

    /* JADX INFO: renamed from: a */
    public final C10629d f42449a;

    public C10626a(C10629d c10629d) {
        this.f42449a = c10629d;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f42449a.m19930b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        C10629d c10629d = this.f42449a;
        return c10629d.m19933f(c10629d.f42457c, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f42449a.m19935h();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f42449a.m19936i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        C10629d c10629d = this.f42449a;
        c10629d.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!c10629d.m19936i(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12753z9.m22253a(i11, this);
        return this.f42449a.f42455a[i11];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f42449a.m19938k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f42449a.m19939l();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C10628c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        C10629d c10629d = this.f42449a;
        int i11 = c10629d.f42457c;
        if (i11 <= 0) {
            return -1;
        }
        int i12 = i11 - 1;
        Object[] objArr = c10629d.f42455a;
        while (!AbstractC6405j.m14274b(obj, objArr[i12])) {
            i12--;
            if (i12 < 0) {
                return -1;
            }
        }
        return i12;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C10628c(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f42449a.m19941n(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        C10629d c10629d = this.f42449a;
        c10629d.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i11 = c10629d.f42457c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c10629d.m19941n(it.next());
        }
        return i11 != c10629d.f42457c;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C10629d c10629d = this.f42449a;
        int i11 = c10629d.f42457c;
        for (int i12 = i11 - 1; -1 < i12; i12--) {
            if (!collection.contains(c10629d.f42455a[i12])) {
                c10629d.m19942o(i12);
            }
        }
        return i11 != c10629d.f42457c;
    }

    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        AbstractC12753z9.m22253a(i11, this);
        Object[] objArr = this.f42449a.f42455a;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f42449a.f42457c;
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

    @Override // java.util.List
    public final void add(int i11, Object obj) {
        this.f42449a.m19929a(i11, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        return new C10628c(i11, this);
    }

    @Override // java.util.List
    public final Object remove(int i11) {
        AbstractC12753z9.m22253a(i11, this);
        return this.f42449a.m19942o(i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC6404i.m14272b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        return this.f42449a.m19933f(i11, collection);
    }
}
