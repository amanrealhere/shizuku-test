package p578y9;

/* JADX INFO: renamed from: y9.n */
/* JADX INFO: loaded from: classes.dex */
public final class C12528n extends AbstractC12546o {

    /* JADX INFO: renamed from: c */
    public final transient int f46839c;

    /* JADX INFO: renamed from: d */
    public final transient int f46840d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC12546o f46841e;

    public C12528n(AbstractC12546o abstractC12546o, int i11, int i12) {
        this.f46841e = abstractC12546o;
        this.f46839c = i11;
        this.f46840d = i12;
    }

    @Override // p578y9.AbstractC12474k
    /* JADX INFO: renamed from: f */
    public final int mo21988f() {
        return this.f46841e.mo21989h() + this.f46839c + this.f46840d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12382ee.m21902a(i11, this.f46840d);
        return this.f46841e.get(i11 + this.f46839c);
    }

    @Override // p578y9.AbstractC12474k
    /* JADX INFO: renamed from: h */
    public final int mo21989h() {
        return this.f46841e.mo21989h() + this.f46839c;
    }

    @Override // p578y9.AbstractC12474k
    /* JADX INFO: renamed from: j */
    public final Object[] mo21990j() {
        return this.f46841e.mo21990j();
    }

    @Override // p578y9.AbstractC12546o, java.util.List
    /* JADX INFO: renamed from: k */
    public final AbstractC12546o subList(int i11, int i12) {
        AbstractC12382ee.m21903b(i11, i12, this.f46840d);
        int i13 = this.f46839c;
        return this.f46841e.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46840d;
    }
}
