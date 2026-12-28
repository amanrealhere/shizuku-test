package p142f8;

import java.util.ArrayList;
import p031b8.C1079b;
import p031b8.C1080c;
import p031b8.C1081d;
import p031b8.InterfaceC1083f;
import p143f9.C4679l;
import p171g8.C5093c;
import p171g8.EnumC5091a;
import p188h8.AbstractC5364g;
import p214i8.C5662a;
import p474u9.AbstractC10218o8;
import p498v7.C10703i;
import p576y7.C12287l;

/* JADX INFO: renamed from: f8.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4634a {

    /* JADX INFO: renamed from: a */
    public static final C4679l f22794a = C4679l.m12128I("k", "x", "y");

    /* JADX INFO: renamed from: a */
    public static C1080c m12091a(C5093c c5093c, C10703i c10703i) {
        ArrayList arrayList = new ArrayList();
        if (c5093c.mo12565y() == EnumC5091a.BEGIN_ARRAY) {
            c5093c.mo12555a();
            while (c5093c.mo12560l()) {
                C5093c c5093c2 = c5093c;
                C10703i c10703i2 = c10703i;
                arrayList.add(new C12287l(c10703i2, AbstractC4657q.m12105b(c5093c2, c10703i2, AbstractC5364g.m12856c(), C4644f.f22812e, c5093c.mo12565y() == EnumC5091a.BEGIN_OBJECT, false)));
                c5093c = c5093c2;
                c10703i = c10703i2;
            }
            c5093c.mo12557e();
            AbstractC4658r.m12107b(arrayList);
        } else {
            arrayList.add(new C5662a(AbstractC4656p.m12101b(c5093c, AbstractC5364g.m12856c())));
        }
        return new C1080c(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1083f m12092b(C5093c c5093c, C10703i c10703i) {
        c5093c.mo12556d();
        C1080c c1080cM12091a = null;
        C1079b c1079bM19484b = null;
        boolean z9 = false;
        C1079b c1079bM19484b2 = null;
        while (c5093c.mo12565y() != EnumC5091a.END_OBJECT) {
            int iMo12551F = c5093c.mo12551F(f22794a);
            if (iMo12551F == 0) {
                c1080cM12091a = m12091a(c5093c, c10703i);
            } else if (iMo12551F != 1) {
                if (iMo12551F != 2) {
                    c5093c.mo12552J();
                    c5093c.mo12553L();
                } else if (c5093c.mo12565y() == EnumC5091a.STRING) {
                    c5093c.mo12553L();
                    z9 = true;
                } else {
                    c1079bM19484b = AbstractC10218o8.m19484b(c5093c, c10703i, true);
                }
            } else if (c5093c.mo12565y() == EnumC5091a.STRING) {
                c5093c.mo12553L();
                z9 = true;
            } else {
                c1079bM19484b2 = AbstractC10218o8.m19484b(c5093c, c10703i, true);
            }
        }
        c5093c.mo12558h();
        if (z9) {
            c10703i.m20026a("Lottie doesn't support expressions.");
        }
        return c1080cM12091a != null ? c1080cM12091a : new C1081d(c1079bM19484b2, c1079bM19484b);
    }
}
