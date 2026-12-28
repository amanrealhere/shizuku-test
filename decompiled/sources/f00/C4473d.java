package f00;

import c10.C1383r1;
import c50.AbstractC1559c;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Enumeration;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8737a1;
import p410qz.C8746d1;
import p410qz.C8756h;
import p410qz.C8768l;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: f00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4473d extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public AbstractC8786r f22013a;

    /* JADX INFO: renamed from: b */
    public C4501t f22014b;

    /* JADX INFO: renamed from: c */
    public C8768l f22015c;

    /* JADX INFO: renamed from: q */
    public static C4473d m11890q(Object obj) {
        if (obj instanceof C4473d) {
            return (C4473d) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C4473d c4473d = new C4473d();
        c4473d.f22013a = null;
        c4473d.f22014b = null;
        c4473d.f22015c = null;
        Enumeration enumerationMo18043G = abstractC8801wM18046D.mo18043G();
        while (true) {
            if (!enumerationMo18043G.hasMoreElements()) {
                if ((c4473d.f22014b == null) == (c4473d.f22015c == null)) {
                    return c4473d;
                }
                throw new IllegalArgumentException("AuthorityKeyIdentifier authorityCertIssuer and authorityCertSerialNumber MUST both be present or both be absent");
            }
            AbstractC8808z abstractC8808zM18056F = AbstractC8808z.m18056F(enumerationMo18043G.nextElement());
            int i11 = abstractC8808zM18056F.f36750c;
            if (i11 == 0) {
                AbstractC11757i7.m21070a(abstractC8808zM18056F);
                C8735a c8735a = AbstractC8786r.f36712b;
                AbstractC8792t abstractC8792tM18058C = abstractC8808zM18056F.m18058C(false, c8735a);
                c8735a.m2700J0(abstractC8792tM18058C);
                c4473d.f22013a = (AbstractC8786r) abstractC8792tM18058C;
            } else if (i11 == 1) {
                c4473d.f22014b = new C4501t((AbstractC8801w) AbstractC8801w.f36739b.m2707Q0(abstractC8808zM18056F, false));
            } else {
                if (i11 != 2) {
                    throw new IllegalArgumentException("illegal tag");
                }
                C8735a c8735a2 = C8768l.f36672c;
                AbstractC11757i7.m21070a(abstractC8808zM18056F);
                AbstractC8792t abstractC8792tM18058C2 = abstractC8808zM18056F.m18058C(false, c8735a2);
                c8735a2.m2700J0(abstractC8792tM18058C2);
                c4473d.f22015c = (C8768l) abstractC8792tM18058C2;
            }
        }
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(3);
        AbstractC8786r abstractC8786r = this.f22013a;
        if (abstractC8786r != null) {
            c8756h.m17969a(new C8746d1(false, 0, abstractC8786r));
        }
        C4501t c4501t = this.f22014b;
        if (c4501t != null) {
            c8756h.m17969a(new C8746d1(false, 1, c4501t));
        }
        C8768l c8768l = this.f22015c;
        if (c8768l != null) {
            c8756h.m17969a(new C8746d1(false, 2, c8768l));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public final String toString() {
        String strM3440e;
        AbstractC8786r abstractC8786r = this.f22013a;
        if (abstractC8786r != null) {
            byte[] bArr = abstractC8786r.f36714a;
            C1383r1 c1383r1 = AbstractC1559c.f6369a;
            strM3440e = AbstractC1559c.m3440e(0, bArr.length, bArr);
        } else {
            strM3440e = "null";
        }
        return AbstractC2834b.m8493j("AuthorityKeyIdentifier: KeyID(", strM3440e, ")");
    }
}
