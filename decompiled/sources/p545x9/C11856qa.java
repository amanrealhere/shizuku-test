package p545x9;

import ac.AbstractC0239y;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p578y9.AbstractC12721xc;

/* JADX INFO: renamed from: x9.qa */
/* JADX INFO: loaded from: classes.dex */
public final class C11856qa extends AbstractC0239y implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f45435b;

    /* JADX INFO: renamed from: c */
    public int f45436c;

    /* JADX INFO: renamed from: d */
    public final AbstractC11880sa f45437d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11856qa(AbstractC11880sa abstractC11880sa, int i11) {
        super(6);
        int size = abstractC11880sa.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(AbstractC12721xc.m22239c(i11, size, "index"));
        }
        this.f45435b = size;
        this.f45436c = i11;
        this.f45437d = abstractC11880sa;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m21189b(int i11) {
        return this.f45437d.get(i11);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f45436c < this.f45435b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f45436c > 0;
    }

    @Override // ac.AbstractC0239y, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f45436c;
        this.f45436c = i11 + 1;
        return m21189b(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f45436c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f45436c - 1;
        this.f45436c = i11;
        return m21189b(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f45436c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
