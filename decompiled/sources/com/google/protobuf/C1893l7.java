package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.l7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1893l7 extends AbstractC1825g implements InterfaceC1905m7, RandomAccess {

    /* JADX INFO: renamed from: c */
    public static final C1893l7 f7800c = new C1893l7();

    /* JADX INFO: renamed from: b */
    public final List f7801b;

    public C1893l7(InterfaceC1905m7 interfaceC1905m7) {
        super(true);
        this.f7801b = new ArrayList(interfaceC1905m7.size());
        addAll(interfaceC1905m7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        m4038e();
        this.f7801b.add(i11, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC1825g, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f7801b.size(), collection);
    }

    @Override // com.google.protobuf.InterfaceC1905m7
    /* JADX INFO: renamed from: b */
    public final List mo4061b() {
        return Collections.unmodifiableList(this.f7801b);
    }

    @Override // com.google.protobuf.InterfaceC2036x6
    /* JADX INFO: renamed from: c */
    public final InterfaceC2036x6 mo4280c(int i11) {
        List list = this.f7801b;
        if (i11 < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i11);
        arrayList.addAll(list);
        return new C1893l7(arrayList);
    }

    @Override // com.google.protobuf.AbstractC1825g, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m4038e();
        this.f7801b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.InterfaceC1905m7
    /* JADX INFO: renamed from: d */
    public final InterfaceC1905m7 mo4062d() {
        return this.f7586a ? new C1836ga(this) : this;
    }

    @Override // com.google.protobuf.InterfaceC1905m7
    /* JADX INFO: renamed from: g */
    public final void mo4063g(ByteString byteString) {
        m4038e();
        this.f7801b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final String get(int i11) {
        List list = this.f7801b;
        Object obj = list.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strM3836D = byteString.m3836D();
            if (byteString.mo3845v()) {
                list.set(i11, strM3836D);
            }
            return strM3836D;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, AbstractC2048y6.f8318a);
        if (AbstractC1932oa.f7904a.m4315d(0, bArr.length, bArr)) {
            list.set(i11, str);
        }
        return str;
    }

    @Override // com.google.protobuf.InterfaceC1905m7
    /* JADX INFO: renamed from: p */
    public final Object mo4064p(int i11) {
        return this.f7801b.get(i11);
    }

    @Override // com.google.protobuf.AbstractC1825g, java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        m4038e();
        Object objRemove = this.f7801b.remove(i11);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        return objRemove instanceof ByteString ? ((ByteString) objRemove).m3836D() : new String((byte[]) objRemove, AbstractC2048y6.f8318a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        m4038e();
        Object obj2 = this.f7801b.set(i11, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return obj2 instanceof ByteString ? ((ByteString) obj2).m3836D() : new String((byte[]) obj2, AbstractC2048y6.f8318a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7801b.size();
    }

    @Override // com.google.protobuf.AbstractC1825g, java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection collection) {
        m4038e();
        if (collection instanceof InterfaceC1905m7) {
            collection = ((InterfaceC1905m7) collection).mo4061b();
        }
        boolean zAddAll = this.f7801b.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public C1893l7(ArrayList arrayList) {
        super(true);
        this.f7801b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m4038e();
        this.f7801b.add((String) obj);
        ((AbstractList) this).modCount++;
        return true;
    }

    public C1893l7() {
        super(false);
        this.f7801b = Collections.EMPTY_LIST;
    }

    public C1893l7(int i11) {
        this(new ArrayList(i11));
    }
}
