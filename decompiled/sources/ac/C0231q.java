package ac;

import java.util.Objects;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ac.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0231q extends AbstractC0220f {

    /* JADX INFO: renamed from: e */
    public static final C0231q f701e = new C0231q(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f702c;

    /* JADX INFO: renamed from: d */
    public final transient int f703d;

    public C0231q(int i11, Object[] objArr) {
        this.f702c = objArr;
        this.f703d = i11;
    }

    @Override // ac.AbstractC0220f, ac.AbstractC0217c
    /* JADX INFO: renamed from: f */
    public final int mo507f(int i11, Object[] objArr) {
        Object[] objArr2 = this.f702c;
        int i12 = this.f703d;
        System.arraycopy(objArr2, 0, objArr, i11, i12);
        return i11 + i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12580pf.m22111h(i11, this.f703d);
        Object obj = this.f702c[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: h */
    public final Object[] mo508h() {
        return this.f702c;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: j */
    public final int mo509j() {
        return this.f703d;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: k */
    public final int mo510k() {
        return 0;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: l */
    public final boolean mo511l() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f703d;
    }
}
