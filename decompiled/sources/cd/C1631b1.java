package cd;

import java.io.IOException;
import java.net.InetAddress;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: cd.b1 */
/* JADX INFO: loaded from: classes.dex */
public class C1631b1 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() != EnumC5413b.NULL) {
            return InetAddress.getByName(c5412a.mo3507a0());
        }
        c5412a.mo3505W();
        return null;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        InetAddress inetAddress = (InetAddress) obj;
        c5414c.mo3527T(inetAddress == null ? null : inetAddress.getHostAddress());
    }
}
