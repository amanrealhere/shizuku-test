package p291ln;

import com.google.protobuf.AbstractC1813f;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C2015v9;
import com.samsung.scs.vision.ScsVisionResponse;
import java.io.IOException;

/* JADX INFO: renamed from: ln.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6756d0 extends AbstractC1813f {
    @Override // com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: c */
    public final Object mo3897c(AbstractC1957r abstractC1957r, C1795d5 c1795d5) throws C1760a7 {
        C6758e0 c6758e0M10033S = ScsVisionResponse.f18800s.mo3883d();
        try {
            c6758e0M10033S.m14898t0(abstractC1957r, c1795d5);
            return c6758e0M10033S.mo3894t();
        } catch (C1760a7 e2) {
            c6758e0M10033S.mo3894t();
            throw e2;
        } catch (C2015v9 e11) {
            C1760a7 c1760a7M4713a = e11.m4713a();
            c6758e0M10033S.mo3894t();
            throw c1760a7M4713a;
        } catch (IOException e12) {
            C1760a7 c1760a7 = new C1760a7(e12.getMessage(), e12);
            c6758e0M10033S.mo3894t();
            throw c1760a7;
        }
    }
}
