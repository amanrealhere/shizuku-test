package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.ga */
/* JADX INFO: loaded from: classes.dex */
public final class C1836ga extends AbstractList implements InterfaceC1905m7, RandomAccess {

    /* JADX INFO: renamed from: a */
    public final C1893l7 f7597a;

    public C1836ga(C1893l7 c1893l7) {
        this.f7597a = c1893l7;
    }

    @Override // com.google.protobuf.InterfaceC1905m7
    /* JADX INFO: renamed from: b */
    public final List mo4061b() {
        return Collections.unmodifiableList(this.f7597a.f7801b);
    }

    @Override // com.google.protobuf.InterfaceC1905m7
    /* JADX INFO: renamed from: d */
    public final InterfaceC1905m7 mo4062d() {
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1905m7
    /* JADX INFO: renamed from: g */
    public final void mo4063g(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        return this.f7597a.get(i11);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        C1869j7 c1869j7 = new C1869j7();
        c1869j7.f7677b = this.f7597a.iterator();
        return c1869j7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        C1824fa c1824fa = new C1824fa();
        c1824fa.f7585a = this.f7597a.listIterator(i11);
        return c1824fa;
    }

    @Override // com.google.protobuf.InterfaceC1905m7
    /* JADX INFO: renamed from: p */
    public final Object mo4064p(int i11) {
        return this.f7597a.f7801b.get(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7597a.f7801b.size();
    }
}
