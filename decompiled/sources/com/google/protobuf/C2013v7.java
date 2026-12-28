package com.google.protobuf;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.protobuf.v7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2013v7 implements Collection {

    /* JADX INFO: renamed from: a */
    public final C1761a8 f8175a;

    /* JADX INFO: renamed from: b */
    public final Collection f8176b;

    public C2013v7(C1761a8 c1761a8, Collection collection) {
        this.f8175a = c1761a8;
        this.f8176b = collection;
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
        this.f8175a.m3921b();
        this.f8176b.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8176b.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f8176b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return this.f8176b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f8176b.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f8176b.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2025w7(this.f8175a, this.f8176b.iterator());
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        this.f8175a.m3921b();
        return this.f8176b.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        this.f8175a.m3921b();
        return this.f8176b.removeAll(collection);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        this.f8175a.m3921b();
        return this.f8176b.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f8176b.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.f8176b.toArray();
    }

    public final String toString() {
        return this.f8176b.toString();
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.f8176b.toArray(objArr);
    }
}
