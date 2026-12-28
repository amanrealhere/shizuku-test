package ac;

import java.util.Iterator;
import java.util.ListIterator;
import p312n1.C7441d;
import p430rr.C9116u3;

/* JADX INFO: renamed from: ac.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0229o implements ListIterator, Iterator {

    /* JADX INFO: renamed from: a */
    public final ListIterator f696a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0230p f697b;

    public C0229o(C0230p c0230p, ListIterator listIterator) {
        this.f697b = c0230p;
        listIterator.getClass();
        this.f696a = listIterator;
    }

    /* JADX INFO: renamed from: a */
    public final Object m555a(Object obj) {
        ((C7441d) this.f697b.f700c).getClass();
        return ((C9116u3) obj).f37759a;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f696a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f696a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return m555a(this.f696a.next());
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f696a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return m555a(this.f696a.previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f696a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f696a.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
