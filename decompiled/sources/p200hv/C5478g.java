package p200hv;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: hv.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5478g implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final int f25225a;

    /* JADX INFO: renamed from: b */
    public final int f25226b;

    /* JADX INFO: renamed from: c */
    public boolean f25227c;

    /* JADX INFO: renamed from: d */
    public int f25228d;

    public C5478g(int i11, int i12, int i13) {
        this.f25225a = i13;
        this.f25226b = i12;
        boolean z9 = false;
        if (i13 <= 0 ? i11 >= i12 : i11 <= i12) {
            z9 = true;
        }
        this.f25227c = z9;
        this.f25228d = z9 ? i11 : i12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f25227c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i11 = this.f25228d;
        if (i11 != this.f25226b) {
            this.f25228d = this.f25225a + i11;
            return i11;
        }
        if (!this.f25227c) {
            throw new NoSuchElementException();
        }
        this.f25227c = false;
        return i11;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
