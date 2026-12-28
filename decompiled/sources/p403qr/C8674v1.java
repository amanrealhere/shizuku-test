package p403qr;

import androidx.fragment.app.C0468m0;
import java.util.Objects;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: qr.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8674v1 {

    /* JADX INFO: renamed from: a */
    public final C8668t1 f36476a;

    /* JADX INFO: renamed from: b */
    public final Object f36477b;

    public C8674v1(C8668t1 c8668t1, Object obj) {
        this.f36476a = c8668t1;
        this.f36477b = obj;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m17842a() {
        return this.f36476a == null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8674v1)) {
            return false;
        }
        C8674v1 c8674v1 = (C8674v1) obj;
        if (m17842a() != c8674v1.m17842a()) {
            return false;
        }
        return m17842a() ? Objects.equals(this.f36477b, c8674v1.f36477b) : Objects.equals(this.f36476a, c8674v1.f36476a);
    }

    public final int hashCode() {
        return Objects.hash(this.f36476a, this.f36477b);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        C8668t1 c8668t1 = this.f36476a;
        if (c8668t1 == null) {
            c0468m0M22073b.m1372j(this.f36477b, "value");
        } else {
            c0468m0M22073b.m1372j(c8668t1, "error");
        }
        return c0468m0M22073b.toString();
    }
}
