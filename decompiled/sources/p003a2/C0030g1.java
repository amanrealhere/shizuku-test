package p003a2;

import bv.InterfaceC1205a;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.Predicate;
import kotlin.jvm.internal.AbstractC6404i;

/* JADX INFO: renamed from: a2.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0030g1 implements Collection, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f82a = new LinkedHashSet();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.f82a.add(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f82a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f82a.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f82a.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f82a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f82a.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.f82a.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f82a.remove(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f82a.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f82a.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC6404i.m14272b(this, objArr);
    }
}
