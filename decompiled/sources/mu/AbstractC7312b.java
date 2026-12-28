package mu;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: mu.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7312b implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public int f30898a;

    /* JADX INFO: renamed from: b */
    public Object f30899b;

    /* JADX INFO: renamed from: a */
    public abstract void mo15636a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11 = this.f30898a;
        if (i11 == 0) {
            this.f30898a = 3;
            mo15636a();
            return this.f30898a == 1;
        }
        if (i11 == 1) {
            return true;
        }
        if (i11 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i11 = this.f30898a;
        if (i11 == 1) {
            this.f30898a = 0;
            return this.f30899b;
        }
        if (i11 != 2) {
            this.f30898a = 3;
            mo15636a();
            if (this.f30898a == 1) {
                this.f30898a = 0;
                return this.f30899b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
