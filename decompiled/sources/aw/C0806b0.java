package aw;

/* JADX INFO: renamed from: aw.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0806b0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final float f3786a;

    public C0806b0(float f11) {
        this.f3786a = f11;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return Float.valueOf(this.f3786a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0806b0) && Float.compare(this.f3786a, ((C0806b0) obj).f3786a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3786a);
    }
}
