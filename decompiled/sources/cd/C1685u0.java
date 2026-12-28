package cd;

import bd.AbstractC1112h;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.math.BigInteger;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.u0 */
/* JADX INFO: loaded from: classes.dex */
public class C1685u0 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        String strMo3507a0 = c5412a.mo3507a0();
        try {
            AbstractC1112h.m2777c(strMo3507a0);
            return new BigInteger(strMo3507a0);
        } catch (NumberFormatException e2) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Failed parsing '", strMo3507a0, "' as BigInteger; at path ");
            sbM8501r.append(c5412a.mo3520x());
            throw new C13117u(sbM8501r.toString(), e2);
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        c5414c.mo3526P((BigInteger) obj);
    }
}
