package p578y9;

import ac.AbstractC0239y;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: y9.m */
/* JADX INFO: loaded from: classes.dex */
public final class C12510m extends AbstractC0239y implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f46821b;

    /* JADX INFO: renamed from: c */
    public int f46822c;

    /* JADX INFO: renamed from: d */
    public final AbstractC12546o f46823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12510m(AbstractC12546o abstractC12546o, int i11) {
        super(7);
        int size = abstractC12546o.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(AbstractC12382ee.m21904c(i11, size, "index"));
        }
        this.f46821b = size;
        this.f46822c = i11;
        this.f46823d = abstractC12546o;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m22026b(int i11) {
        return this.f46823d.get(i11);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f46822c < this.f46821b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f46822c > 0;
    }

    @Override // ac.AbstractC0239y, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f46822c;
        this.f46822c = i11 + 1;
        return m22026b(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f46822c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f46822c - 1;
        this.f46822c = i11;
        return m22026b(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f46822c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
