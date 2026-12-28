package p474u9;

import d00.C3685a;
import d00.C3687c;
import d00.C3688d;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: renamed from: u9.e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10107e7 {
    /* JADX INFO: renamed from: b */
    public static Hashtable m19349b(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo11566a(C3688d c3688d, C3688d c3688d2) {
        if (c3688d.f19788d.length == c3688d2.f19788d.length) {
            C3687c[] c3687cArrM10915s = c3688d.m10915s();
            C3687c[] c3687cArrM10915s2 = c3688d2.m10915s();
            C3685a c3685aM10911q = c3687cArrM10915s[0].m10911q();
            C3685a c3685aM10911q2 = c3687cArrM10915s2[0].m10911q();
            boolean z9 = (c3685aM10911q == null || c3685aM10911q2 == null) ? false : !c3685aM10911q.f19780a.m18033x(c3685aM10911q2.f19780a);
            for (int i11 = 0; i11 != c3687cArrM10915s.length; i11++) {
                C3687c c3687c = c3687cArrM10915s[i11];
                if (z9) {
                    for (int length = c3687cArrM10915s2.length - 1; length >= 0; length--) {
                        C3687c c3687c2 = c3687cArrM10915s2[length];
                        if (c3687c2 != null && AbstractC10118f7.m19361d(c3687c, c3687c2)) {
                            c3687cArrM10915s2[length] = null;
                        }
                    }
                } else {
                    for (int i12 = 0; i12 != c3687cArrM10915s2.length; i12++) {
                        C3687c c3687c3 = c3687cArrM10915s2[i12];
                        if (c3687c3 != null && AbstractC10118f7.m19361d(c3687c, c3687c3)) {
                            c3687cArrM10915s2[i12] = null;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo11567c(C3688d c3688d);
}
