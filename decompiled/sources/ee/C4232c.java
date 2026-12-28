package ee;

import java.util.ArrayList;
import p004a3.C0080h;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: ee.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4232c extends AbstractC4228a {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f21381f;

    public /* synthetic */ C4232c(int i11) {
        this.f21381f = i11;
    }

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        String[] strArrM11729b;
        String[] strArr;
        switch (this.f21381f) {
            case 0:
                String strM11728a = AbstractC4254u.m11728a(c0080h);
                if (!strM11728a.startsWith("MECARD:") || (strArrM11729b = AbstractC4254u.m11729b("N:", strM11728a, ';', true)) == null) {
                    return null;
                }
                String strM19442h = strArrM11729b[0];
                int iIndexOf = strM19442h.indexOf(44);
                if (iIndexOf >= 0) {
                    strM19442h = AbstractC10177l0.m19442h(strM19442h.substring(iIndexOf + 1), " ", strM19442h.substring(0, iIndexOf));
                }
                String str = strArrM11729b[0];
                int iIndexOf2 = str.indexOf(44);
                C4250q c4250q = new C4250q();
                if (iIndexOf2 >= 0) {
                    String strSubstring = str.substring(0, iIndexOf2);
                    String strSubstring2 = str.substring(iIndexOf2 + 1);
                    c4250q.f21469a = strSubstring;
                    c4250q.f21470b = strSubstring2;
                } else {
                    c4250q.f21469a = str;
                }
                String[] strArrM11729b2 = AbstractC4254u.m11729b("SOUND:", strM11728a, ';', true);
                String str2 = strArrM11729b2 == null ? null : strArrM11729b2[0];
                String[] strArrM11729b3 = AbstractC4254u.m11729b("TEL:", strM11728a, ';', true);
                String[] strArrM11729b4 = AbstractC4254u.m11729b("TEL-AV:", strM11728a, ';', true);
                if (strArrM11729b3 == null) {
                    strArr = strArrM11729b4;
                } else if (strArrM11729b4 == null) {
                    strArr = strArrM11729b3;
                } else {
                    String[] strArr2 = new String[strArrM11729b3.length + strArrM11729b4.length];
                    System.arraycopy(strArrM11729b3, 0, strArr2, 0, strArrM11729b3.length);
                    System.arraycopy(strArrM11729b4, 0, strArr2, strArrM11729b3.length, strArrM11729b4.length);
                    strArr = strArr2;
                }
                String[] strArrM11729b5 = AbstractC4254u.m11729b("EMAIL:", strM11728a, ';', true);
                String[] strArrM11729b6 = AbstractC4254u.m11729b("NOTE:", strM11728a, ';', false);
                String str3 = strArrM11729b6 == null ? null : strArrM11729b6[0];
                String[] strArrM11729b7 = AbstractC4254u.m11729b("ADR:", strM11728a, ';', true);
                String[] strArrM11729b8 = AbstractC4254u.m11729b("BDAY:", strM11728a, ';', true);
                String str4 = strArrM11729b8 == null ? null : strArrM11729b8[0];
                String str5 = (str4 != null && 8 == str4.length() && AbstractC4254u.f21482b.matcher(str4).matches()) ? str4 : null;
                String[] strArrM11729b9 = AbstractC4254u.m11729b("URL:", strM11728a, ';', true);
                String[] strArrM11729b10 = AbstractC4254u.m11729b("ORG:", strM11728a, ';', true);
                return new C4234d(AbstractC4254u.m11731d(strM19442h), new C4250q[]{c4250q}, AbstractC4254u.m11731d(strM19442h), AbstractC4254u.m11729b("NICKNAME:", strM11728a, ';', true), str2, strArr, null, strArrM11729b5, null, null, str3, strArrM11729b7, null, strArrM11729b10 != null ? strArrM11729b10[0] : null, str5, null, null, strArrM11729b9, null, null, null);
            case 1:
                String strM11728a2 = AbstractC4254u.m11728a(c0080h);
                if (!strM11728a2.startsWith("BIZCARD:")) {
                    return null;
                }
                String[] strArrM11729b11 = AbstractC4254u.m11729b("N:", strM11728a2, ';', true);
                String strM19442h2 = strArrM11729b11 == null ? null : strArrM11729b11[0];
                String[] strArrM11729b12 = AbstractC4254u.m11729b("X:", strM11728a2, ';', true);
                String str6 = strArrM11729b12 == null ? null : strArrM11729b12[0];
                if (strM19442h2 == null) {
                    strM19442h2 = str6;
                } else if (str6 != null) {
                    strM19442h2 = AbstractC10177l0.m19442h(strM19442h2, " ", str6);
                }
                String[] strArrM11729b13 = AbstractC4254u.m11729b("T:", strM11728a2, ';', true);
                String str7 = strArrM11729b13 == null ? null : strArrM11729b13[0];
                String[] strArrM11729b14 = AbstractC4254u.m11729b("C:", strM11728a2, ';', true);
                String str8 = strArrM11729b14 == null ? null : strArrM11729b14[0];
                String[] strArrM11729b15 = AbstractC4254u.m11729b("A:", strM11728a2, ';', true);
                String[] strArrM11729b16 = AbstractC4254u.m11729b("B:", strM11728a2, ';', true);
                String str9 = strArrM11729b16 == null ? null : strArrM11729b16[0];
                String[] strArrM11729b17 = AbstractC4254u.m11729b("M:", strM11728a2, ';', true);
                String str10 = strArrM11729b17 == null ? null : strArrM11729b17[0];
                String[] strArrM11729b18 = AbstractC4254u.m11729b("F:", strM11728a2, ';', true);
                String str11 = strArrM11729b18 == null ? null : strArrM11729b18[0];
                String[] strArrM11729b19 = AbstractC4254u.m11729b("E:", strM11728a2, ';', true);
                String str12 = strArrM11729b19 == null ? null : strArrM11729b19[0];
                String[] strArrM11731d = AbstractC4254u.m11731d(strM19442h2);
                String[] strArrM11731d2 = AbstractC4254u.m11731d(strM19442h2);
                ArrayList arrayList = new ArrayList(3);
                if (str9 != null) {
                    arrayList.add(str9);
                }
                if (str10 != null) {
                    arrayList.add(str10);
                }
                if (str11 != null) {
                    arrayList.add(str11);
                }
                int size = arrayList.size();
                return new C4234d(strArrM11731d, null, strArrM11731d2, null, null, size != 0 ? (String[]) arrayList.toArray(new String[size]) : null, null, AbstractC4254u.m11731d(str12), null, null, null, strArrM11729b15, null, str8, null, null, str7, null, null, null, null);
            default:
                String str13 = (String) c0080h.f202b;
                if (!str13.startsWith("MEBKM:")) {
                    return null;
                }
                String[] strArrM11729b20 = AbstractC4254u.m11729b("TITLE:", str13, ';', true);
                String str14 = strArrM11729b20 == null ? null : strArrM11729b20[0];
                String[] strArrM11729b21 = AbstractC4254u.m11729b("URL:", str13, ';', true);
                if (strArrM11729b21 == null) {
                    return null;
                }
                String str15 = strArrM11729b21[0];
                if (C4258y.m11734h(str15)) {
                    return new C4257x(str15, str14);
                }
                return null;
        }
    }
}
