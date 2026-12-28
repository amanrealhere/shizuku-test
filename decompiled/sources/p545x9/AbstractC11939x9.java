package p545x9;

import cc.C1623e;
import com.samsung.android.ocr.AbstractC2834b;
import java.nio.charset.StandardCharsets;
import java.security.PrivateKey;
import java.security.Signature;
import p088d9.C3977g;
import p459tb.C9783a;
import p459tb.C9785c;
import p475ub.AbstractC10365z;

/* JADX INFO: renamed from: x9.x9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11939x9 {
    /* JADX INFO: renamed from: a */
    public static String m21326a(PrivateKey privateKey, C3977g c3977g, C9783a c9783a, C9785c c9785c) {
        String strM3473c;
        String strM3473c2;
        StringBuilder sb2 = new StringBuilder();
        c3977g.getClass();
        byte[] byteArray = C3977g.m11417k(c9783a).toByteArray();
        String strM3473c3 = null;
        if (byteArray == null) {
            strM3473c = null;
        } else {
            C1623e c1623eMo3471g = C1623e.f6570e;
            if (c1623eMo3471g.f6573b != null) {
                c1623eMo3471g = c1623eMo3471g.mo3471g(c1623eMo3471g.f6572a, null);
            }
            strM3473c = c1623eMo3471g.m3473c(byteArray);
        }
        sb2.append(strM3473c);
        sb2.append(".");
        byte[] byteArray2 = C3977g.m11417k(c9785c).toByteArray();
        if (byteArray2 == null) {
            strM3473c2 = null;
        } else {
            C1623e c1623eMo3471g2 = C1623e.f6570e;
            if (c1623eMo3471g2.f6573b != null) {
                c1623eMo3471g2 = c1623eMo3471g2.mo3471g(c1623eMo3471g2.f6572a, null);
            }
            strM3473c2 = c1623eMo3471g2.m3473c(byteArray2);
        }
        sb2.append(strM3473c2);
        String string = sb2.toString();
        String str = AbstractC10365z.f41541a;
        byte[] bytes = string == null ? null : string.getBytes(StandardCharsets.UTF_8);
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(privateKey);
        signature.update(bytes);
        byte[] bArrSign = signature.sign();
        StringBuilder sbM8500q = AbstractC2834b.m8500q(string, ".");
        if (bArrSign != null) {
            C1623e c1623eMo3471g3 = C1623e.f6570e;
            if (c1623eMo3471g3.f6573b != null) {
                c1623eMo3471g3 = c1623eMo3471g3.mo3471g(c1623eMo3471g3.f6572a, null);
            }
            strM3473c3 = c1623eMo3471g3.m3473c(bArrSign);
        }
        sbM8500q.append(strM3473c3);
        return sbM8500q.toString();
    }
}
