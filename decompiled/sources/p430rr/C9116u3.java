package p430rr;

import p403qr.C8672v;

/* JADX INFO: renamed from: rr.u3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9116u3 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final C8672v f37759a;

    /* JADX INFO: renamed from: b */
    public final double f37760b;

    public C9116u3(C8672v c8672v, double d11) {
        this.f37759a = c8672v;
        this.f37760b = d11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Double.compare(this.f37760b, ((C9116u3) obj).f37760b);
    }
}
