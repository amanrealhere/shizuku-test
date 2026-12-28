package bd;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: bd.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1115k implements Iterator {

    /* JADX INFO: renamed from: a */
    public C1117m f4956a;

    /* JADX INFO: renamed from: b */
    public C1117m f4957b = null;

    /* JADX INFO: renamed from: c */
    public int f4958c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1118n f4959d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f4960e;

    public C1115k(C1118n c1118n, int i11) {
        this.f4960e = i11;
        this.f4959d = c1118n;
        this.f4956a = c1118n.f4979f.f4968d;
        this.f4958c = c1118n.f4978e;
    }

    /* JADX INFO: renamed from: a */
    public final Object m2788a() {
        return m2789b();
    }

    /* JADX INFO: renamed from: b */
    public final C1117m m2789b() {
        C1117m c1117m = this.f4956a;
        C1118n c1118n = this.f4959d;
        if (c1117m == c1118n.f4979f) {
            throw new NoSuchElementException();
        }
        if (c1118n.f4978e != this.f4958c) {
            throw new ConcurrentModificationException();
        }
        this.f4956a = c1117m.f4968d;
        this.f4957b = c1117m;
        return c1117m;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4956a != this.f4959d.f4979f;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f4960e) {
            case 1:
                return m2789b().f4970f;
            default:
                return m2788a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        C1117m c1117m = this.f4957b;
        if (c1117m == null) {
            throw new IllegalStateException();
        }
        C1118n c1118n = this.f4959d;
        c1118n.m2792c(c1117m, true);
        this.f4957b = null;
        this.f4958c = c1118n.f4978e;
    }
}
