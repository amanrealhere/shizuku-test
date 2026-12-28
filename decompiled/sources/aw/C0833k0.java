package aw;

import lu.C6872u;

/* JADX INFO: renamed from: aw.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0833k0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final long f3812a;

    public C0833k0(long j11) {
        this.f3812a = j11;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return new C6872u(this.f3812a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0833k0) && this.f3812a == ((C0833k0) obj).f3812a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3812a);
    }
}
