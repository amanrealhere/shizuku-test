package p545x9;

import p578y9.AbstractC12721xc;

/* JADX INFO: renamed from: x9.ua */
/* JADX INFO: loaded from: classes.dex */
public final class C11904ua extends AbstractC11880sa {

    /* JADX INFO: renamed from: e */
    public static final C11904ua f45467e = new C11904ua(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f45468c;

    /* JADX INFO: renamed from: d */
    public final transient int f45469d;

    public C11904ua(int i11, Object[] objArr) {
        this.f45468c = objArr;
        this.f45469d = i11;
    }

    @Override // p545x9.AbstractC11880sa, p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: e */
    public final int mo21093e(Object[] objArr) {
        Object[] objArr2 = this.f45468c;
        int i11 = this.f45469d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: f */
    public final int mo21094f() {
        return this.f45469d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12721xc.m22237a(i11, this.f45469d);
        Object obj = this.f45468c[i11];
        obj.getClass();
        return obj;
    }

    @Override // p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: h */
    public final int mo21095h() {
        return 0;
    }

    @Override // p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: j */
    public final Object[] mo21096j() {
        return this.f45468c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45469d;
    }
}
