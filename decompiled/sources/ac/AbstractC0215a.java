package ac;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ac.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0215a extends AbstractC0239y implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f660b;

    /* JADX INFO: renamed from: c */
    public int f661c;

    public AbstractC0215a(int i11, int i12) {
        super(0);
        AbstractC12580pf.m22113j(i12, i11);
        this.f660b = i11;
        this.f661c = i12;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo505b(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f661c < this.f660b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f661c > 0;
    }

    @Override // ac.AbstractC0239y, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f661c;
        this.f661c = i11 + 1;
        return mo505b(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f661c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f661c - 1;
        this.f661c = i11;
        return mo505b(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f661c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
