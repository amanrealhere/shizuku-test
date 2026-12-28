package mu;

import bv.InterfaceC1205a;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: mu.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7321f0 implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final ListIterator f30907a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7323g0 f30908b;

    public C7321f0(C7323g0 c7323g0, int i11) {
        this.f30908b = c7323g0;
        this.f30907a = ((List) c7323g0.f30910b).listIterator(AbstractC7332o.m15761v(i11, c7323g0));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f30907a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f30907a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f30907a.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return AbstractC7333p.m15778h(this.f30908b) - this.f30907a.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f30907a.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return AbstractC7333p.m15778h(this.f30908b) - this.f30907a.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
