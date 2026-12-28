package aw;

/* JADX INFO: renamed from: aw.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C0862z extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final double f3882a;

    public C0862z(double d11) {
        this.f3882a = d11;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return Double.valueOf(this.f3882a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0862z) && Double.compare(this.f3882a, ((C0862z) obj).f3882a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f3882a);
    }
}
