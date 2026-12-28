package aw;

/* JADX INFO: renamed from: aw.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0818f0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final long f3802a;

    public C0818f0(long j11) {
        this.f3802a = j11;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return Long.valueOf(this.f3802a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0818f0) && this.f3802a == ((C0818f0) obj).f3802a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3802a);
    }
}
