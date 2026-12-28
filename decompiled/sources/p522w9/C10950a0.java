package p522w9;

import ac.AbstractC0239y;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p578y9.AbstractC12576pb;

/* JADX INFO: renamed from: w9.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10950a0 extends AbstractC0239y implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f43602b;

    /* JADX INFO: renamed from: c */
    public int f43603c;

    /* JADX INFO: renamed from: d */
    public final AbstractC10988c0 f43604d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10950a0(AbstractC10988c0 abstractC10988c0, int i11) {
        super(5);
        int size = abstractC10988c0.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(AbstractC12576pb.m22092d(i11, size, "index"));
        }
        this.f43602b = size;
        this.f43603c = i11;
        this.f43604d = abstractC10988c0;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m20325b(int i11) {
        return this.f43604d.get(i11);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f43603c < this.f43602b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f43603c > 0;
    }

    @Override // ac.AbstractC0239y, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f43603c;
        this.f43603c = i11 + 1;
        return m20325b(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f43603c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f43603c - 1;
        this.f43603c = i11;
        return m20325b(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f43603c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
