package p522w9;

import java.util.Objects;
import p578y9.AbstractC12576pb;

/* JADX INFO: renamed from: w9.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11045f0 extends AbstractC10988c0 {

    /* JADX INFO: renamed from: e */
    public static final C11045f0 f43820e = new C11045f0(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f43821c;

    /* JADX INFO: renamed from: d */
    public final transient int f43822d;

    public C11045f0(int i11, Object[] objArr) {
        this.f43821c = objArr;
        this.f43822d = i11;
    }

    @Override // p522w9.AbstractC10988c0, p522w9.AbstractC11398y
    /* JADX INFO: renamed from: e */
    public final int mo20346e(int i11, Object[] objArr) {
        Object[] objArr2 = this.f43821c;
        int i12 = this.f43822d;
        System.arraycopy(objArr2, 0, objArr, i11, i12);
        return i11 + i12;
    }

    @Override // p522w9.AbstractC11398y
    /* JADX INFO: renamed from: f */
    public final int mo20332f() {
        return this.f43822d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12576pb.m22089a(i11, this.f43822d);
        Object obj = this.f43821c[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p522w9.AbstractC11398y
    /* JADX INFO: renamed from: h */
    public final int mo20333h() {
        return 0;
    }

    @Override // p522w9.AbstractC11398y
    /* JADX INFO: renamed from: j */
    public final Object[] mo20334j() {
        return this.f43821c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43822d;
    }
}
