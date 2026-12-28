package aw;

/* JADX INFO: renamed from: aw.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0821g0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final short f3804a;

    public C0821g0(short s5) {
        this.f3804a = s5;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return Short.valueOf(this.f3804a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0821g0) && this.f3804a == ((C0821g0) obj).f3804a;
    }

    public final int hashCode() {
        return Short.hashCode(this.f3804a);
    }
}
