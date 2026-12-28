package f00;

import b50.AbstractC1071k;
import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;

/* JADX INFO: renamed from: f00.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C4491m extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C4493n f22065a;

    /* JADX INFO: renamed from: b */
    public C4476e0 f22066b;

    /* JADX INFO: renamed from: c */
    public C4501t f22067c;

    /* JADX INFO: renamed from: q */
    public static void m11909q(StringBuilder sb2, String str, String str2, String str3) {
        AbstractC0073a.m146B(sb2, "    ", str2, ":", str);
        AbstractC0073a.m146B(sb2, "    ", "    ", str3, str);
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        C4493n c4493n = this.f22065a;
        if (c4493n != null) {
            c8756h.m17969a(new C8746d1(true, 0, c4493n));
        }
        C4476e0 c4476e0 = this.f22066b;
        if (c4476e0 != null) {
            c8756h.m17969a(new C8746d1(false, 1, c4476e0));
        }
        C4501t c4501t = this.f22067c;
        if (c4501t != null) {
            c8756h.m17969a(new C8746d1(false, 2, c4501t));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public final String toString() {
        String str = AbstractC1071k.f4808a;
        StringBuilder sbM8500q = AbstractC2834b.m8500q("DistributionPoint: [", str);
        C4493n c4493n = this.f22065a;
        if (c4493n != null) {
            m11909q(sbM8500q, str, "distributionPoint", c4493n.toString());
        }
        C4476e0 c4476e0 = this.f22066b;
        if (c4476e0 != null) {
            m11909q(sbM8500q, str, "reasons", c4476e0.mo10909h());
        }
        C4501t c4501t = this.f22067c;
        if (c4501t != null) {
            m11909q(sbM8500q, str, "cRLIssuer", c4501t.toString());
        }
        return AbstractC0073a.m167s(sbM8500q, "]", str);
    }
}
