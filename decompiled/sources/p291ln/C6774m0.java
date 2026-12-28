package p291ln;

import com.google.protobuf.AbstractC1813f;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C2015v9;
import java.io.IOException;

/* JADX INFO: renamed from: ln.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6774m0 extends AbstractC1813f {
    @Override // com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: c */
    public final Object mo3897c(AbstractC1957r abstractC1957r, C1795d5 c1795d5) throws C1760a7 {
        C6776n0 c6776n0M14965U = C6778o0.f29486L.mo3883d();
        try {
            c6776n0M14965U.m14958t0(abstractC1957r, c1795d5);
            return c6776n0M14965U.mo3894t();
        } catch (C1760a7 e2) {
            c6776n0M14965U.mo3894t();
            throw e2;
        } catch (C2015v9 e11) {
            C1760a7 c1760a7M4713a = e11.m4713a();
            c6776n0M14965U.mo3894t();
            throw c1760a7M4713a;
        } catch (IOException e12) {
            C1760a7 c1760a7 = new C1760a7(e12.getMessage(), e12);
            c6776n0M14965U.mo3894t();
            throw c1760a7;
        }
    }
}
