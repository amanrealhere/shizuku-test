package b50;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: b50.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1061a implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Object[] f4797a;

    /* JADX INFO: renamed from: b */
    public int f4798b = 0;

    public C1061a(Object[] objArr) {
        this.f4797a = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4798b < this.f4797a.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i11 = this.f4798b;
        Object[] objArr = this.f4797a;
        if (i11 != objArr.length) {
            this.f4798b = i11 + 1;
            return objArr[i11];
        }
        throw new NoSuchElementException("Out of elements: " + this.f4798b);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove element from an Array.");
    }
}
