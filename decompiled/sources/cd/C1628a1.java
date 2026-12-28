package cd;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13111o;

/* JADX INFO: renamed from: cd.a1 */
/* JADX INFO: loaded from: classes.dex */
public class C1628a1 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        try {
            String strMo3507a0 = c5412a.mo3507a0();
            if (strMo3507a0.equals("null")) {
                return null;
            }
            return new URI(strMo3507a0);
        } catch (URISyntaxException e2) {
            throw new C13111o(e2);
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        URI uri = (URI) obj;
        c5414c.mo3527T(uri == null ? null : uri.toASCIIString());
    }
}
