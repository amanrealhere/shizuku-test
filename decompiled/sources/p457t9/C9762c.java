package p457t9;

import p545x9.AbstractC11903u9;

/* JADX INFO: renamed from: t9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C9762c extends AbstractC9763d {

    /* JADX INFO: renamed from: c */
    public final transient int f40139c;

    /* JADX INFO: renamed from: d */
    public final transient int f40140d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC9763d f40141e;

    public C9762c(AbstractC9763d abstractC9763d, int i11, int i12) {
        this.f40141e = abstractC9763d;
        this.f40139c = i11;
        this.f40140d = i12;
    }

    @Override // p457t9.AbstractC9760a
    /* JADX INFO: renamed from: f */
    public final int mo19006f() {
        return this.f40141e.mo19007h() + this.f40139c + this.f40140d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC11903u9.m21298a(i11, this.f40140d);
        return this.f40141e.get(i11 + this.f40139c);
    }

    @Override // p457t9.AbstractC9760a
    /* JADX INFO: renamed from: h */
    public final int mo19007h() {
        return this.f40141e.mo19007h() + this.f40139c;
    }

    @Override // p457t9.AbstractC9760a
    /* JADX INFO: renamed from: j */
    public final Object[] mo19008j() {
        return this.f40141e.mo19008j();
    }

    @Override // p457t9.AbstractC9763d, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final AbstractC9763d subList(int i11, int i12) {
        AbstractC11903u9.m21300c(i11, i12, this.f40140d);
        int i13 = this.f40139c;
        return this.f40141e.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f40140d;
    }
}
