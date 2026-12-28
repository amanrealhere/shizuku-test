package p403qr;

import androidx.fragment.app.C0468m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p306m8.C7238b;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8649n0 {

    /* JADX INFO: renamed from: a */
    public final List f36415a;

    /* JADX INFO: renamed from: b */
    public final C8606a f36416b;

    /* JADX INFO: renamed from: c */
    public final Object f36417c;

    public C8649n0(List list, C8606a c8606a, Object obj) {
        AbstractC12580pf.m22112i(list, "addresses");
        this.f36415a = Collections.unmodifiableList(new ArrayList(list));
        AbstractC12580pf.m22112i(c8606a, "attributes");
        this.f36416b = c8606a;
        this.f36417c = obj;
    }

    /* JADX INFO: renamed from: a */
    public final C7238b m17817a() {
        C7238b c7238b = new C7238b(13, false);
        C8606a c8606a = C8606a.f36290b;
        c7238b.f30697b = this.f36415a;
        c7238b.f30698c = this.f36416b;
        c7238b.f30699d = this.f36417c;
        return c7238b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8649n0)) {
            return false;
        }
        C8649n0 c8649n0 = (C8649n0) obj;
        return Objects.equals(this.f36415a, c8649n0.f36415a) && Objects.equals(this.f36416b, c8649n0.f36416b) && Objects.equals(this.f36417c, c8649n0.f36417c);
    }

    public final int hashCode() {
        return Objects.hash(this.f36415a, this.f36416b, this.f36417c);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f36415a, "addresses");
        c0468m0M22073b.m1372j(this.f36417c, "loadBalancingPolicyConfig");
        c0468m0M22073b.m1372j(this.f36416b, "attributes");
        return c0468m0M22073b.toString();
    }
}
