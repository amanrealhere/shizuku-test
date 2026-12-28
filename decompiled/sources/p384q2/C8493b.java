package p384q2;

import bv.InterfaceC1205a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: q2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8493b implements Collection, InterfaceC1205a {

    /* JADX INFO: renamed from: c */
    public static final C8493b f36007c = new C8493b(C7339v.f30921a);

    /* JADX INFO: renamed from: a */
    public final List f36008a;

    /* JADX INFO: renamed from: b */
    public final int f36009b;

    public C8493b(List list) {
        this.f36008a = list;
        this.f36009b = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof C8492a)) {
            return false;
        }
        return this.f36008a.contains((C8492a) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f36008a.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8493b) {
            return AbstractC6405j.m14274b(this.f36008a, ((C8493b) obj).f36008a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f36008a.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f36008a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f36008a.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f36009b;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    public final String toString() {
        return AbstractC8471a.m17551l(new StringBuilder("LocaleList(localeList="), this.f36008a, ')');
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC6404i.m14272b(this, objArr);
    }
}
