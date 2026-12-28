package p430rr;

import androidx.fragment.app.C0468m0;
import java.util.Objects;
import p403qr.AbstractC8658q0;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.g5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9020g5 {

    /* JADX INFO: renamed from: a */
    public final AbstractC8658q0 f37419a;

    /* JADX INFO: renamed from: b */
    public final Object f37420b;

    public C9020g5(AbstractC8658q0 abstractC8658q0, Object obj) {
        AbstractC12580pf.m22112i(abstractC8658q0, "provider");
        this.f37419a = abstractC8658q0;
        this.f37420b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9020g5.class == obj.getClass()) {
            C9020g5 c9020g5 = (C9020g5) obj;
            if (Objects.equals(this.f37419a, c9020g5.f37419a) && Objects.equals(this.f37420b, c9020g5.f37420b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f37419a, this.f37420b);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f37419a, "provider");
        c0468m0M22073b.m1372j(this.f37420b, "config");
        return c0468m0M22073b.toString();
    }
}
