package p450t0;

import bv.InterfaceC1205a;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: t0.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9640g0 implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39791a = 0;

    /* JADX INFO: renamed from: b */
    public final C9668p1 f39792b;

    /* JADX INFO: renamed from: c */
    public final int f39793c;

    /* JADX INFO: renamed from: d */
    public int f39794d;

    /* JADX INFO: renamed from: e */
    public int f39795e;

    public C9640g0(C9668p1 c9668p1, int i11, int i12) {
        this.f39792b = c9668p1;
        this.f39793c = i12;
        this.f39794d = i11;
        this.f39795e = c9668p1.f39949s;
        if (c9668p1.f39948f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f39791a) {
            case 0:
                return this.f39794d < this.f39793c;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f39791a) {
            case 0:
                C9668p1 c9668p1 = this.f39792b;
                int i11 = c9668p1.f39949s;
                int i12 = this.f39795e;
                if (i11 != i12) {
                    throw new ConcurrentModificationException();
                }
                int i13 = this.f39794d;
                this.f39794d = C9629d.m18767h(i13, c9668p1.f39943a) + i13;
                return new C9671q1(c9668p1, i13, i12);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f39791a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C9640g0(C9668p1 c9668p1, int i11, AbstractC9643h0 abstractC9643h0, C9629d c9629d) {
        this.f39792b = c9668p1;
        this.f39793c = i11;
        this.f39794d = c9668p1.f39949s;
    }
}
