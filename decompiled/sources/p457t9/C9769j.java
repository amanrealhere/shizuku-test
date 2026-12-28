package p457t9;

import java.util.Iterator;

/* JADX INFO: renamed from: t9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C9769j extends AbstractC9765f {

    /* JADX INFO: renamed from: c */
    public final transient C9771l f40154c;

    /* JADX INFO: renamed from: d */
    public final transient C9770k f40155d;

    public C9769j(C9771l c9771l, C9770k c9770k) {
        this.f40154c = c9771l;
        this.f40155d = c9770k;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f40154c.get(obj) != null;
    }

    @Override // p457t9.AbstractC9760a
    /* JADX INFO: renamed from: e */
    public final int mo19005e(Object[] objArr) {
        return this.f40155d.mo19005e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f40155d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f40154c.f40165f;
    }
}
