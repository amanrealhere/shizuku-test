package p474u9;

import p578y9.AbstractC12709x0;

/* JADX INFO: renamed from: u9.l9 */
/* JADX INFO: loaded from: classes.dex */
public final class C10186l9 extends AbstractC10164j9 {

    /* JADX INFO: renamed from: e */
    public static final C10186l9 f41242e = new C10186l9(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f41243c;

    /* JADX INFO: renamed from: d */
    public final transient int f41244d;

    public C10186l9(int i11, Object[] objArr) {
        this.f41243c = objArr;
        this.f41244d = i11;
    }

    @Override // p474u9.AbstractC10164j9, p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: e */
    public final int mo19320e(Object[] objArr) {
        Object[] objArr2 = this.f41243c;
        int i11 = this.f41244d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: f */
    public final int mo19375f() {
        return this.f41244d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12709x0.m22220a(i11, this.f41244d);
        Object obj = this.f41243c[i11];
        obj.getClass();
        return obj;
    }

    @Override // p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: h */
    public final int mo19376h() {
        return 0;
    }

    @Override // p474u9.AbstractC10131g9
    /* JADX INFO: renamed from: j */
    public final Object[] mo19377j() {
        return this.f41243c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41244d;
    }
}
