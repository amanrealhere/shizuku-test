package p474u9;

import com.sec.spac.core.domain.model.Attestation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: u9.w6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10296w6 {
    /* JADX INFO: renamed from: a */
    public static String m19555a(String str, String str2, List list) {
        String strConcat = str2 != null ? " model=".concat(str2) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Attestation) it.next()).getModel());
        }
        List listM15753o0 = AbstractC7332o.m15753o0(AbstractC7332o.m15712B(arrayList));
        return str + ": count=" + list.size() + strConcat + " distinctModels=" + listM15753o0;
    }
}
