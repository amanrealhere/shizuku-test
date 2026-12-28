package p538x0;

import bv.InterfaceC1205a;
import java.util.ListIterator;

/* JADX INFO: renamed from: x0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11582a implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public int f44818a;

    /* JADX INFO: renamed from: b */
    public int f44819b;

    public AbstractC11582a(int i11, int i12) {
        this.f44818a = i11;
        this.f44819b = i12;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f44818a < this.f44819b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f44818a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f44818a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f44818a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
