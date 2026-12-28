package aw;

/* JADX INFO: renamed from: aw.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C0856w extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final boolean f3857a;

    public C0856w(boolean z9) {
        this.f3857a = z9;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return Boolean.valueOf(this.f3857a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0856w) && this.f3857a == ((C0856w) obj).f3857a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3857a);
    }
}
