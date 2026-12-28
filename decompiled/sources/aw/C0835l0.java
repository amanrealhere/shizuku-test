package aw;

import lu.C6875x;

/* JADX INFO: renamed from: aw.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0835l0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final short f3814a;

    public C0835l0(short s5) {
        this.f3814a = s5;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return new C6875x(this.f3814a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0835l0) && this.f3814a == ((C0835l0) obj).f3814a;
    }

    public final int hashCode() {
        return Short.hashCode(this.f3814a);
    }
}
