package p457t9;

import ac.AbstractC0239y;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p545x9.AbstractC11903u9;

/* JADX INFO: renamed from: t9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9761b extends AbstractC0239y implements ListIterator {

    /* JADX INFO: renamed from: b */
    public final int f40136b;

    /* JADX INFO: renamed from: c */
    public int f40137c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9763d f40138d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9761b(AbstractC9763d abstractC9763d, int i11) {
        super(2);
        int size = abstractC9763d.size();
        AbstractC11903u9.m21299b(i11, size);
        this.f40136b = size;
        this.f40137c = i11;
        this.f40138d = abstractC9763d;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final Object m19009b(int i11) {
        return this.f40138d.get(i11);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f40137c < this.f40136b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f40137c > 0;
    }

    @Override // ac.AbstractC0239y, java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f40137c;
        this.f40137c = i11 + 1;
        return m19009b(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f40137c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f40137c - 1;
        this.f40137c = i11;
        return m19009b(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f40137c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
