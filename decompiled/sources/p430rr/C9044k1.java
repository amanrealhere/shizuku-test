package p430rr;

import ac.AbstractC0223i;
import androidx.fragment.app.C0468m0;
import java.util.Objects;
import java.util.Set;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: rr.k1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9044k1 {

    /* JADX INFO: renamed from: a */
    public final int f37549a;

    /* JADX INFO: renamed from: b */
    public final long f37550b;

    /* JADX INFO: renamed from: c */
    public final AbstractC0223i f37551c;

    public C9044k1(int i11, long j11, Set set) {
        this.f37549a = i11;
        this.f37550b = j11;
        this.f37551c = AbstractC0223i.m551s(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9044k1.class != obj.getClass()) {
            return false;
        }
        C9044k1 c9044k1 = (C9044k1) obj;
        return this.f37549a == c9044k1.f37549a && this.f37550b == c9044k1.f37550b && Objects.equals(this.f37551c, c9044k1.f37551c);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f37549a), Long.valueOf(this.f37550b), this.f37551c);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1364b(this.f37549a, "maxAttempts");
        c0468m0M22073b.m1368f(this.f37550b, "hedgingDelayNanos");
        c0468m0M22073b.m1372j(this.f37551c, "nonFatalStatusCodes");
        return c0468m0M22073b.toString();
    }
}
