package lu;

import bv.InterfaceC1205a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6404i;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p083d4.C3905q0;

/* JADX INFO: renamed from: lu.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C6871t implements Collection, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final int[] f29844a;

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
        if (obj instanceof C6870s) {
            return AbstractC7329l.m15688e(((C6870s) obj).f29843a, this.f29844a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection elements) {
        AbstractC6405j.m14278f(elements, "elements");
        Collection collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C6870s) || !AbstractC7329l.m15688e(((C6870s) obj).f29843a, this.f29844a)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof C6871t) {
            return AbstractC6405j.m14274b(this.f29844a, ((C6871t) obj).f29844a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29844a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29844a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C3905q0(3, this.f29844a);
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
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f29844a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC6404i.m14271a(this);
    }

    public final String toString() {
        return "UIntArray(storage=" + Arrays.toString(this.f29844a) + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        return AbstractC6404i.m14272b(this, array);
    }
}
