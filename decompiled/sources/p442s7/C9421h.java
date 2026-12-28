package p442s7;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: s7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9421h implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38797a;

    /* JADX INFO: renamed from: b */
    public Iterator f38798b;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f38797a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f38798b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f38797a) {
            case 0:
                return this.f38798b.next();
            case 1:
                return (String) this.f38798b.next();
            default:
                return ((Map.Entry) this.f38798b.next()).getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f38797a) {
            case 0:
                throw new UnsupportedOperationException("remove() is not allowed due to the internal contraints");
            case 1:
                throw new UnsupportedOperationException();
            default:
                this.f38798b.remove();
                return;
        }
    }

    public C9421h(int i11, Iterator it) {
        this.f38797a = i11;
        switch (i11) {
            case 2:
                it.getClass();
                this.f38798b = it;
                break;
            default:
                this.f38798b = it;
                break;
        }
    }
}
