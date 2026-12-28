package aw;

/* JADX INFO: renamed from: aw.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C0858x extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final byte f3866a;

    public C0858x(byte b9) {
        this.f3866a = b9;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return Byte.valueOf(this.f3866a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0858x) && this.f3866a == ((C0858x) obj).f3866a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f3866a);
    }
}
