package cd;

import java.io.IOException;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p474u9.AbstractC10177l0;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.m1 */
/* JADX INFO: loaded from: classes.dex */
public class C1664m1 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        try {
            int iMo3502M = c5412a.mo3502M();
            if (iMo3502M <= 65535 && iMo3502M >= -32768) {
                return Short.valueOf((short) iMo3502M);
            }
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(iMo3502M, "Lossy conversion from ", " to short; at path ");
            sbM19444j.append(c5412a.mo3520x());
            throw new C13117u(sbM19444j.toString());
        } catch (NumberFormatException e2) {
            throw new C13117u(e2);
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            c5414c.mo3536t();
        } else {
            c5414c.mo3524L(number.shortValue());
        }
    }
}
