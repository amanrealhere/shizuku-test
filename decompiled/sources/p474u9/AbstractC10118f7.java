package p474u9;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1383r1;
import c50.AbstractC1559c;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import d00.C3685a;
import d00.C3687c;
import java.io.IOException;
import java.util.Hashtable;
import p410qz.AbstractC8792t;
import p410qz.C8752f1;
import p410qz.InterfaceC8753g;
import p410qz.InterfaceC8806y;

/* JADX INFO: renamed from: u9.f7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10118f7 {
    /* JADX INFO: renamed from: a */
    public static void m19358a(StringBuilder sb2, C3687c c3687c, Hashtable hashtable) {
        boolean z9 = true;
        if (c3687c.f19783a.f36745a.length <= 1) {
            C3685a c3685aM10911q = c3687c.m10911q();
            if (c3685aM10911q != null) {
                m19359b(sb2, c3685aM10911q, hashtable);
                return;
            }
            return;
        }
        C3685a[] c3685aArrM10912s = c3687c.m10912s();
        for (int i11 = 0; i11 != c3685aArrM10912s.length; i11++) {
            if (z9) {
                z9 = false;
            } else {
                sb2.append('+');
            }
            m19359b(sb2, c3685aArrM10912s[i11], hashtable);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m19359b(StringBuilder sb2, C3685a c3685a, Hashtable hashtable) {
        String strM18019E = (String) hashtable.get(c3685a.f19780a);
        if (strM18019E == null) {
            strM18019E = c3685a.f19780a.m18019E();
        }
        sb2.append(strM18019E);
        sb2.append('=');
        sb2.append(m19362e(c3685a.f19781b));
    }

    /* JADX INFO: renamed from: c */
    public static String m19360c(InterfaceC8753g interfaceC8753g) {
        String strM19362e = m19362e(interfaceC8753g);
        if (strM19362e.length() > 0 && strM19362e.charAt(0) == '#') {
            try {
                InterfaceC8753g interfaceC8753gM18030y = AbstractC8792t.m18030y(AbstractC1559c.m3437b(strM19362e.length() - 1, strM19362e));
                if (interfaceC8753gM18030y instanceof InterfaceC8806y) {
                    strM19362e = ((InterfaceC8806y) interfaceC8753gM18030y).mo10909h();
                }
            } catch (IOException e2) {
                throw AbstractC1064d.m2614B(e2, "unknown encoding in name");
            }
        }
        String strM2677e = AbstractC1071k.m2677e(strM19362e);
        int length = strM2677e.length();
        if (length < 2) {
            return strM2677e;
        }
        int i11 = length - 1;
        int i12 = 0;
        while (i12 < i11 && strM2677e.charAt(i12) == '\\' && strM2677e.charAt(i12 + 1) == ' ') {
            i12 += 2;
        }
        int i13 = i12 + 1;
        int i14 = i11;
        while (i14 > i13 && strM2677e.charAt(i14 - 1) == '\\' && strM2677e.charAt(i14) == ' ') {
            i14 -= 2;
        }
        if (i12 > 0 || i14 < i11) {
            strM2677e = strM2677e.substring(i12, i14 + 1);
        }
        if (strM2677e.indexOf("  ") < 0) {
            return strM2677e;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = strM2677e.charAt(0);
        sb2.append(cCharAt);
        for (int i15 = 1; i15 < strM2677e.length(); i15++) {
            char cCharAt2 = strM2677e.charAt(i15);
            if (cCharAt != ' ' || cCharAt2 != ' ') {
                sb2.append(cCharAt2);
                cCharAt = cCharAt2;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m19361d(C3687c c3687c, C3687c c3687c2) {
        if (c3687c.f19783a.f36745a.length != c3687c2.f19783a.f36745a.length) {
            return false;
        }
        C3685a[] c3685aArrM10912s = c3687c.m10912s();
        C3685a[] c3685aArrM10912s2 = c3687c2.m10912s();
        if (c3685aArrM10912s.length != c3685aArrM10912s2.length) {
            return false;
        }
        for (int i11 = 0; i11 != c3685aArrM10912s.length; i11++) {
            C3685a c3685a = c3685aArrM10912s[i11];
            C3685a c3685a2 = c3685aArrM10912s2[i11];
            if (c3685a != c3685a2 && (c3685a == null || c3685a2 == null || !c3685a.f19780a.m18033x(c3685a2.f19780a) || !m19360c(c3685a.f19781b).equals(m19360c(c3685a2.f19781b)))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2  */
    /* JADX INFO: renamed from: e */
    public static String m19362e(InterfaceC8753g interfaceC8753g) {
        boolean z9;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (!(interfaceC8753g instanceof InterfaceC8806y) || (interfaceC8753g instanceof C8752f1)) {
            try {
                sb2.append('#');
                byte[] bArrM18007m = interfaceC8753g.mo2505f().m18007m("DER");
                C1383r1 c1383r1 = AbstractC1559c.f6369a;
                sb2.append(AbstractC1559c.m3440e(0, bArrM18007m.length, bArrM18007m));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String strMo10909h = ((InterfaceC8806y) interfaceC8753g).mo10909h();
            if (strMo10909h.length() > 0 && strMo10909h.charAt(0) == '#') {
                sb2.append('\\');
            }
            sb2.append(strMo10909h);
        }
        int length = sb2.length();
        if (length >= 2 && sb2.charAt(0) == '\\') {
            z9 = sb2.charAt(1) == '#';
        }
        int i12 = 0;
        while (i12 < length && sb2.charAt(i12) == ' ') {
            i12++;
        }
        int i13 = length - 1;
        while (i13 >= 0 && sb2.charAt(i13) == ' ') {
            i13--;
        }
        StringBuilder sb3 = new StringBuilder(length + 16);
        if (z9) {
            sb3.append("\\#");
            i11 = 2;
        }
        while (i11 < length) {
            char cCharAt = sb2.charAt(i11);
            if (cCharAt != ' ') {
                if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                    switch (cCharAt) {
                        case ';':
                        case '<':
                        case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                            sb3.append('\\');
                            break;
                    }
                } else {
                    sb3.append('\\');
                }
            } else if ((!z9 && i11 < i12) || i11 > i13) {
                sb3.append('\\');
            }
            sb3.append(cCharAt);
            i11++;
        }
        return sb3.toString();
    }
}
