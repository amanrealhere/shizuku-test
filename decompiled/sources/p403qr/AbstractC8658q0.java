package p403qr;

import androidx.fragment.app.C0468m0;
import java.util.Map;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: qr.q0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8658q0 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public static final C8635i1 f36426j = new C8635i1(new C8633i(5));

    /* JADX INFO: renamed from: O */
    public abstract String mo13233O();

    /* JADX INFO: renamed from: P */
    public C8635i1 mo13234P(Map map) {
        return f36426j;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(mo13233O(), "policy");
        c0468m0M22073b.m1364b(5, "priority");
        c0468m0M22073b.m1374l("available", true);
        return c0468m0M22073b.toString();
    }
}
