package p433rx;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: rx.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9258i implements Iterator, InterfaceC1205a {
    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
