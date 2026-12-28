package p545x9;

import p578y9.AbstractC12721xc;

/* JADX INFO: renamed from: x9.ya */
/* JADX INFO: loaded from: classes.dex */
public final class C11952ya extends AbstractC11880sa {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f45497c;

    /* JADX INFO: renamed from: d */
    public final transient int f45498d;

    /* JADX INFO: renamed from: e */
    public final transient int f45499e = 1;

    public C11952ya(int i11, Object[] objArr) {
        this.f45497c = objArr;
        this.f45498d = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12721xc.m22237a(i11, this.f45499e);
        Object obj = this.f45497c[i11 + i11 + this.f45498d];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45499e;
    }
}
