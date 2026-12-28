package p474u9;

import com.samsung.android.ocr.AbstractC2834b;
import d30.C3846a;
import d30.C3850e;
import h00.InterfaceC5247k0;
import h00.InterfaceC5263v;
import l00.C6479c0;
import l00.C6489h0;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;

/* JADX INFO: renamed from: u9.i6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10150i6 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC5263v m19394a(int i11, C8783q c8783q) {
        InterfaceC5247k0 c6489h0;
        if (c8783q.m18033x(InterfaceC11575d.f44751a)) {
            c6489h0 = new C6479c0();
        } else {
            if (!c8783q.m18033x(InterfaceC11575d.f44783q)) {
                throw new IllegalArgumentException(AbstractC2834b.m8495l("unrecognized digest OID: ", c8783q));
            }
            c6489h0 = new C6489h0(256);
        }
        return (InterfaceC11575d.f44783q.m18033x(c8783q) || c6489h0.mo11228i() != i11) ? new C3846a(c6489h0, i11) : c6489h0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5263v m19395b(C3850e c3850e) {
        return m19394a(c3850e.f20387b, c3850e.f20391f);
    }
}
