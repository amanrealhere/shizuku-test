package p403qr;

import androidx.fragment.app.C0468m0;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import java.util.Objects;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8635i1 {

    /* JADX INFO: renamed from: a */
    public final C8668t1 f36383a;

    /* JADX INFO: renamed from: b */
    public final Object f36384b;

    public C8635i1(Object obj) {
        this.f36384b = obj;
        this.f36383a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8635i1.class == obj.getClass()) {
            C8635i1 c8635i1 = (C8635i1) obj;
            if (Objects.equals(this.f36383a, c8635i1.f36383a) && Objects.equals(this.f36384b, c8635i1.f36384b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f36383a, this.f36384b);
    }

    public final String toString() {
        Object obj = this.f36384b;
        if (obj != null) {
            C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
            c0468m0M22073b.m1372j(obj, "config");
            return c0468m0M22073b.toString();
        }
        C0468m0 c0468m0M22073b2 = AbstractC12544nf.m22073b(this);
        c0468m0M22073b2.m1372j(this.f36383a, "error");
        return c0468m0M22073b2.toString();
    }

    public C8635i1(C8668t1 c8668t1) {
        this.f36384b = null;
        AbstractC12580pf.m22112i(c8668t1, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
        this.f36383a = c8668t1;
        AbstractC12580pf.m22106c("cannot use OK status: %s", c8668t1, !c8668t1.m17839f());
    }
}
