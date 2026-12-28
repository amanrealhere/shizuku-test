package p570y0;

import bv.InterfaceC1205a;
import java.util.Iterator;

/* JADX INFO: renamed from: y0.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12199l implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public Object[] f46182a = C12198k.f46177e.f46181d;

    /* JADX INFO: renamed from: b */
    public int f46183b;

    /* JADX INFO: renamed from: c */
    public int f46184c;

    /* JADX INFO: renamed from: a */
    public final void m21734a(int i11, int i12, Object[] objArr) {
        this.f46182a = objArr;
        this.f46183b = i11;
        this.f46184c = i12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46184c < this.f46183b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
