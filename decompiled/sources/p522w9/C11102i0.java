package p522w9;

import java.util.Iterator;
import p474u9.C10077c;

/* JADX INFO: renamed from: w9.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11102i0 extends AbstractC11007d0 {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f43912c;

    /* JADX INFO: renamed from: d */
    public final transient C11120j0 f43913d;

    public C11102i0(C10077c c10077c, C11120j0 c11120j0) {
        this.f43912c = c10077c;
        this.f43913d = c11120j0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f43912c.get(obj) != null;
    }

    @Override // p522w9.AbstractC11398y
    /* JADX INFO: renamed from: e */
    public final int mo20346e(int i11, Object[] objArr) {
        return this.f43913d.mo20346e(i11, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f43913d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
