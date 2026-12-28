package ac;

import java.util.Iterator;

/* JADX INFO: renamed from: ac.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0239y implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f728a;

    /* JADX INFO: renamed from: a */
    public abstract byte mo558a();

    @Override // java.util.Iterator, java.util.ListIterator
    public Object next() {
        return Byte.valueOf(mo558a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f728a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            case 6:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
