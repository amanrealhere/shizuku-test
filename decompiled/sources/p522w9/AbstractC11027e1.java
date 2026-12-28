package p522w9;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p003a2.AbstractC0015b1;
import p042c2.AbstractC1440j1;
import p081d2.AbstractC3763k0;
import p182h2.C5281h;
import p182h2.C5283j;
import p208i2.AbstractC5611h;
import p208i2.C5610g;
import p208i2.C5612i;
import p208i2.C5616m;
import p208i2.C5619p;
import p274l1.C6519d;
import p492v0.C10629d;
import p494v2.C10647h;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: w9.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11027e1 {
    /* JADX WARN: Type inference failed for: r3v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: a */
    public static final void m20366a(C5616m c5616m, int i11, C5281h c5281h) {
        C10629d c10629d = new C10629d(new C5616m[16]);
        List listM13131g = c5616m.m13131g(false, false);
        while (true) {
            c10629d.m19931d(c10629d.f42457c, listM13131g);
            while (c10629d.m19940m()) {
                C5616m c5616m2 = (C5616m) c10629d.m19942o(c10629d.f42457c - 1);
                boolean zM11098p = AbstractC3763k0.m11098p(c5616m2);
                C5612i c5612i = c5616m2.f25625d;
                LinkedHashMap linkedHashMap = c5612i.f25615a;
                if (zM11098p && !linkedHashMap.containsKey(C5619p.f25656i)) {
                    AbstractC1440j1 abstractC1440j1M13127c = c5616m2.m13127c();
                    if (abstractC1440j1M13127c == null) {
                        AbstractC12687ve.m22204c("Expected semantics node to have a coordinator.");
                        throw null;
                    }
                    C6519d c6519dM61e = AbstractC0015b1.m61e(abstractC1440j1M13127c);
                    int iRound = Math.round(c6519dM61e.f28598a);
                    int iRound2 = Math.round(c6519dM61e.f28599b);
                    int iRound3 = Math.round(c6519dM61e.f28600c);
                    int iRound4 = Math.round(c6519dM61e.f28601d);
                    C10647h c10647h = new C10647h(iRound, iRound2, iRound3, iRound4);
                    if (iRound < iRound3 && iRound2 < iRound4) {
                        Object obj = c5612i.f25615a.get(AbstractC5611h.f25593e);
                        if (obj == null) {
                            obj = null;
                        }
                        Function2 function2 = (Function2) obj;
                        Object obj2 = linkedHashMap.get(C5619p.f25663p);
                        C5610g c5610g = (C5610g) (obj2 != null ? obj2 : null);
                        if (function2 == null || c5610g == null || ((Number) c5610g.f25588b.invoke()).floatValue() <= 0.0f) {
                            listM13131g = c5616m2.m13131g(false, false);
                        } else {
                            int i12 = i11 + 1;
                            c5281h.invoke(new C5283j(c5616m2, i12, c10647h, abstractC1440j1M13127c));
                            m20366a(c5616m2, i12, c5281h);
                        }
                    }
                }
            }
            return;
        }
    }
}
