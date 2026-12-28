package aw;

/* JADX INFO: renamed from: aw.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0809c0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final int f3791a;

    public C0809c0(int i11) {
        this.f3791a = i11;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return Integer.valueOf(this.f3791a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0809c0) && this.f3791a == ((C0809c0) obj).f3791a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3791a);
    }
}
