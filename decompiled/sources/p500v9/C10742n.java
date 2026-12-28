package p500v9;

import p578y9.AbstractC12539na;

/* JADX INFO: renamed from: v9.n */
/* JADX INFO: loaded from: classes.dex */
public final class C10742n extends AbstractC10740l {

    /* JADX INFO: renamed from: e */
    public static final C10742n f42874e = new C10742n(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f42875c;

    /* JADX INFO: renamed from: d */
    public final transient int f42876d;

    public C10742n(int i11, Object[] objArr) {
        this.f42875c = objArr;
        this.f42876d = i11;
    }

    @Override // p500v9.AbstractC10740l, p500v9.AbstractC10737i
    /* JADX INFO: renamed from: e */
    public final int mo20066e(Object[] objArr) {
        Object[] objArr2 = this.f42875c;
        int i11 = this.f42876d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // p500v9.AbstractC10737i
    /* JADX INFO: renamed from: f */
    public final int mo20070f() {
        return this.f42876d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12539na.m22057a(i11, this.f42876d);
        Object obj = this.f42875c[i11];
        obj.getClass();
        return obj;
    }

    @Override // p500v9.AbstractC10737i
    /* JADX INFO: renamed from: h */
    public final int mo20071h() {
        return 0;
    }

    @Override // p500v9.AbstractC10737i
    /* JADX INFO: renamed from: j */
    public final Object[] mo20072j() {
        return this.f42875c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42876d;
    }
}
