package p474u9;

import kotlin.jvm.internal.AbstractC6405j;
import p200hv.C5478g;
import p200hv.C5479h;
import p489uw.C10473f;
import p545x9.AbstractC11723f9;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: u9.y7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10317y7 {
    /* JADX INFO: renamed from: a */
    public static C10473f m19572a(C10473f c10473f, String str, String str2, int i11) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z9 = (i11 & 4) != 0;
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        if (!c10473f.f41893b) {
            String strM19777c = c10473f.m19777c();
            if (AbstractC12172v.m21694o(strM19777c, str, false) && strM19777c.length() != str.length() && ('a' > (cCharAt = strM19777c.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return C10473f.m19773e(str2.concat(AbstractC12165o.m21655J(strM19777c, str)));
                }
                if (!z9) {
                    return c10473f;
                }
                String strM21655J = AbstractC12165o.m21655J(strM19777c, str);
                if (strM21655J.length() != 0 && AbstractC11723f9.m21016b(0, strM21655J)) {
                    if (strM21655J.length() != 1 && AbstractC11723f9.m21016b(1, strM21655J)) {
                        C5478g it = new C5479h(0, strM21655J.length() - 1, 1).iterator();
                        do {
                            if (!it.f25227c) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (AbstractC11723f9.m21016b(((Number) next).intValue(), strM21655J));
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            String strSubstring = strM21655J.substring(0, iIntValue);
                            AbstractC6405j.m14277e(strSubstring, "substring(...)");
                            String strM21017c = AbstractC11723f9.m21017c(strSubstring);
                            String strSubstring2 = strM21655J.substring(iIntValue);
                            AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                            strM21655J = strM21017c.concat(strSubstring2);
                        } else {
                            strM21655J = AbstractC11723f9.m21017c(strM21655J);
                        }
                    } else if (strM21655J.length() != 0 && 'A' <= (cCharAt2 = strM21655J.charAt(0)) && cCharAt2 < '[') {
                        char lowerCase = Character.toLowerCase(cCharAt2);
                        String strSubstring3 = strM21655J.substring(1);
                        AbstractC6405j.m14277e(strSubstring3, "substring(...)");
                        strM21655J = lowerCase + strSubstring3;
                    }
                }
                if (C10473f.m19774f(strM21655J)) {
                    return C10473f.m19773e(strM21655J);
                }
            }
        }
        return null;
    }
}
