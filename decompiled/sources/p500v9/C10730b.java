package p500v9;

import java.util.Iterator;
import p474u9.C10077c;

/* JADX INFO: renamed from: v9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10730b extends AbstractC10741m {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f42855c;

    /* JADX INFO: renamed from: d */
    public final transient C10731c f42856d;

    public C10730b(C10077c c10077c, C10731c c10731c) {
        this.f42855c = c10077c;
        this.f42856d = c10731c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f42855c.get(obj) != null;
    }

    @Override // p500v9.AbstractC10737i
    /* JADX INFO: renamed from: e */
    public final int mo20066e(Object[] objArr) {
        return this.f42856d.mo20066e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f42856d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.f42855c.getClass();
        return 1;
    }
}
