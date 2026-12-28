package lc;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import p392qc.C8562c;

/* JADX INFO: renamed from: lc.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6721t extends AbstractC6708h0 {
    @Override // lc.AbstractC6708h0
    /* JADX INFO: renamed from: k */
    public final void mo14832k() {
        if (mo14831c().size() > 65536) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Too many ", this instanceof C6723v ? "methods" : "fields", ": ");
            sbM8501r.append(mo14831c().size());
            sbM8501r.append("; max is 65536");
            throw new C8562c(null, sbM8501r.toString());
        }
        Iterator it = mo14831c().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            ((AbstractC6720s) it.next()).m14859g(i11);
            i11++;
        }
    }
}
