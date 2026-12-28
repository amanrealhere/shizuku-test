package p545x9;

import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p355os.C7984h;
import p355os.C7988l;
import p355os.C7990n;
import p355os.InterfaceC8001y;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: x9.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11654a0 {
    /* JADX INFO: renamed from: a */
    public static final void m20942a(C7990n c7990n, String str, int i11, int i12, int i13) {
        if (i12 == -1) {
            int iM20945d = m20945d(i11, i13, str);
            int iM20944c = m20944c(iM20945d, i13, str);
            if (iM20944c > iM20945d) {
                String strSubstring = str.substring(iM20945d, iM20944c);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                c7990n.mo2546I(strSubstring, C7339v.f30921a);
                return;
            }
            return;
        }
        int iM20945d2 = m20945d(i11, i12, str);
        int iM20944c2 = m20944c(iM20945d2, i12, str);
        if (iM20944c2 > iM20945d2) {
            String strSubstring2 = str.substring(iM20945d2, iM20944c2);
            AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int iM20945d3 = m20945d(i12 + 1, i13, str);
            String strSubstring3 = str.substring(iM20945d3, m20944c(iM20945d3, i13, str));
            AbstractC6405j.m14277e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            c7990n.m2697G0(strSubstring2, strSubstring3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8001y m20943b(String query) {
        int i11;
        AbstractC6405j.m14278f(query, "query");
        if (AbstractC12165o.m21676w(query) < 0) {
            InterfaceC8001y.f33927b.getClass();
            return C7984h.f33887c;
        }
        C7988l c7988l = InterfaceC8001y.f33927b;
        C7990n c7990n = new C7990n(1);
        int iM21676w = AbstractC12165o.m21676w(query);
        int i12 = 0;
        int i13 = -1;
        if (iM21676w >= 0) {
            int i14 = 0;
            i11 = 0;
            int i15 = -1;
            while (true) {
                if (i12 != 1000) {
                    char cCharAt = query.charAt(i14);
                    if (cCharAt == '&') {
                        m20942a(c7990n, query, i11, i15, i14);
                        i11 = i14 + 1;
                        i12++;
                        i15 = -1;
                    } else if (cCharAt == '=' && i15 == -1) {
                        i15 = i14;
                    }
                    if (i14 == iM21676w) {
                        i13 = i15;
                        break;
                    }
                    i14++;
                }
                return c7990n.m17053X0();
            }
        }
        i11 = 0;
        if (i12 != 1000) {
            m20942a(c7990n, query, i11, i13, query.length());
        }
        return c7990n.m17053X0();
    }

    /* JADX INFO: renamed from: c */
    public static final int m20944c(int i11, int i12, String str) {
        while (i12 > i11 && AbstractC12524md.m22042c(str.charAt(i12 - 1))) {
            i12--;
        }
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public static final int m20945d(int i11, int i12, String str) {
        while (i11 < i12 && AbstractC12524md.m22042c(str.charAt(i11))) {
            i11++;
        }
        return i11;
    }
}
