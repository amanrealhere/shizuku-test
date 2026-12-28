package p578y9;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10470c;
import p489uw.C10471d;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: y9.w1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12692w1 {
    /* JADX INFO: renamed from: a */
    public static final C10470c m22208a(C10470c c10470c, C10470c prefix) {
        AbstractC6405j.m14278f(c10470c, "<this>");
        C10471d c10471d = c10470c.f41884a;
        AbstractC6405j.m14278f(prefix, "prefix");
        C10471d c10471d2 = prefix.f41884a;
        if (!c10470c.equals(prefix) && !c10471d2.m19765c()) {
            String str = c10471d.f41887a;
            String str2 = c10471d2.f41887a;
            if (!AbstractC12172v.m21694o(str, str2, false) || str.charAt(str2.length()) != '.') {
                return c10470c;
            }
        }
        if (c10471d2.m19765c()) {
            return c10470c;
        }
        if (c10470c.equals(prefix)) {
            return C10470c.f41883c;
        }
        String strSubstring = c10471d.f41887a.substring(c10471d2.f41887a.length() + 1);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return new C10470c(strSubstring);
    }
}
