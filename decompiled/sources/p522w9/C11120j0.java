package p522w9;

import java.util.Objects;
import p578y9.AbstractC12576pb;

/* JADX INFO: renamed from: w9.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11120j0 extends AbstractC10988c0 {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f43945c;

    /* JADX INFO: renamed from: d */
    public final transient int f43946d;

    /* JADX INFO: renamed from: e */
    public final transient int f43947e = 1;

    public C11120j0(int i11, Object[] objArr) {
        this.f43945c = objArr;
        this.f43946d = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12576pb.m22089a(i11, this.f43947e);
        Object obj = this.f43945c[i11 + i11 + this.f43946d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43947e;
    }
}
