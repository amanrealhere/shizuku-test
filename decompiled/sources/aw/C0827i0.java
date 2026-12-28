package aw;

import lu.C6868q;

/* JADX INFO: renamed from: aw.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0827i0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final byte f3808a;

    public C0827i0(byte b9) {
        this.f3808a = b9;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return new C6868q(this.f3808a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0827i0) && this.f3808a == ((C0827i0) obj).f3808a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f3808a);
    }
}
