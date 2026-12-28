package p578y9;

import java.util.Objects;

/* JADX INFO: renamed from: y9.z */
/* JADX INFO: loaded from: classes.dex */
public final class C12743z extends AbstractC12546o {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f47173c;

    /* JADX INFO: renamed from: d */
    public final transient int f47174d;

    /* JADX INFO: renamed from: e */
    public final transient int f47175e = 1;

    public C12743z(int i11, Object[] objArr) {
        this.f47173c = objArr;
        this.f47174d = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12382ee.m21902a(i11, this.f47175e);
        Object obj = this.f47173c[i11 + i11 + this.f47174d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47175e;
    }
}
