package p522w9;

import p578y9.AbstractC12576pb;

/* JADX INFO: renamed from: w9.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10969b0 extends AbstractC10988c0 {

    /* JADX INFO: renamed from: c */
    public final transient int f43619c;

    /* JADX INFO: renamed from: d */
    public final transient int f43620d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC10988c0 f43621e;

    public C10969b0(AbstractC10988c0 abstractC10988c0, int i11, int i12) {
        this.f43621e = abstractC10988c0;
        this.f43619c = i11;
        this.f43620d = i12;
    }

    @Override // p522w9.AbstractC11398y
    /* JADX INFO: renamed from: f */
    public final int mo20332f() {
        return this.f43621e.mo20333h() + this.f43619c + this.f43620d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12576pb.m22089a(i11, this.f43620d);
        return this.f43621e.get(i11 + this.f43619c);
    }

    @Override // p522w9.AbstractC11398y
    /* JADX INFO: renamed from: h */
    public final int mo20333h() {
        return this.f43621e.mo20333h() + this.f43619c;
    }

    @Override // p522w9.AbstractC11398y
    /* JADX INFO: renamed from: j */
    public final Object[] mo20334j() {
        return this.f43621e.mo20334j();
    }

    @Override // p522w9.AbstractC10988c0, java.util.List
    /* JADX INFO: renamed from: k */
    public final AbstractC10988c0 subList(int i11, int i12) {
        AbstractC12576pb.m22090b(i11, i12, this.f43620d);
        int i13 = this.f43619c;
        return this.f43621e.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43620d;
    }
}
