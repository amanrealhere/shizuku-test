package aw;

import lu.C6870s;

/* JADX INFO: renamed from: aw.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0830j0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final int f3810a;

    public C0830j0(int i11) {
        this.f3810a = i11;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return new C6870s(this.f3810a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0830j0) && this.f3810a == ((C0830j0) obj).f3810a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3810a);
    }
}
