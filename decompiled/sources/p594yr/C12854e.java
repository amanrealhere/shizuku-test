package p594yr;

import androidx.fragment.app.C0468m0;
import java.util.Objects;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8658q0;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12854e {

    /* JADX INFO: renamed from: a */
    public final AbstractC8618d f47564a;

    /* JADX INFO: renamed from: b */
    public final Object f47565b;

    public C12854e(AbstractC8658q0 abstractC8658q0, Object obj) {
        AbstractC12580pf.m22112i(abstractC8658q0, "childFactory");
        this.f47564a = abstractC8658q0;
        this.f47565b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12854e)) {
            return false;
        }
        C12854e c12854e = (C12854e) obj;
        return Objects.equals(this.f47564a, c12854e.f47564a) && Objects.equals(this.f47565b, c12854e.f47565b);
    }

    public final int hashCode() {
        return Objects.hash(this.f47564a, this.f47565b);
    }

    public final String toString() {
        C0468m0 c0468m0 = new C0468m0("GracefulSwitchLoadBalancer.Config");
        c0468m0.m1372j(this.f47564a, "childFactory");
        c0468m0.m1372j(this.f47565b, "childConfig");
        return c0468m0.toString();
    }
}
