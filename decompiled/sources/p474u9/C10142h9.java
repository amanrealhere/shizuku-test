package p474u9;

import ac.AbstractC0239y;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p578y9.AbstractC12709x0;

/* JADX INFO: renamed from: u9.h9 */
/* JADX INFO: loaded from: classes.dex */
public final class C10142h9 extends AbstractC0239y implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f41200b;

    /* JADX INFO: renamed from: c */
    public int f41201c;

    /* JADX INFO: renamed from: d */
    public final AbstractC10164j9 f41202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10142h9(AbstractC10164j9 abstractC10164j9, int i11) {
        super(3);
        int size = abstractC10164j9.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(AbstractC12709x0.m22222c(i11, size, "index"));
        }
        this.f41200b = size;
        this.f41201c = i11;
        this.f41202d = abstractC10164j9;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m19389b(int i11) {
        return this.f41202d.get(i11);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f41201c < this.f41200b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f41201c > 0;
    }

    @Override // ac.AbstractC0239y, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f41201c;
        this.f41201c = i11 + 1;
        return m19389b(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f41201c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f41201c - 1;
        this.f41201c = i11;
        return m19389b(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f41201c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
