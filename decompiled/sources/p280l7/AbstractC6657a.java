package p280l7;

import cg.C1700b;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p187h7.C5339h;
import p187h7.C5341j;
import p187h7.C5342k;
import p187h7.C5344m;
import p187h7.C5349r;
import p187h7.C5351t;
import p187h7.C5356y;
import p474u9.AbstractC10319z;
import p522w9.AbstractC11103i1;
import p606z6.C13066y;

/* JADX INFO: renamed from: l7.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6657a {

    /* JADX INFO: renamed from: a */
    public static final String f29037a;

    static {
        String strM22548g = C13066y.m22548g("DiagnosticsWrkr");
        AbstractC6405j.m14277e(strM22548g, "tagWithPrefix(...)");
        f29037a = strM22548g;
    }

    /* JADX INFO: renamed from: a */
    public static final String m14743a(C5344m c5344m, C5356y c5356y, C5341j c5341j, List list) {
        StringBuilder sb2 = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5349r c5349r = (C5349r) it.next();
            C5342k c5342kM20407a = AbstractC11103i1.m20407a(c5349r);
            String workSpecId = c5349r.f24770a;
            C5339h c5339hM12819a = c5341j.m12819a(c5342kM20407a);
            Integer numValueOf = c5339hM12819a != null ? Integer.valueOf(c5339hM12819a.f24733c) : null;
            c5344m.getClass();
            AbstractC6405j.m14278f(workSpecId, "workSpecId");
            String strM15727O = AbstractC7332o.m15727O((List) AbstractC10319z.m19575c(c5344m.f24743a, true, false, new C1700b(workSpecId, 22)), ",", null, null, null, 62);
            c5356y.getClass();
            String strM15727O2 = AbstractC7332o.m15727O((List) AbstractC10319z.m19575c(c5356y.f24808a, true, false, new C5351t(workSpecId, 5)), ",", null, null, null, 62);
            StringBuilder sbM8501r = AbstractC2834b.m8501r("\n", workSpecId, "\t ");
            sbM8501r.append(c5349r.f24772c);
            sbM8501r.append("\t ");
            sbM8501r.append(numValueOf);
            sbM8501r.append("\t ");
            sbM8501r.append(c5349r.f24771b.name());
            sbM8501r.append("\t ");
            sbM8501r.append(strM15727O);
            sbM8501r.append("\t ");
            sbM8501r.append(strM15727O2);
            sbM8501r.append('\t');
            sb2.append(sbM8501r.toString());
        }
        return sb2.toString();
    }
}
