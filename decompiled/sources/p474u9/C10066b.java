package p474u9;

import p578y9.AbstractC12709x0;

/* JADX INFO: renamed from: u9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10066b extends AbstractC10164j9 {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f41112c;

    /* JADX INFO: renamed from: d */
    public final transient int f41113d;

    /* JADX INFO: renamed from: e */
    public final transient int f41114e = 1;

    public C10066b(int i11, Object[] objArr) {
        this.f41112c = objArr;
        this.f41113d = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12709x0.m22220a(i11, this.f41114e);
        Object obj = this.f41112c[i11 + i11 + this.f41113d];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41114e;
    }
}
