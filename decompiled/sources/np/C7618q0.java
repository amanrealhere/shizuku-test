package np;

import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: np.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7618q0 {

    /* JADX INFO: renamed from: a */
    public final RekorConfig f31927a;

    /* JADX INFO: renamed from: b */
    public final DsseConfig f31928b;

    /* JADX INFO: renamed from: c */
    public final List f31929c;

    public C7618q0(RekorConfig rekorConfig, DsseConfig dsseConfig, List tlogEndpoints) {
        AbstractC6405j.m14278f(tlogEndpoints, "tlogEndpoints");
        this.f31927a = rekorConfig;
        this.f31928b = dsseConfig;
        this.f31929c = tlogEndpoints;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7618q0)) {
            return false;
        }
        C7618q0 c7618q0 = (C7618q0) obj;
        return AbstractC6405j.m14274b(this.f31927a, c7618q0.f31927a) && AbstractC6405j.m14274b(this.f31928b, c7618q0.f31928b) && AbstractC6405j.m14274b(this.f31929c, c7618q0.f31929c);
    }

    public final int hashCode() {
        return this.f31929c.hashCode() + ((this.f31928b.hashCode() + (this.f31927a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PendingTransparencyConfig(rekorConfig=" + this.f31927a + ", dsseConfig=" + this.f31928b + ", tlogEndpoints=" + this.f31929c + ")";
    }
}
