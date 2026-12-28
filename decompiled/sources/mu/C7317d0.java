package mu;

import bv.InterfaceC1205a;
import java.util.ListIterator;

/* JADX INFO: renamed from: mu.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7317d0 implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final ListIterator f30904a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7319e0 f30905b;

    public C7317d0(C7319e0 c7319e0, int i11) {
        this.f30905b = c7319e0;
        this.f30904a = c7319e0.f30906a.listIterator(AbstractC7332o.m15761v(i11, c7319e0));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f30904a;
        listIterator.add(obj);
        listIterator.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f30904a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f30904a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f30904a.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return AbstractC7333p.m15778h(this.f30905b) - this.f30904a.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f30904a.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return AbstractC7333p.m15778h(this.f30905b) - this.f30904a.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f30904a.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f30904a.set(obj);
    }
}
