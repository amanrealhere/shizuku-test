package p430rr;

import androidx.fragment.app.C0468m0;
import java.util.Map;
import java.util.Objects;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.f5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9013f5 {

    /* JADX INFO: renamed from: a */
    public final String f37405a;

    /* JADX INFO: renamed from: b */
    public final Map f37406b;

    public C9013f5(String str, Map map) {
        AbstractC12580pf.m22112i(str, "policyName");
        this.f37405a = str;
        AbstractC12580pf.m22112i(map, "rawConfigValue");
        this.f37406b = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9013f5) {
            C9013f5 c9013f5 = (C9013f5) obj;
            if (this.f37405a.equals(c9013f5.f37405a) && this.f37406b.equals(c9013f5.f37406b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f37405a, this.f37406b);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f37405a, "policyName");
        c0468m0M22073b.m1372j(this.f37406b, "rawConfigValue");
        return c0468m0M22073b.toString();
    }
}
