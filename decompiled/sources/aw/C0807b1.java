package aw;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: aw.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0807b1 {

    /* JADX INFO: renamed from: c */
    public static final C0807b1 f3787c = new C0807b1(null, null);

    /* JADX INFO: renamed from: a */
    public final EnumC0813d1 f3788a;

    /* JADX INFO: renamed from: b */
    public final C0863z0 f3789b;

    public C0807b1(EnumC0813d1 enumC0813d1, C0863z0 c0863z0) {
        this.f3788a = enumC0813d1;
        this.f3789b = c0863z0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0807b1)) {
            return false;
        }
        C0807b1 c0807b1 = (C0807b1) obj;
        return this.f3788a == c0807b1.f3788a && AbstractC6405j.m14274b(this.f3789b, c0807b1.f3789b);
    }

    public final int hashCode() {
        EnumC0813d1 enumC0813d1 = this.f3788a;
        int iHashCode = (enumC0813d1 == null ? 0 : enumC0813d1.hashCode()) * 31;
        C0863z0 c0863z0 = this.f3789b;
        return iHashCode + (c0863z0 != null ? c0863z0.hashCode() : 0);
    }

    public final String toString() {
        return "KmTypeProjection(variance=" + this.f3788a + ", type=" + this.f3789b + ')';
    }
}
