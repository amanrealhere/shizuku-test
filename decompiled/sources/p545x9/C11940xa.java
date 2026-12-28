package p545x9;

import java.util.Iterator;
import p474u9.C10077c;

/* JADX INFO: renamed from: x9.xa */
/* JADX INFO: loaded from: classes.dex */
public final class C11940xa extends AbstractC11892ta {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f45490c;

    /* JADX INFO: renamed from: d */
    public final transient C11952ya f45491d;

    public C11940xa(C10077c c10077c, C11952ya c11952ya) {
        this.f45490c = c10077c;
        this.f45491d = c11952ya;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f45490c.get(obj) != null;
    }

    @Override // p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: e */
    public final int mo21093e(Object[] objArr) {
        return this.f45491d.mo21093e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f45491d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.f45490c.getClass();
        return 1;
    }
}
