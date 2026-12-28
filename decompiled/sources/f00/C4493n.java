package f00;

import b50.AbstractC1071k;
import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.AbstractC8808z;
import p410qz.C8735a;
import p410qz.C8746d1;
import p410qz.InterfaceC8750f;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: f00.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4493n extends AbstractC8774n implements InterfaceC8750f {

    /* JADX INFO: renamed from: a */
    public final AbstractC8774n f22070a;

    /* JADX INFO: renamed from: b */
    public final int f22071b;

    public C4493n(C4501t c4501t) {
        this.f22071b = 0;
        this.f22070a = c4501t;
    }

    /* JADX INFO: renamed from: q */
    public static void m11910q(StringBuilder sb2, String str, String str2, String str3) {
        AbstractC0073a.m146B(sb2, "    ", str2, ":", str);
        AbstractC0073a.m146B(sb2, "    ", "    ", str3, str);
    }

    /* JADX INFO: renamed from: r */
    public static C4493n m11911r(AbstractC8808z abstractC8808z) {
        AbstractC11757i7.m21070a(abstractC8808z);
        AbstractC8774n abstractC8774nM18059E = abstractC8808z.m18059E();
        if (abstractC8774nM18059E == null || (abstractC8774nM18059E instanceof C4493n)) {
            return (C4493n) abstractC8774nM18059E;
        }
        if (abstractC8774nM18059E instanceof AbstractC8808z) {
            return new C4493n((AbstractC8808z) abstractC8774nM18059E);
        }
        throw new IllegalArgumentException("unknown object in factory: ".concat(abstractC8774nM18059E.getClass().getName()));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8746d1(2, 128, this.f22071b, this.f22070a);
    }

    public final String toString() {
        String str = AbstractC1071k.f4808a;
        StringBuilder sbM8500q = AbstractC2834b.m8500q("DistributionPointName: [", str);
        m11910q(sbM8500q, str, this.f22071b == 0 ? "fullName" : "nameRelativeToCRLIssuer", this.f22070a.toString());
        return AbstractC0073a.m167s(sbM8500q, "]", str);
    }

    public C4493n(AbstractC8808z abstractC8808z) {
        int i11 = abstractC8808z.f36750c;
        this.f22071b = i11;
        int i12 = abstractC8808z.f36749b;
        if (i12 == 128 && i11 == 0) {
            this.f22070a = new C4501t((AbstractC8801w) AbstractC8801w.f36739b.m2707Q0(abstractC8808z, false));
            return;
        }
        if (i12 == 128 && i11 == 1) {
            AbstractC11757i7.m21070a(abstractC8808z);
            C8735a c8735a = AbstractC8804x.f36744c;
            AbstractC8792t abstractC8792tM18058C = abstractC8808z.m18058C(false, c8735a);
            c8735a.m2700J0(abstractC8792tM18058C);
            this.f22070a = (AbstractC8804x) abstractC8792tM18058C;
            return;
        }
        throw new IllegalArgumentException("unknown tag: " + AbstractC11757i7.m21071b(i12, i11));
    }
}
