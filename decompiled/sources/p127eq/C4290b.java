package p127eq;

import ao.C0701g;
import kotlin.jvm.internal.AbstractC6405j;
import p403qr.EnumC8665s1;

/* JADX INFO: renamed from: eq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4290b {

    /* JADX INFO: renamed from: a */
    public final EnumC8665s1 f21543a;

    /* JADX INFO: renamed from: b */
    public final String f21544b;

    /* JADX INFO: renamed from: c */
    public final String f21545c;

    /* JADX INFO: renamed from: d */
    public final C0701g f21546d;

    public C4290b(EnumC8665s1 statusCode, String str, String str2, C0701g c0701g) {
        AbstractC6405j.m14278f(statusCode, "statusCode");
        this.f21543a = statusCode;
        this.f21544b = str;
        this.f21545c = str2;
        this.f21546d = c0701g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4290b)) {
            return false;
        }
        C4290b c4290b = (C4290b) obj;
        return this.f21543a == c4290b.f21543a && AbstractC6405j.m14274b(this.f21544b, c4290b.f21544b) && AbstractC6405j.m14274b(this.f21545c, c4290b.f21545c) && AbstractC6405j.m14274b(this.f21546d, c4290b.f21546d);
    }

    public final int hashCode() {
        int iHashCode = this.f21543a.hashCode() * 31;
        String str = this.f21544b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f21545c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0701g c0701g = this.f21546d;
        return iHashCode3 + (c0701g != null ? c0701g.hashCode() : 0);
    }

    public final String toString() {
        return "GrpcServiceError(statusCode=" + this.f21543a + ", detailCode=" + this.f21544b + ", detailMessage=" + this.f21545c + ", fraudChallenge=" + this.f21546d + ")";
    }
}
