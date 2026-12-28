package cd;

import java.io.IOException;
import java.util.BitSet;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p474u9.AbstractC10177l0;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.f1 */
/* JADX INFO: loaded from: classes.dex */
public class C1643f1 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        BitSet bitSet = new BitSet();
        c5412a.mo3506a();
        EnumC5413b enumC5413bMo3509g0 = c5412a.mo3509g0();
        int i11 = 0;
        while (enumC5413bMo3509g0 != EnumC5413b.END_ARRAY) {
            int i12 = AbstractC1652i1.f6622a[enumC5413bMo3509g0.ordinal()];
            boolean zMo3500J = true;
            if (i12 == 1 || i12 == 2) {
                int iMo3502M = c5412a.mo3502M();
                if (iMo3502M == 0) {
                    zMo3500J = false;
                } else if (iMo3502M != 1) {
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(iMo3502M, "Invalid bitset value ", ", expected 0 or 1; at path ");
                    sbM19444j.append(c5412a.mo3520x());
                    throw new C13117u(sbM19444j.toString());
                }
            } else {
                if (i12 != 3) {
                    throw new C13117u("Invalid bitset value type: " + enumC5413bMo3509g0 + "; at path " + c5412a.mo3514s());
                }
                zMo3500J = c5412a.mo3500J();
            }
            if (zMo3500J) {
                bitSet.set(i11);
            }
            i11++;
            enumC5413bMo3509g0 = c5412a.mo3509g0();
        }
        c5412a.mo3510j();
        return bitSet;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        c5414c.mo3531d();
        int length = bitSet.length();
        for (int i11 = 0; i11 < length; i11++) {
            c5414c.mo3524L(bitSet.get(i11) ? 1L : 0L);
        }
        c5414c.mo3533j();
    }
}
