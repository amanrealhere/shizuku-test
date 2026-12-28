package p474u9;

import p578y9.AbstractC12709x0;

/* JADX INFO: renamed from: u9.i9 */
/* JADX INFO: loaded from: classes.dex */
public final class C10153i9 extends AbstractC10164j9 {

    /* JADX INFO: renamed from: c */
    public final transient int f41211c;

    /* JADX INFO: renamed from: d */
    public final transient int f41212d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC10164j9 f41213e;

    public C10153i9(AbstractC10164j9 abstractC10164j9, int i11, int i12) {
        this.f41213e = abstractC10164j9;
        this.f41211c = i11;
        this.f41212d = i12;
    }

    @Override // p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: f */
    public final int mo19375f() {
        return this.f41213e.mo19376h() + this.f41211c + this.f41212d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12709x0.m22220a(i11, this.f41212d);
        return this.f41213e.get(i11 + this.f41211c);
    }

    @Override // p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: h */
    public final int mo19376h() {
        return this.f41213e.mo19376h() + this.f41211c;
    }

    @Override // p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: j */
    public final Object[] mo19377j() {
        return this.f41213e.mo19377j();
    }

    @Override // p474u9.AbstractC10164j9, java.util.List
    /* JADX INFO: renamed from: k */
    public final AbstractC10164j9 subList(int i11, int i12) {
        AbstractC12709x0.m22221b(i11, i12, this.f41212d);
        int i13 = this.f41211c;
        return this.f41213e.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41212d;
    }
}
