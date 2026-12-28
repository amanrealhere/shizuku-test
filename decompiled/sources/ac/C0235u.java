package ac;

import java.util.Objects;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ac.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0235u extends AbstractC0220f {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f710c;

    /* JADX INFO: renamed from: d */
    public final transient int f711d;

    /* JADX INFO: renamed from: e */
    public final transient int f712e;

    public C0235u(int i11, int i12, Object[] objArr) {
        this.f710c = objArr;
        this.f711d = i11;
        this.f712e = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12580pf.m22111h(i11, this.f712e);
        Object obj = this.f710c[(i11 * 2) + this.f711d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: l */
    public final boolean mo511l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f712e;
    }
}
