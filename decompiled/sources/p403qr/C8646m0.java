package p403qr;

import androidx.fragment.app.C0468m0;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import java.util.Objects;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8646m0 {

    /* JADX INFO: renamed from: g */
    public static final C8646m0 f36403g = new C8646m0(null, C8668t1.f36449e, false);

    /* JADX INFO: renamed from: a */
    public final AbstractC8618d f36404a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8624f f36405b;

    /* JADX INFO: renamed from: c */
    public final C8668t1 f36406c;

    /* JADX INFO: renamed from: d */
    public final boolean f36407d;

    /* JADX INFO: renamed from: e */
    public final String f36408e;

    /* JADX INFO: renamed from: f */
    public final String f36409f;

    public C8646m0(AbstractC8618d abstractC8618d, C8668t1 c8668t1, boolean z9) {
        this(abstractC8618d, null, c8668t1, z9, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static C8646m0 m17812a(C8668t1 c8668t1) {
        AbstractC12580pf.m22108e(!c8668t1.m17839f(), "error status shouldn't be OK");
        return new C8646m0(null, c8668t1, false);
    }

    /* JADX INFO: renamed from: b */
    public static C8646m0 m17813b(String str) {
        AbstractC12580pf.m22112i(str, "delayReason");
        return new C8646m0(null, null, C8668t1.f36449e, false, "connecting", str);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8646m0)) {
            return false;
        }
        C8646m0 c8646m0 = (C8646m0) obj;
        return Objects.equals(this.f36404a, c8646m0.f36404a) && Objects.equals(this.f36406c, c8646m0.f36406c) && Objects.equals(this.f36405b, c8646m0.f36405b) && this.f36407d == c8646m0.f36407d;
    }

    public final int hashCode() {
        return Objects.hash(this.f36404a, this.f36406c, this.f36405b, Boolean.valueOf(this.f36407d));
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f36404a, "subchannel");
        c0468m0M22073b.m1372j(this.f36405b, "streamTracerFactory");
        c0468m0M22073b.m1372j(this.f36406c, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
        c0468m0M22073b.m1374l("drop", this.f36407d);
        c0468m0M22073b.m1372j(null, "authority-override");
        return c0468m0M22073b.toString();
    }

    public C8646m0(AbstractC8618d abstractC8618d, AbstractC8624f abstractC8624f, C8668t1 c8668t1, boolean z9, String str, String str2) {
        this.f36404a = abstractC8618d;
        this.f36405b = abstractC8624f;
        AbstractC12580pf.m22112i(c8668t1, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
        this.f36406c = c8668t1;
        this.f36407d = z9;
        this.f36408e = str;
        this.f36409f = str2;
    }
}
