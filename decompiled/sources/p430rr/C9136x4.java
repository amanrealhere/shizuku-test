package p430rr;

import ac.AbstractC0223i;
import androidx.fragment.app.C0468m0;
import java.util.Objects;
import java.util.Set;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: rr.x4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9136x4 {

    /* JADX INFO: renamed from: a */
    public final int f37973a;

    /* JADX INFO: renamed from: b */
    public final long f37974b;

    /* JADX INFO: renamed from: c */
    public final long f37975c;

    /* JADX INFO: renamed from: d */
    public final double f37976d;

    /* JADX INFO: renamed from: e */
    public final Long f37977e;

    /* JADX INFO: renamed from: f */
    public final AbstractC0223i f37978f;

    public C9136x4(int i11, long j11, long j12, double d11, Long l11, Set set) {
        this.f37973a = i11;
        this.f37974b = j11;
        this.f37975c = j12;
        this.f37976d = d11;
        this.f37977e = l11;
        this.f37978f = AbstractC0223i.m551s(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9136x4)) {
            return false;
        }
        C9136x4 c9136x4 = (C9136x4) obj;
        return this.f37973a == c9136x4.f37973a && this.f37974b == c9136x4.f37974b && this.f37975c == c9136x4.f37975c && Double.compare(this.f37976d, c9136x4.f37976d) == 0 && Objects.equals(this.f37977e, c9136x4.f37977e) && Objects.equals(this.f37978f, c9136x4.f37978f);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f37973a), Long.valueOf(this.f37974b), Long.valueOf(this.f37975c), Double.valueOf(this.f37976d), this.f37977e, this.f37978f);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1364b(this.f37973a, "maxAttempts");
        c0468m0M22073b.m1368f(this.f37974b, "initialBackoffNanos");
        c0468m0M22073b.m1368f(this.f37975c, "maxBackoffNanos");
        c0468m0M22073b.m1375m("backoffMultiplier", String.valueOf(this.f37976d));
        c0468m0M22073b.m1372j(this.f37977e, "perAttemptRecvTimeoutNanos");
        c0468m0M22073b.m1372j(this.f37978f, "retryableStatusCodes");
        return c0468m0M22073b.toString();
    }
}
