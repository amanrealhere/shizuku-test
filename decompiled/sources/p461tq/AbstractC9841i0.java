package p461tq;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p566xx.AbstractC12165o;
import p566xx.C12163m;

/* JADX INFO: renamed from: tq.i0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9841i0 {

    /* JADX INFO: renamed from: a */
    public static final C12163m f40368a = new C12163m("^\\u2014 (.+) (.+)$");

    /* JADX INFO: renamed from: a */
    public static Pair m19059a(String noteUtf8) {
        AbstractC6405j.m14278f(noteUtf8, "noteUtf8");
        List listM21660O = AbstractC12165o.m21660O(AbstractC12165o.m21670Y(noteUtf8, '\r', '\n'), new char[]{'\n'});
        if (listM21660O.isEmpty()) {
            throw new C9839h0("empty note");
        }
        ArrayList arrayList = new ArrayList();
        for (int iM15778h = AbstractC7333p.m15778h(listM21660O); iM15778h >= 0; iM15778h--) {
            String strM21670Y = AbstractC12165o.m21670Y((String) listM21660O.get(iM15778h), '\r');
            if (strM21670Y.length() <= 0 || !f40368a.m21642d(strM21670Y)) {
                if (strM21670Y.length() != 0 || arrayList.isEmpty()) {
                    break;
                    break;
                }
                String str = AbstractC7332o.m15727O(listM21660O.subList(0, iM15778h), "\n", null, null, null, 62) + "\n";
                Collections.reverse(arrayList);
                return new Pair(str, arrayList);
            }
            arrayList.add(strM21670Y);
        }
        throw new C9839h0("no blank line before signature block (U+2014 lines)");
    }
}
