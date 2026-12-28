package ac;

/* JADX INFO: renamed from: ac.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0234t extends AbstractC0223i {

    /* JADX INFO: renamed from: d */
    public final transient C0236v f708d;

    /* JADX INFO: renamed from: e */
    public final transient C0235u f709e;

    public C0234t(C0236v c0236v, C0235u c0235u) {
        this.f708d = c0236v;
        this.f709e = c0235u;
    }

    @Override // ac.AbstractC0217c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f708d.get(obj) != null;
    }

    @Override // ac.AbstractC0223i, ac.AbstractC0217c
    /* JADX INFO: renamed from: e */
    public final AbstractC0220f mo506e() {
        return this.f709e;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: f */
    public final int mo507f(int i11, Object[] objArr) {
        return this.f709e.mo507f(i11, objArr);
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: l */
    public final boolean mo511l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f708d.f719f;
    }

    @Override // ac.AbstractC0223i
    /* JADX INFO: renamed from: v */
    public final AbstractC0239y iterator() {
        return this.f709e.listIterator(0);
    }
}
