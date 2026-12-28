package ac;

/* JADX INFO: renamed from: ac.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0238x extends AbstractC0223i {

    /* JADX INFO: renamed from: d */
    public final transient Object f727d;

    public C0238x(Object obj) {
        this.f727d = obj;
    }

    @Override // ac.AbstractC0217c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f727d.equals(obj);
    }

    @Override // ac.AbstractC0223i, ac.AbstractC0217c
    /* JADX INFO: renamed from: e */
    public final AbstractC0220f mo506e() {
        return AbstractC0220f.m523v(this.f727d);
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: f */
    public final int mo507f(int i11, Object[] objArr) {
        objArr[i11] = this.f727d;
        return i11 + 1;
    }

    @Override // ac.AbstractC0223i, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f727d.hashCode();
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: l */
    public final boolean mo511l() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f727d.toString() + ']';
    }

    @Override // ac.AbstractC0223i
    /* JADX INFO: renamed from: v */
    public final AbstractC0239y iterator() {
        return new C0228n(this.f727d);
    }
}
