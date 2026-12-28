package p500v9;

import p578y9.AbstractC12539na;

/* JADX INFO: renamed from: v9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C10739k extends AbstractC10740l {

    /* JADX INFO: renamed from: c */
    public final transient int f42869c;

    /* JADX INFO: renamed from: d */
    public final transient int f42870d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC10740l f42871e;

    public C10739k(AbstractC10740l abstractC10740l, int i11, int i12) {
        this.f42871e = abstractC10740l;
        this.f42869c = i11;
        this.f42870d = i12;
    }

    @Override // p500v9.AbstractC10737i
    /* JADX INFO: renamed from: f */
    public final int mo20070f() {
        return this.f42871e.mo20071h() + this.f42869c + this.f42870d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12539na.m22057a(i11, this.f42870d);
        return this.f42871e.get(i11 + this.f42869c);
    }

    @Override // p500v9.AbstractC10737i
    /* JADX INFO: renamed from: h */
    public final int mo20071h() {
        return this.f42871e.mo20071h() + this.f42869c;
    }

    @Override // p500v9.AbstractC10737i
    /* JADX INFO: renamed from: j */
    public final Object[] mo20072j() {
        return this.f42871e.mo20072j();
    }

    @Override // p500v9.AbstractC10740l, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final AbstractC10740l subList(int i11, int i12) {
        AbstractC12539na.m22058b(i11, i12, this.f42870d);
        int i13 = this.f42869c;
        return this.f42871e.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42870d;
    }
}
