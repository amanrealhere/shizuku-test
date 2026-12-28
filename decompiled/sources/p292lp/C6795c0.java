package p292lp;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: lp.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6795c0 {

    /* JADX INFO: renamed from: a */
    public final String f29570a;

    /* JADX INFO: renamed from: b */
    public final String f29571b;

    /* JADX INFO: renamed from: c */
    public final String f29572c;

    /* JADX INFO: renamed from: d */
    public final String f29573d;

    /* JADX INFO: renamed from: e */
    public final String f29574e;

    /* JADX INFO: renamed from: f */
    public final long f29575f;

    /* JADX INFO: renamed from: g */
    public final long f29576g;

    /* JADX INFO: renamed from: h */
    public final boolean f29577h;

    /* JADX INFO: renamed from: i */
    public final boolean f29578i;

    public C6795c0(String fptHex, String policyId, String appId, String challengeKeyId, String fraudNonce, long j11, long j12, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(fptHex, "fptHex");
        AbstractC6405j.m14278f(policyId, "policyId");
        AbstractC6405j.m14278f(appId, "appId");
        AbstractC6405j.m14278f(challengeKeyId, "challengeKeyId");
        AbstractC6405j.m14278f(fraudNonce, "fraudNonce");
        this.f29570a = fptHex;
        this.f29571b = policyId;
        this.f29572c = appId;
        this.f29573d = challengeKeyId;
        this.f29574e = fraudNonce;
        this.f29575f = j11;
        this.f29576g = j12;
        this.f29577h = z9;
        this.f29578i = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6795c0)) {
            return false;
        }
        C6795c0 c6795c0 = (C6795c0) obj;
        return AbstractC6405j.m14274b(this.f29570a, c6795c0.f29570a) && AbstractC6405j.m14274b(this.f29571b, c6795c0.f29571b) && AbstractC6405j.m14274b(this.f29572c, c6795c0.f29572c) && AbstractC6405j.m14274b(this.f29573d, c6795c0.f29573d) && AbstractC6405j.m14274b(this.f29574e, c6795c0.f29574e) && this.f29575f == c6795c0.f29575f && this.f29576g == c6795c0.f29576g && this.f29577h == c6795c0.f29577h && this.f29578i == c6795c0.f29578i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29578i) + AbstractC0073a.m151c(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.f29570a.hashCode() * 31, 31, this.f29571b), 31, this.f29572c), 31, this.f29573d), 31, this.f29574e), this.f29575f, 31), this.f29576g, 31), 31, this.f29577h);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("CachedFpt(fptHex=", this.f29570a, ", policyId=", this.f29571b, ", appId=");
        AbstractC0073a.m146B(sbM17555p, this.f29572c, ", challengeKeyId=", this.f29573d, ", fraudNonce=");
        sbM17555p.append(this.f29574e);
        sbM17555p.append(", expiresAtSeconds=");
        sbM17555p.append(this.f29575f);
        sbM17555p.append(", localExpiresAtSeconds=");
        sbM17555p.append(this.f29576g);
        sbM17555p.append(", dueForRenewal=");
        sbM17555p.append(this.f29577h);
        sbM17555p.append(", pastDeadlineButBoundByLtt=");
        sbM17555p.append(this.f29578i);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
