package p500v9;

import ac.AbstractC0239y;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p578y9.AbstractC12539na;

/* JADX INFO: renamed from: v9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C10738j extends AbstractC0239y implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f42866b;

    /* JADX INFO: renamed from: c */
    public int f42867c;

    /* JADX INFO: renamed from: d */
    public final AbstractC10740l f42868d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10738j(AbstractC10740l abstractC10740l, int i11) {
        super(4);
        int size = abstractC10740l.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(AbstractC12539na.m22059c(i11, size, "index"));
        }
        this.f42866b = size;
        this.f42867c = i11;
        this.f42868d = abstractC10740l;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m20073b(int i11) {
        return this.f42868d.get(i11);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f42867c < this.f42866b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f42867c > 0;
    }

    @Override // ac.AbstractC0239y, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f42867c;
        this.f42867c = i11 + 1;
        return m20073b(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f42867c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f42867c - 1;
        this.f42867c = i11;
        return m20073b(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f42867c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
