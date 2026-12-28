package p578y9;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: y9.r */
/* JADX INFO: loaded from: classes.dex */
public final class C12600r extends AbstractSequentialList implements Serializable {

    /* JADX INFO: renamed from: a */
    public final List f46898a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12455ig f46899b;

    public C12600r(List list, InterfaceC12455ig interfaceC12455ig) {
        list.getClass();
        this.f46898a = list;
        this.f46899b = interfaceC12455ig;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f46898a.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        return new C12582q(this, this.f46898a.listIterator(i11), 1);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        this.f46898a.subList(i11, i12).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46898a.size();
    }
}
