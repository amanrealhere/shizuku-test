package p474u9;

import java.util.Iterator;

/* JADX INFO: renamed from: u9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10055a extends AbstractC10175k9 {

    /* JADX INFO: renamed from: c */
    public final transient C10077c f41105c;

    /* JADX INFO: renamed from: d */
    public final transient C10066b f41106d;

    public C10055a(C10077c c10077c, C10066b c10066b) {
        this.f41105c = c10077c;
        this.f41106d = c10066b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f41105c.get(obj) != null;
    }

    @Override // p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: e */
    public final int mo19320e(Object[] objArr) {
        return this.f41106d.mo19320e(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f41106d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.f41105c.getClass();
        return 1;
    }
}
