package mu;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: renamed from: mu.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7319e0 extends AbstractC7322g {

    /* JADX INFO: renamed from: a */
    public final ArrayList f30906a;

    public C7319e0(ArrayList arrayList) {
        this.f30906a = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        this.f30906a.add(AbstractC7332o.m15761v(i11, this), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f30906a.clear();
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: e */
    public final int mo15650e() {
        return this.f30906a.size();
    }

    @Override // mu.AbstractC7322g
    /* JADX INFO: renamed from: f */
    public final Object mo15651f(int i11) {
        return this.f30906a.remove(AbstractC7332o.m15759u(i11, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        return this.f30906a.get(AbstractC7332o.m15759u(i11, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C7317d0(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new C7317d0(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        return this.f30906a.set(AbstractC7332o.m15759u(i11, this), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        return new C7317d0(this, i11);
    }
}
