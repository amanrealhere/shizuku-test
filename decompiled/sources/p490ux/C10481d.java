package p490ux;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ux.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10481d implements Iterator {

    /* JADX INFO: renamed from: a */
    public static final C10481d f41932a = new C10481d();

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
        throw new IllegalStateException();
    }
}
