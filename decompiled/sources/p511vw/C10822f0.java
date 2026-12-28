package p511vw;

import java.util.ListIterator;

/* JADX INFO: renamed from: vw.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10822f0 implements ListIterator {

    /* JADX INFO: renamed from: a */
    public ListIterator f43145a;

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f43145a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f43145a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.f43145a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f43145a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.f43145a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f43145a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
