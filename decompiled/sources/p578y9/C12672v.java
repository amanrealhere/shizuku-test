package p578y9;

import java.util.Objects;

/* JADX INFO: renamed from: y9.v */
/* JADX INFO: loaded from: classes.dex */
public final class C12672v extends AbstractC12546o {

    /* JADX INFO: renamed from: e */
    public static final C12672v f47095e = new C12672v(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f47096c;

    /* JADX INFO: renamed from: d */
    public final transient int f47097d;

    public C12672v(int i11, Object[] objArr) {
        this.f47096c = objArr;
        this.f47097d = i11;
    }

    @Override // p578y9.AbstractC12546o, p578y9.AbstractC12474k
    /* JADX INFO: renamed from: e */
    public final int mo21987e(Object[] objArr) {
        Object[] objArr2 = this.f47096c;
        int i11 = this.f47097d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // p578y9.AbstractC12474k
    /* JADX INFO: renamed from: f */
    public final int mo21988f() {
        return this.f47097d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12382ee.m21902a(i11, this.f47097d);
        Object obj = this.f47096c[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p578y9.AbstractC12474k
    /* JADX INFO: renamed from: h */
    public final int mo21989h() {
        return 0;
    }

    @Override // p578y9.AbstractC12474k
    /* JADX INFO: renamed from: j */
    public final Object[] mo21990j() {
        return this.f47096c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47097d;
    }
}
