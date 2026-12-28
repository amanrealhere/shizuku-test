package p474u9;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12166p;

/* JADX INFO: renamed from: u9.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10133h0 {
    /* JADX INFO: renamed from: a */
    public static final boolean m19378a(String current, String str) {
        AbstractC6405j.m14278f(current, "current");
        if (current.equals(str)) {
            return true;
        }
        if (current.length() != 0) {
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i11 < current.length()) {
                char cCharAt = current.charAt(i11);
                int i14 = i13 + 1;
                if (i13 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i12++;
                    } else if (cCharAt == ')' && (i12 = i12 - 1) == 0 && i13 != current.length() - 1) {
                    }
                    i11++;
                    i13 = i14;
                }
            }
            if (i12 == 0) {
                String strSubstring = current.substring(1, current.length() - 1);
                AbstractC6405j.m14277e(strSubstring, "substring(...)");
                return AbstractC6405j.m14274b(AbstractC12165o.m21669X(strSubstring).toString(), str);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final String m19379b(Collection collection) {
        AbstractC6405j.m14278f(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return AbstractC12166p.m21681b(AbstractC7332o.m15727O(collection, ",\n", "\n", "\n", null, 56)) + "},";
    }

    /* JADX INFO: renamed from: c */
    public static final String m19380c(Collection collection) {
        return AbstractC12166p.m21681b(AbstractC7332o.m15727O(collection, ",", null, null, null, 62)) + AbstractC12166p.m21681b(" }");
    }

    /* JADX INFO: renamed from: d */
    public static final String m19381d(Collection collection) {
        return AbstractC12166p.m21681b(AbstractC7332o.m15727O(collection, ",", null, null, null, 62)) + AbstractC12166p.m21681b("},");
    }
}
