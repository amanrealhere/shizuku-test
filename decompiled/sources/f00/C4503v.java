package f00;

import b50.AbstractC1071k;
import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8747e;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: f00.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C4503v extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C4493n f22130a;

    /* JADX INFO: renamed from: b */
    public boolean f22131b;

    /* JADX INFO: renamed from: c */
    public boolean f22132c;

    /* JADX INFO: renamed from: d */
    public C4476e0 f22133d;

    /* JADX INFO: renamed from: e */
    public boolean f22134e;

    /* JADX INFO: renamed from: f */
    public boolean f22135f;

    /* JADX INFO: renamed from: s */
    public AbstractC8801w f22136s;

    /* JADX INFO: renamed from: q */
    public static void m11924q(StringBuilder sb2, String str, String str2, String str3) {
        AbstractC0073a.m146B(sb2, "    ", str2, ":", str);
        AbstractC0073a.m146B(sb2, "    ", "    ", str3, str);
    }

    /* JADX INFO: renamed from: r */
    public static C4503v m11925r(Object obj) {
        if (obj instanceof C4503v) {
            return (C4503v) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4503v c4503v = new C4503v();
        c4503v.f22136s = abstractC8801wM18046D;
        for (int i11 = 0; i11 != abstractC8801wM18046D.size(); i11++) {
            AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(abstractC8801wM18046D.mo18042F(i11));
            int i12 = abstractC8808zM18056F.f36750c;
            if (i12 != 0) {
                C8735a c8735a = C8747e.f36632b;
                if (i12 == 1) {
                    AbstractC11757i7.m21070a(abstractC8808zM18056F);
                    AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C);
                    c4503v.f22131b = ((C8747e) abstractC8792tM18058C).m17963C();
                } else if (i12 == 2) {
                    AbstractC11757i7.m21070a(abstractC8808zM18056F);
                    AbstractC8792t abstractC8792tM18058C2 = abstractC8808zM18056F.m18058C(false, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C2);
                    c4503v.f22132c = ((C8747e) abstractC8792tM18058C2).m17963C();
                } else if (i12 == 3) {
                    AbstractC11757i7.m21070a(abstractC8808zM18056F);
                    C8735a c8735a2 = AbstractC8741c.f36623b;
                    AbstractC8792t abstractC8792tM18058C3 = abstractC8808zM18056F.m18058C(false, c8735a2);
                    c8735a2.m2700J0(abstractC8792tM18058C3);
                    c4503v.f22133d = new C4476e0((AbstractC8741c) abstractC8792tM18058C3);
                } else if (i12 == 4) {
                    AbstractC11757i7.m21070a(abstractC8808zM18056F);
                    AbstractC8792t abstractC8792tM18058C4 = abstractC8808zM18056F.m18058C(false, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C4);
                    c4503v.f22134e = ((C8747e) abstractC8792tM18058C4).m17963C();
                } else {
                    if (i12 != 5) {
                        throw new IllegalArgumentException("unknown tag in IssuingDistributionPoint");
                    }
                    AbstractC11757i7.m21070a(abstractC8808zM18056F);
                    AbstractC8792t abstractC8792tM18058C5 = abstractC8808zM18056F.m18058C(false, c8735a);
                    c8735a.m2700J0(abstractC8792tM18058C5);
                    c4503v.f22135f = ((C8747e) abstractC8792tM18058C5).m17963C();
                }
            } else {
                c4503v.f22130a = C4493n.m11911r(abstractC8808zM18056F);
            }
        }
        return c4503v;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f22136s;
    }

    public final String toString() {
        String str = AbstractC1071k.f4808a;
        StringBuilder sbM8500q = AbstractC2834b.m8500q("IssuingDistributionPoint: [", str);
        C4493n c4493n = this.f22130a;
        if (c4493n != null) {
            m11924q(sbM8500q, str, "distributionPoint", c4493n.toString());
        }
        boolean z9 = this.f22131b;
        if (z9) {
            m11924q(sbM8500q, str, "onlyContainsUserCerts", z9 ? "true" : "false");
        }
        boolean z11 = this.f22132c;
        if (z11) {
            m11924q(sbM8500q, str, "onlyContainsCACerts", z11 ? "true" : "false");
        }
        C4476e0 c4476e0 = this.f22133d;
        if (c4476e0 != null) {
            m11924q(sbM8500q, str, "onlySomeReasons", c4476e0.mo10909h());
        }
        boolean z12 = this.f22135f;
        if (z12) {
            m11924q(sbM8500q, str, "onlyContainsAttributeCerts", z12 ? "true" : "false");
        }
        boolean z13 = this.f22134e;
        if (z13) {
            m11924q(sbM8500q, str, "indirectCRL", z13 ? "true" : "false");
        }
        return AbstractC0073a.m167s(sbM8500q, "]", str);
    }
}
