package p570y0;

import p490ux.C10483f;

/* JADX INFO: renamed from: y0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C12201n extends AbstractC12199l {

    /* JADX INFO: renamed from: d */
    public final C10483f f46186d;

    public C12201n(C10483f c10483f) {
        this.f46186d = c10483f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i11 = this.f46184c;
        this.f46184c = i11 + 2;
        Object[] objArr = this.f46182a;
        return new C12189b(this.f46186d, objArr[i11], objArr[i11 + 1]);
    }
}
