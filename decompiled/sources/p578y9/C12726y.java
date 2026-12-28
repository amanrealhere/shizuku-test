package p578y9;

import java.util.Iterator;
import p474u9.C10077c;

/* JADX INFO: renamed from: y9.y */
/* JADX INFO: loaded from: classes.dex */
public final class C12726y extends AbstractC12564p {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f47161c;

    /* JADX INFO: renamed from: d */
    public final transient C12743z f47162d;

    public C12726y(C10077c c10077c, C12743z c12743z) {
        this.f47161c = c10077c;
        this.f47162d = c12743z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f47161c.get(obj) != null;
    }

    @Override // p578y9.AbstractC12474k
    /* JADX INFO: renamed from: e */
    public final int mo21987e(Object[] objArr) {
        return this.f47162d.mo21987e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f47162d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
