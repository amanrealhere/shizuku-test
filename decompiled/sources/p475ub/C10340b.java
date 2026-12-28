package p475ub;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p490ux.C10482e;

/* JADX INFO: renamed from: ub.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10340b implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41479a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f41480b;

    /* JADX INFO: renamed from: c */
    public int f41481c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f41482d;

    public C10340b(C10482e c10482e) {
        this.f41482d = c10482e;
        this.f41481c = ((AbstractList) c10482e).modCount;
    }

    /* JADX INFO: renamed from: a */
    public void m19600a() {
        C10482e c10482e = (C10482e) this.f41482d;
        int i11 = ((AbstractList) c10482e).modCount;
        int i12 = this.f41481c;
        if (i11 == i12) {
            return;
        }
        throw new ConcurrentModificationException("ModCount: " + ((AbstractList) c10482e).modCount + "; expected: " + i12);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f41479a) {
            case 0:
                return this.f41481c < ((C10342c) this.f41482d).f41483a;
            default:
                return !this.f41480b;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f41479a) {
            case 0:
                int i11 = this.f41481c;
                C10342c c10342c = (C10342c) this.f41482d;
                if (i11 == c10342c.f41483a) {
                    throw new NoSuchElementException();
                }
                this.f41481c = i11 + 1;
                this.f41480b = false;
                return new C10338a(c10342c, i11);
            default:
                if (this.f41480b) {
                    throw new NoSuchElementException();
                }
                this.f41480b = true;
                m19600a();
                return ((C10482e) this.f41482d).f41934b;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f41479a) {
            case 0:
                int i11 = this.f41481c - 1;
                if (this.f41480b || i11 < 0) {
                    throw new IllegalArgumentException();
                }
                ((C10342c) this.f41482d).m19604d(i11 << 1);
                this.f41481c--;
                this.f41480b = true;
                return;
            default:
                m19600a();
                ((C10482e) this.f41482d).clear();
                return;
        }
    }

    public C10340b(C10342c c10342c) {
        this.f41482d = c10342c;
    }
}
