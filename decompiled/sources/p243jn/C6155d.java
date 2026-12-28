package p243jn;

import com.google.protobuf.AbstractC1813f;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C2015v9;
import java.io.IOException;

/* JADX INFO: renamed from: jn.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6155d extends AbstractC1813f {
    @Override // com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: c */
    public final Object mo3897c(AbstractC1957r abstractC1957r, C1795d5 c1795d5) throws C1760a7 {
        C6156e c6156eM13944R = C6157f.f27464f.mo3883d();
        try {
            c6156eM13944R.m13943s0(abstractC1957r, c1795d5);
            return c6156eM13944R.mo3894t();
        } catch (C1760a7 e2) {
            c6156eM13944R.mo3894t();
            throw e2;
        } catch (C2015v9 e11) {
            C1760a7 c1760a7M4713a = e11.m4713a();
            c6156eM13944R.mo3894t();
            throw c1760a7M4713a;
        } catch (IOException e12) {
            C1760a7 c1760a7 = new C1760a7(e12.getMessage(), e12);
            c6156eM13944R.mo3894t();
            throw c1760a7;
        }
    }
}
