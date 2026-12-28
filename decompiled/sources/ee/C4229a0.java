package ee;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p004a3.C0080h;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: ee.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4229a0 extends AbstractC4254u {

    /* JADX INFO: renamed from: f */
    public static final Pattern f21358f = Pattern.compile("BEGIN:VCARD", 2);

    /* JADX INFO: renamed from: g */
    public static final Pattern f21359g = Pattern.compile("\\d{4}[-|.]?\\d{2}[-|.]?\\d{2}");

    /* JADX INFO: renamed from: h */
    public static final Pattern f21360h = Pattern.compile("-+\\d{1,2}-?\\d{1,2}");

    /* JADX INFO: renamed from: i */
    public static final Pattern f21361i = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}T\\d{2}:\\d{2}:\\d{2}.\\d{3}Z");

    /* JADX INFO: renamed from: j */
    public static final Pattern f21362j = Pattern.compile("\r\n[ \t]");

    /* JADX INFO: renamed from: k */
    public static final Pattern f21363k = Pattern.compile("\\\\[nN]");

    /* JADX INFO: renamed from: l */
    public static final Pattern f21364l = Pattern.compile("\\\\([,;\\\\])");

    /* JADX INFO: renamed from: m */
    public static final Pattern f21365m = Pattern.compile("=");

    /* JADX INFO: renamed from: n */
    public static final Pattern f21366n = Pattern.compile(";");

    /* JADX INFO: renamed from: o */
    public static final Pattern f21367o = Pattern.compile("(?<!\\\\);+");

    /* JADX INFO: renamed from: p */
    public static final Pattern f21368p = Pattern.compile("(?<!\\\\);+?");

    /* JADX INFO: renamed from: q */
    public static final Pattern f21369q = Pattern.compile(",");

    /* JADX INFO: renamed from: r */
    public static final Pattern f21370r = Pattern.compile("[;,]");

    /* JADX INFO: renamed from: s */
    public static final Pattern f21371s = Pattern.compile("(?<=X-CUSTOM\\()(.*?)(?=\\))");

    /* JADX INFO: renamed from: t */
    public static final Pattern f21372t = Pattern.compile("(?<=X-)(.*?)(?=$)");

    static {
        Pattern.compile("(?<=\")(.*?)(?=\")");
    }

    /* JADX INFO: renamed from: h */
    public static String m11706h(String str) {
        String[] strArrSplit = f21369q.split(str);
        String str2 = null;
        boolean z9 = false;
        for (String str3 : strArrSplit) {
            String[] strArrSplit2 = f21365m.split(str3, 2);
            if (strArrSplit2.length > 1) {
                String str4 = strArrSplit2[0];
                String str5 = strArrSplit2[1];
                if ("ENCODING".equalsIgnoreCase(str4) && "QUOTED-PRINTABLE".equalsIgnoreCase(str5)) {
                    z9 = true;
                } else if ("CHARSET".equalsIgnoreCase(str4)) {
                    str2 = str5;
                } else {
                    "VALUE".equalsIgnoreCase(str4);
                }
            }
        }
        return (!z9 || strArrSplit[strArrSplit.length - 1] == null) ? str : m11707i(strArrSplit[strArrSplit.length - 1], str2);
    }

    /* JADX INFO: renamed from: i */
    public static String m11707i(String str, String str2) {
        char cCharAt;
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 != '\n' && cCharAt2 != '\r') {
                if (cCharAt2 != '=') {
                    m11713o(byteArrayOutputStream, str2, sb2);
                    sb2.append(cCharAt2);
                } else if (i11 < length - 2 && (cCharAt = str.charAt(i11 + 1)) != '\r' && cCharAt != '\n') {
                    i11 += 2;
                    char cCharAt3 = str.charAt(i11);
                    int iM11732f = AbstractC4254u.m11732f(cCharAt);
                    int iM11732f2 = AbstractC4254u.m11732f(cCharAt3);
                    if (iM11732f >= 0 && iM11732f2 >= 0) {
                        byteArrayOutputStream.write((iM11732f << 4) + iM11732f2);
                    }
                }
            }
            i11++;
        }
        m11713o(byteArrayOutputStream, str2, sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public static boolean m11708j(CharSequence charSequence) {
        return charSequence == null || f21359g.matcher(charSequence).matches() || f21360h.matcher(charSequence).matches() || f21361i.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: k */
    public static List m11709k(String str, String str2, boolean z9, boolean z11) {
        ArrayList arrayListM11711m = m11711m(str, str2, z9, z11);
        if (arrayListM11711m == null || arrayListM11711m.isEmpty()) {
            return null;
        }
        return (List) arrayListM11711m.get(0);
    }

    /* JADX INFO: renamed from: l */
    public static ArrayList m11710l(String str, String str2) {
        int i11;
        int i12;
        String str3;
        int iIndexOf;
        String strM11706h;
        int i13 = 1;
        ArrayList arrayList = new ArrayList(1);
        int length = str2.length();
        int i14 = 0;
        int i15 = 0;
        while (i15 < length) {
            int i16 = 2;
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) str) + "(?:;([^:]*))?:", 2).matcher(str2);
            if (i15 > 0) {
                i15--;
            }
            if (!matcher.find(i15)) {
                return arrayList;
            }
            int iEnd = matcher.end(i14);
            String strGroup = matcher.group(i13);
            C4236e c4236e = new C4236e();
            if ("X-SAMSUNGADR".equals(str)) {
                Matcher matcher2 = Pattern.compile("(?:^|\n)ADR(?:;([^:]*))?:", 2).matcher(str2);
                if (matcher2.find(iEnd)) {
                    strGroup = matcher2.group(i13);
                }
            }
            if (strGroup != null) {
                String[] strArrSplit = f21366n.split(strGroup);
                if (strArrSplit != null && strArrSplit.length > 0 && (strM11706h = strArrSplit[i14]) != null) {
                    int iIndexOf2 = strM11706h.indexOf(61);
                    if (iIndexOf2 >= 0) {
                        strM11706h = "TYPE".equalsIgnoreCase(strM11706h.substring(i14, iIndexOf2)) ? strM11706h.substring(iIndexOf2 + 1) : null;
                    }
                    if (strM11706h != null) {
                        Matcher matcher3 = f21371s.matcher(strM11706h);
                        Matcher matcher4 = f21372t.matcher(strM11706h);
                        if (matcher3.find()) {
                            strM11706h = m11706h(matcher3.group());
                        } else if (matcher4.find()) {
                            strM11706h = m11706h(matcher4.group());
                        }
                    }
                    c4236e.f21411a = strM11706h;
                }
                int length2 = strArrSplit.length;
                int i17 = i14;
                i12 = i17;
                str3 = null;
                while (true) {
                    i11 = i14;
                    if (i17 < length2) {
                        String[] strArrSplit2 = f21365m.split(strArrSplit[i17], i16);
                        if (strArrSplit2.length > i13) {
                            String str4 = strArrSplit2[i11];
                            String str5 = strArrSplit2[i13];
                            if ("ENCODING".equalsIgnoreCase(str4) && "QUOTED-PRINTABLE".equalsIgnoreCase(str5)) {
                                i12 = i13;
                            } else if ("CHARSET".equalsIgnoreCase(str4)) {
                                str3 = str5;
                            } else {
                                "VALUE".equalsIgnoreCase(str4);
                            }
                        }
                        i17++;
                        i14 = i11;
                        i16 = 2;
                    }
                }
            } else {
                i11 = i14;
                i12 = i11;
                str3 = null;
            }
            int i18 = iEnd;
            while (true) {
                iIndexOf = str2.indexOf(10, i18);
                if (iIndexOf >= 0) {
                    if (iIndexOf < str2.length() - i13) {
                        int i19 = iIndexOf + 1;
                        if (str2.charAt(i19) == ' ' || str2.charAt(i19) == '\t') {
                            i18 = iIndexOf + 2;
                        }
                    }
                    if (i12 == 0 || ((iIndexOf < i13 || str2.charAt(iIndexOf - 1) != '=') && (iIndexOf < 2 || str2.charAt(iIndexOf - 2) != '='))) {
                    }
                    i18 = iIndexOf + 1;
                }
            }
            if (iIndexOf < 0) {
                i15 = length;
            } else {
                if (iIndexOf > iEnd) {
                    if (iIndexOf >= i13 && str2.charAt(iIndexOf - 1) == '\r') {
                        iIndexOf--;
                    }
                    String strTrim = str2.substring(iEnd, iIndexOf).trim();
                    if (i12 != 0) {
                        strTrim = m11707i(strTrim, str3);
                    }
                    Matcher matcher5 = f21368p.matcher(strTrim);
                    int i21 = i11;
                    int i22 = i21;
                    while (true) {
                        boolean zFind = matcher5.find();
                        Pattern pattern = f21364l;
                        Pattern pattern2 = f21363k;
                        Pattern pattern3 = f21362j;
                        if (zFind) {
                            int iStart = matcher5.start();
                            String strReplaceAll = iStart - i21 <= 0 ? null : pattern.matcher(pattern2.matcher(pattern3.matcher(strTrim.substring(i21, iStart)).replaceAll("")).replaceAll("\n")).replaceAll("$1");
                            switch (i22) {
                                case 0:
                                    c4236e.f21412b = strReplaceAll;
                                    break;
                                case 1:
                                    c4236e.f21413c = strReplaceAll;
                                    break;
                                case 2:
                                    c4236e.f21414d = strReplaceAll;
                                    break;
                                case 3:
                                    c4236e.f21415e = strReplaceAll;
                                    break;
                                case 4:
                                    c4236e.f21416f = strReplaceAll;
                                    break;
                                case 5:
                                    c4236e.f21417g = strReplaceAll;
                                    break;
                                case 6:
                                    c4236e.f21418h = strReplaceAll;
                                    break;
                            }
                            i21 = iStart + 1;
                            i22++;
                        } else {
                            String strReplaceAll2 = strTrim.length() - i21 == 0 ? null : pattern.matcher(pattern2.matcher(pattern3.matcher(strTrim.substring(i21, strTrim.length())).replaceAll("")).replaceAll("\n")).replaceAll("$1");
                            if (strReplaceAll2 != null) {
                                switch (i22) {
                                    case 0:
                                        c4236e.f21412b = strReplaceAll2;
                                        break;
                                    case 1:
                                        c4236e.f21413c = strReplaceAll2;
                                        break;
                                    case 2:
                                        c4236e.f21414d = strReplaceAll2;
                                        break;
                                    case 3:
                                        c4236e.f21415e = strReplaceAll2;
                                        break;
                                    case 4:
                                        c4236e.f21416f = strReplaceAll2;
                                        break;
                                    case 5:
                                        c4236e.f21417g = strReplaceAll2;
                                        break;
                                    case 6:
                                        c4236e.f21418h = strReplaceAll2;
                                        break;
                                }
                            }
                            if (c4236e.f21411a != null || c4236e.f21412b != null || c4236e.f21413c != null || c4236e.f21414d != null || c4236e.f21415e != null || c4236e.f21416f != null || c4236e.f21417g != null || c4236e.f21418h != null) {
                                arrayList.add(c4236e);
                            }
                        }
                    }
                }
                i15 = iIndexOf + 1;
            }
            i14 = i11;
            i13 = 1;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static ArrayList m11711m(String str, String str2, boolean z9, boolean z11) {
        int i11;
        int i12;
        ArrayList arrayList;
        String str3;
        String str4;
        int iIndexOf;
        int i13;
        int i14;
        String strReplaceAll;
        int length = str2.length();
        int i15 = 0;
        int i16 = 0;
        ArrayList arrayList2 = null;
        while (i16 < length) {
            int i17 = 2;
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) str) + "(?:;([^:]*))?:", 2).matcher(str2);
            if (i16 > 0) {
                i16--;
            }
            if (!matcher.find(i16)) {
                break;
            }
            int iEnd = matcher.end(i15);
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                String[] strArrSplit = f21366n.split(strGroup);
                int length2 = strArrSplit.length;
                int i18 = i15;
                i12 = i18;
                arrayList = null;
                str3 = null;
                str4 = null;
                while (i18 < length2) {
                    String str5 = strArrSplit[i18];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(str5);
                    int i19 = i15;
                    String[] strArrSplit2 = f21365m.split(str5, i17);
                    if (strArrSplit2.length > 1) {
                        String str6 = strArrSplit2[i19];
                        String str7 = strArrSplit2[1];
                        if ("ENCODING".equalsIgnoreCase(str6) && "QUOTED-PRINTABLE".equalsIgnoreCase(str7)) {
                            i12 = 1;
                        } else if ("CHARSET".equalsIgnoreCase(str6)) {
                            str3 = str7;
                        } else if ("VALUE".equalsIgnoreCase(str6)) {
                            str4 = str7;
                        }
                    }
                    i18++;
                    i15 = i19;
                    i17 = 2;
                }
                i11 = i15;
            } else {
                i11 = i15;
                i12 = i11;
                arrayList = null;
                str3 = null;
                str4 = null;
            }
            int i21 = iEnd;
            while (true) {
                iIndexOf = str2.indexOf(10, i21);
                if (iIndexOf < 0) {
                    break;
                }
                if (iIndexOf < str2.length() - 1) {
                    int i22 = iIndexOf + 1;
                    if (str2.charAt(i22) == ' ' || str2.charAt(i22) == '\t') {
                        i21 = iIndexOf + 2;
                    }
                }
                if (i12 == 0 || ((iIndexOf < 1 || str2.charAt(iIndexOf - 1) != '=') && (iIndexOf < 2 || str2.charAt(iIndexOf - 2) != '='))) {
                    break;
                }
                i21 = iIndexOf + 1;
            }
            if (iIndexOf < 0) {
                i14 = length;
                i13 = i11;
            } else {
                if (iIndexOf <= iEnd) {
                    i13 = i11;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                    }
                    if (iIndexOf >= 1 && str2.charAt(iIndexOf - 1) == '\r') {
                        iIndexOf--;
                    }
                    String strSubstring = str2.substring(iEnd, iIndexOf);
                    if (z9) {
                        strSubstring = strSubstring.trim();
                    }
                    Pattern pattern = f21367o;
                    if (i12 != 0) {
                        strReplaceAll = m11707i(strSubstring, str3);
                        if (z11) {
                            strReplaceAll = pattern.matcher(strReplaceAll).replaceAll("\n").trim();
                        }
                    } else {
                        if (z11) {
                            strSubstring = pattern.matcher(strSubstring).replaceAll("\n").trim();
                        }
                        strReplaceAll = f21364l.matcher(f21363k.matcher(f21362j.matcher(strSubstring).replaceAll("")).replaceAll("\n")).replaceAll("$1");
                    }
                    if ("uri".equals(str4)) {
                        try {
                            strReplaceAll = URI.create(strReplaceAll).getSchemeSpecificPart();
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    if (arrayList == null) {
                        ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(strReplaceAll);
                        arrayList2.add(arrayList3);
                        i13 = i11;
                    } else {
                        i13 = i11;
                        arrayList.add(i13, strReplaceAll);
                        arrayList2.add(arrayList);
                    }
                }
                i14 = iIndexOf + 1;
            }
            i15 = i13;
            i16 = i14;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    public static void m11712n(StringBuilder sb2, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append(' ');
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: o */
    public static void m11713o(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb2) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb2.append(str2);
        }
    }

    /* JADX INFO: renamed from: p */
    public static String[] m11714p(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            String str = (String) list.get(0);
            if (str != null && !str.isEmpty()) {
                String strM11706h = null;
                for (int i11 = 1; i11 < list.size(); i11++) {
                    String strSubstring = (String) list.get(i11);
                    int iIndexOf = strSubstring.indexOf(61);
                    if (iIndexOf >= 0) {
                        strSubstring = "TYPE".equalsIgnoreCase(strSubstring.substring(0, iIndexOf)) ? strSubstring.substring(iIndexOf + 1) : null;
                    }
                    if (strSubstring != null) {
                        Matcher matcher = f21371s.matcher(strSubstring);
                        Matcher matcher2 = f21372t.matcher(strSubstring);
                        if (matcher.find()) {
                            strM11706h = m11706h(matcher.group());
                            break;
                        }
                        if (matcher2.find()) {
                            strM11706h = m11706h(matcher2.group());
                            break;
                        }
                        if (!strSubstring.equals("PREF") && !strSubstring.equals("pref")) {
                            strM11706h = (strM11706h == null || strM11706h.length() == 0) ? strSubstring : AbstractC10177l0.m19442h(strM11706h, "_", strSubstring);
                        }
                    }
                }
                arrayList2.add(strM11706h);
            }
        }
        return (String[]) arrayList2.toArray(AbstractC4254u.f21485e);
    }

    /* JADX INFO: renamed from: q */
    public static String m11715q(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    /* JADX INFO: renamed from: r */
    public static String[] m11716r(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) ((List) it.next()).get(0);
            if (str != null && !str.isEmpty()) {
                arrayList2.add(str);
            }
        }
        return (String[]) arrayList2.toArray(AbstractC4254u.f21485e);
    }

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        Pattern pattern;
        String str;
        String str2;
        Pattern pattern2;
        Pattern pattern3;
        Pattern pattern4;
        Pattern pattern5;
        ArrayList<C4250q> arrayList;
        Pattern pattern6;
        String str3;
        ArrayList arrayList2;
        Pattern pattern7;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i11;
        C4238f c4238f;
        String[] strArr;
        int i12;
        C4236e[] c4236eArr;
        String strM11706h;
        Iterator it;
        Pattern pattern8;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z9;
        int iIndexOf;
        String str8;
        String str9;
        String str10;
        Pattern pattern9;
        Pattern pattern10;
        int i13;
        Pattern pattern11;
        String str11;
        String strReplaceAll;
        Pattern pattern12;
        char c11;
        String str12;
        boolean z11;
        int iIndexOf2;
        int i14;
        String str13;
        String strReplaceAll2;
        C4250q c4250q;
        char c12;
        String strM11728a = AbstractC4254u.m11728a(c0080h);
        Matcher matcher = f21358f.matcher(strM11728a);
        if (!matcher.find() || matcher.start() != 0) {
            return null;
        }
        int length = strM11728a.length();
        int i15 = 0;
        ArrayList arrayList6 = null;
        while (true) {
            pattern = f21368p;
            str = "VALUE";
            str2 = "CHARSET";
            pattern2 = f21365m;
            pattern3 = f21362j;
            pattern4 = f21363k;
            pattern5 = f21364l;
            arrayList = arrayList6;
            pattern6 = f21366n;
            str3 = "$1";
            if (i15 >= length) {
                break;
            }
            int i16 = length;
            Matcher matcher2 = Pattern.compile("(?:^|\n)N(?:;([^:]*))?:", 2).matcher(strM11728a);
            if (i15 > 0) {
                i15--;
            }
            if (!matcher2.find(i15)) {
                break;
            }
            int iEnd = matcher2.end(0);
            String strGroup = matcher2.group(1);
            C4250q c4250q2 = new C4250q();
            if (strGroup != null) {
                String[] strArrSplit = pattern6.split(strGroup);
                int length2 = strArrSplit.length;
                ArrayList arrayList7 = null;
                String str14 = null;
                int i17 = 0;
                z11 = false;
                while (i17 < length2) {
                    int i18 = i17;
                    String str15 = strArrSplit[i18];
                    ArrayList arrayList8 = arrayList7 == null ? new ArrayList(1) : arrayList7;
                    arrayList8.add(str15);
                    String[] strArrSplit2 = pattern2.split(str15, 2);
                    if (strArrSplit2.length > 1) {
                        String str16 = strArrSplit2[0];
                        String str17 = strArrSplit2[1];
                        if ("ENCODING".equalsIgnoreCase(str16) && "QUOTED-PRINTABLE".equalsIgnoreCase(str17)) {
                            z11 = true;
                        } else if ("CHARSET".equalsIgnoreCase(str16)) {
                            str14 = str17;
                        } else {
                            "VALUE".equalsIgnoreCase(str16);
                        }
                    }
                    i17 = i18 + 1;
                    arrayList7 = arrayList8;
                    length2 = length2;
                    c4250q2 = c4250q2;
                }
                str12 = str14;
            } else {
                str12 = null;
                z11 = false;
            }
            C4250q c4250q3 = c4250q2;
            int i19 = iEnd;
            while (true) {
                iIndexOf2 = strM11728a.indexOf(10, i19);
                if (iIndexOf2 < 0) {
                    break;
                }
                if (iIndexOf2 < strM11728a.length() - 1) {
                    int i21 = iIndexOf2 + 1;
                    if (strM11728a.charAt(i21) == ' ' || strM11728a.charAt(i21) == '\t') {
                        i19 = iIndexOf2 + 2;
                    }
                }
                if (!z11) {
                    break;
                }
                if (iIndexOf2 >= 1) {
                    c12 = '=';
                    if (strM11728a.charAt(iIndexOf2 - 1) != '=') {
                    }
                    i19 = iIndexOf2 + 1;
                } else {
                    c12 = '=';
                }
                if (iIndexOf2 < 2 || strM11728a.charAt(iIndexOf2 - 2) != c12) {
                    break;
                }
                i19 = iIndexOf2 + 1;
            }
            if (iIndexOf2 < 0) {
                arrayList6 = arrayList;
                i15 = i16;
            } else if (iIndexOf2 > iEnd) {
                if (arrayList == null) {
                    i14 = 1;
                    arrayList6 = new ArrayList(1);
                } else {
                    i14 = 1;
                    arrayList6 = arrayList;
                }
                if (iIndexOf2 >= i14 && strM11728a.charAt(iIndexOf2 - 1) == '\r') {
                    iIndexOf2--;
                }
                String strTrim = strM11728a.substring(iEnd, iIndexOf2).trim();
                if (z11) {
                    strTrim = m11707i(strTrim, str12);
                }
                Matcher matcher3 = pattern.matcher(strTrim);
                int i22 = 0;
                int i23 = 0;
                while (matcher3.find()) {
                    int iStart = matcher3.start();
                    if (iStart - i22 <= 0) {
                        strReplaceAll2 = null;
                        str13 = str3;
                    } else {
                        str13 = str3;
                        strReplaceAll2 = pattern5.matcher(pattern4.matcher(pattern3.matcher(strTrim.substring(i22, iStart)).replaceAll("")).replaceAll("\n")).replaceAll(str13);
                    }
                    if (i23 == 0) {
                        c4250q = c4250q3;
                        c4250q.f21469a = strReplaceAll2;
                    } else if (i23 == 1) {
                        c4250q = c4250q3;
                        c4250q.f21470b = strReplaceAll2;
                    } else if (i23 == 2) {
                        c4250q = c4250q3;
                        c4250q.f21471c = strReplaceAll2;
                    } else if (i23 == 3) {
                        c4250q = c4250q3;
                        c4250q.f21472d = strReplaceAll2;
                    } else if (i23 != 4) {
                        c4250q = c4250q3;
                    } else {
                        c4250q = c4250q3;
                        c4250q.f21473e = strReplaceAll2;
                    }
                    i22 = iStart + 1;
                    i23++;
                    str3 = str13;
                    c4250q3 = c4250q;
                }
                C4250q c4250q4 = c4250q3;
                String strReplaceAll3 = strTrim.length() - i22 == 0 ? null : pattern5.matcher(pattern4.matcher(pattern3.matcher(strTrim.substring(i22, strTrim.length())).replaceAll("")).replaceAll("\n")).replaceAll(str3);
                if (strReplaceAll3 != null) {
                    if (i23 == 0) {
                        c4250q4.f21469a = strReplaceAll3;
                    } else if (i23 == 1) {
                        c4250q4.f21470b = strReplaceAll3;
                    } else if (i23 == 2) {
                        c4250q4.f21471c = strReplaceAll3;
                    } else if (i23 == 3) {
                        c4250q4.f21472d = strReplaceAll3;
                    } else if (i23 == 4) {
                        c4250q4.f21473e = strReplaceAll3;
                    }
                }
                if (c4250q4.f21469a != null || c4250q4.f21470b != null || c4250q4.f21471c != null || c4250q4.f21472d != null || c4250q4.f21473e != null || c4250q4.f21474f != null || c4250q4.f21475g != null || c4250q4.f21476h != null) {
                    arrayList6.add(c4250q4);
                }
                i15 = iIndexOf2 + 1;
            } else {
                i15 = iIndexOf2 + 1;
                arrayList6 = arrayList;
            }
            length = i16;
        }
        String str18 = str3;
        ArrayList arrayListM11711m = m11711m("FN", strM11728a, true, false);
        if (arrayList == null || arrayList.size() <= 0) {
            arrayList2 = arrayListM11711m;
            pattern7 = pattern5;
            arrayList3 = null;
        } else {
            arrayList3 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            arrayList3.add(arrayList9);
            for (C4250q c4250q5 : arrayList) {
                ArrayList arrayList10 = arrayList3;
                ArrayList arrayList11 = arrayListM11711m;
                StringBuilder sb2 = new StringBuilder(100);
                m11712n(sb2, c4250q5.f21472d);
                m11712n(sb2, c4250q5.f21470b);
                m11712n(sb2, c4250q5.f21471c);
                m11712n(sb2, c4250q5.f21469a);
                m11712n(sb2, c4250q5.f21473e);
                arrayList9.add(sb2.toString());
                arrayListM11711m = arrayList11;
                arrayList3 = arrayList10;
                pattern5 = pattern5;
            }
            arrayList2 = arrayListM11711m;
            pattern7 = pattern5;
        }
        int length3 = strM11728a.length();
        ArrayList arrayList12 = null;
        int i24 = 0;
        while (true) {
            arrayList4 = arrayList3;
            if (i24 >= length3) {
                break;
            }
            int i25 = length3;
            Matcher matcher4 = Pattern.compile("(?:^|\n)SOUND(?:;([^:]*))?:", 2).matcher(strM11728a);
            if (i24 > 0) {
                i24--;
            }
            if (!matcher4.find(i24)) {
                break;
            }
            int iEnd2 = matcher4.end(0);
            String strGroup2 = matcher4.group(1);
            C4253t c4253t = new C4253t();
            if (strGroup2 != null) {
                String[] strArrSplit3 = pattern6.split(strGroup2);
                int length4 = strArrSplit3.length;
                ArrayList arrayList13 = null;
                String str19 = null;
                int i26 = 0;
                z9 = false;
                while (i26 < length4) {
                    int i27 = i26;
                    String str20 = strArrSplit3[i27];
                    int i28 = length4;
                    ArrayList arrayList14 = arrayList13 == null ? new ArrayList(1) : arrayList13;
                    arrayList14.add(str20);
                    String[] strArrSplit4 = pattern2.split(str20, 2);
                    if (strArrSplit4.length > 1) {
                        String str21 = strArrSplit4[0];
                        String str22 = strArrSplit4[1];
                        if ("ENCODING".equalsIgnoreCase(str21) && "QUOTED-PRINTABLE".equalsIgnoreCase(str22)) {
                            z9 = true;
                        } else if (str2.equalsIgnoreCase(str21)) {
                            str19 = str22;
                        } else {
                            str.equalsIgnoreCase(str21);
                        }
                    }
                    i26 = i27 + 1;
                    arrayList13 = arrayList14;
                    length4 = i28;
                    arrayList12 = arrayList12;
                }
                str7 = str19;
            } else {
                str7 = null;
                z9 = false;
            }
            ArrayList arrayList15 = arrayList12;
            int i29 = iEnd2;
            while (true) {
                iIndexOf = strM11728a.indexOf(10, i29);
                if (iIndexOf < 0) {
                    str8 = str;
                    str9 = str2;
                    break;
                }
                if (iIndexOf < strM11728a.length() - 1) {
                    int i31 = iIndexOf + 1;
                    str8 = str;
                    str9 = str2;
                    if (strM11728a.charAt(i31) == ' ' || strM11728a.charAt(i31) == '\t') {
                        i29 = iIndexOf + 2;
                    }
                    str = str8;
                    str2 = str9;
                } else {
                    str8 = str;
                    str9 = str2;
                }
                if (!z9) {
                    break;
                }
                if (iIndexOf >= 1) {
                    c11 = '=';
                    if (strM11728a.charAt(iIndexOf - 1) != '=') {
                    }
                    i29 = iIndexOf + 1;
                    str = str8;
                    str2 = str9;
                } else {
                    c11 = '=';
                }
                if (iIndexOf < 2 || strM11728a.charAt(iIndexOf - 2) != c11) {
                    break;
                }
                i29 = iIndexOf + 1;
                str = str8;
                str2 = str9;
            }
            if (iIndexOf < 0) {
                str10 = str18;
                i24 = i25;
                pattern9 = pattern7;
                arrayList12 = arrayList15;
                pattern10 = pattern;
            } else if (iIndexOf > iEnd2) {
                if (arrayList15 == null) {
                    i13 = 1;
                    arrayList12 = new ArrayList(1);
                } else {
                    i13 = 1;
                    arrayList12 = arrayList15;
                }
                if (iIndexOf >= i13 && strM11728a.charAt(iIndexOf - 1) == '\r') {
                    iIndexOf--;
                }
                String strTrim2 = strM11728a.substring(iEnd2, iIndexOf).trim();
                if (z9) {
                    strTrim2 = m11707i(strTrim2, str7);
                }
                Matcher matcher5 = pattern.matcher(strTrim2);
                int i32 = 0;
                int i33 = 0;
                while (matcher5.find()) {
                    Matcher matcher6 = matcher5;
                    int iStart2 = matcher6.start();
                    if (iStart2 - i32 <= 0) {
                        strReplaceAll = null;
                        pattern11 = pattern7;
                        str11 = str18;
                    } else {
                        String strReplaceAll4 = pattern4.matcher(pattern3.matcher(strTrim2.substring(i32, iStart2)).replaceAll("")).replaceAll("\n");
                        pattern11 = pattern7;
                        str11 = str18;
                        strReplaceAll = pattern11.matcher(strReplaceAll4).replaceAll(str11);
                    }
                    if (i33 != 0) {
                        pattern12 = pattern;
                        if (i33 == 1) {
                            c4253t.f21479b = strReplaceAll;
                        } else if (i33 == 2) {
                            c4253t.f21480c = strReplaceAll;
                        }
                    } else {
                        pattern12 = pattern;
                        c4253t.f21478a = strReplaceAll;
                    }
                    i32 = iStart2 + 1;
                    i33++;
                    pattern = pattern12;
                    str18 = str11;
                    iIndexOf = iIndexOf;
                    pattern7 = pattern11;
                    matcher5 = matcher6;
                }
                pattern9 = pattern7;
                int i34 = iIndexOf;
                str10 = str18;
                pattern10 = pattern;
                String strReplaceAll5 = strTrim2.length() - i32 == 0 ? null : pattern9.matcher(pattern4.matcher(pattern3.matcher(strTrim2.substring(i32, strTrim2.length())).replaceAll("")).replaceAll("\n")).replaceAll(str10);
                if (strReplaceAll5 != null) {
                    if (i33 == 0) {
                        c4253t.f21478a = strReplaceAll5;
                    } else if (i33 == 1) {
                        c4253t.f21479b = strReplaceAll5;
                    } else if (i33 == 2) {
                        c4253t.f21480c = strReplaceAll5;
                    }
                }
                if (c4253t.f21478a != null || c4253t.f21479b != null || c4253t.f21480c != null) {
                    arrayList12.add(c4253t);
                }
                i24 = i34 + 1;
            } else {
                str10 = str18;
                pattern9 = pattern7;
                pattern10 = pattern;
                i24 = iIndexOf + 1;
                arrayList12 = arrayList15;
            }
            pattern7 = pattern9;
            str = str8;
            pattern = pattern10;
            arrayList3 = arrayList4;
            length3 = i25;
            str2 = str9;
            str18 = str10;
            pattern6 = pattern6;
        }
        Pattern pattern13 = pattern6;
        ArrayList arrayList16 = arrayList12;
        if (arrayList == null && arrayList16 == null) {
            arrayList5 = null;
        } else if (arrayList == null || arrayList16 != null) {
            if (arrayList != null && arrayList16 != null) {
                int size = arrayList.size() < arrayList16.size() ? arrayList.size() : arrayList16.size();
                for (int i35 = 0; i35 < size; i35++) {
                    C4250q c4250q6 = (C4250q) arrayList.get(i35);
                    C4253t c4253t2 = (C4253t) arrayList16.get(i35);
                    c4250q6.f21474f = c4253t2.f21478a;
                    c4250q6.f21475g = c4253t2.f21479b;
                    c4250q6.f21476h = c4253t2.f21480c;
                }
            }
            if (arrayList != null || arrayList16 == null) {
                arrayList5 = arrayList;
            } else {
                arrayList5 = new ArrayList();
                int size2 = arrayList16.size();
                for (int i36 = 0; i36 < size2; i36++) {
                    C4250q c4250q7 = new C4250q();
                    C4253t c4253t3 = (C4253t) arrayList16.get(i36);
                    c4250q7.f21474f = c4253t3.f21478a;
                    c4250q7.f21475g = c4253t3.f21479b;
                    c4250q7.f21476h = c4253t3.f21480c;
                    arrayList5.add(c4250q7);
                }
            }
        } else {
            arrayList5 = arrayList;
        }
        List listM11709k = m11709k("SOUND", strM11728a, true, true);
        List listM11709k2 = m11709k("NICKNAME", strM11728a, true, false);
        String[] strArrSplit5 = listM11709k2 == null ? null : f21369q.split((CharSequence) listM11709k2.get(0));
        ArrayList arrayListM11711m2 = m11711m("TEL", strM11728a, true, false);
        String[] strArrM11716r = m11716r(arrayListM11711m2);
        if (strArrM11716r != null) {
            for (int i37 = 0; i37 < strArrM11716r.length; i37++) {
                String str23 = strArrM11716r[i37];
                if (str23 != null && !str23.isEmpty()) {
                    String strReplaceAll6 = strArrM11716r[i37].replaceAll("[pP]", ",");
                    strArrM11716r[i37] = strReplaceAll6;
                    strArrM11716r[i37] = strReplaceAll6.replaceAll("[wW]", ";");
                }
            }
        }
        ArrayList arrayListM11711m3 = m11711m("EMAIL", strM11728a, true, false);
        List listM11709k3 = m11709k(ParameterTypeConst.TYPE_NOTE, strM11728a, false, false);
        ArrayList<List> arrayListM11711m4 = m11711m("ADR", strM11728a, true, true);
        List listM11709k4 = m11709k("ORG", strM11728a, true, true);
        List listM11709k5 = m11709k("BDAY", strM11728a, true, false);
        ArrayList<List> arrayListM11711m5 = m11711m("ANNIVERSARY", strM11728a, true, false);
        ArrayList arrayListM11710l = m11710l("X-SAMSUNGADR", strM11728a);
        if (arrayListM11710l.size() < 1) {
            arrayListM11710l = m11710l("ADR", strM11728a);
        }
        List listM11709k6 = m11709k("X-BDAY-SOLATYPE", strM11728a, true, false);
        List listM11709k7 = m11709k("X-BDAY-SOLADATE", strM11728a, true, false);
        if (listM11709k5 != null && !m11708j((CharSequence) listM11709k5.get(0))) {
            listM11709k5 = null;
        }
        if (listM11709k5 != null) {
            c4238f = new C4238f(1, false);
            i11 = 0;
            c4238f.f21425d = (String) listM11709k5.get(0);
        } else {
            i11 = 0;
            c4238f = null;
        }
        if (c4238f != null && listM11709k6 != null && listM11709k6.get(i11) != null && listM11709k7 != null && m11708j((CharSequence) listM11709k7.get(i11))) {
            c4238f.f19914b = (String) listM11709k6.get(i11);
            c4238f.f19915c = (String) listM11709k7.get(i11);
        }
        ArrayList arrayList17 = new ArrayList();
        if (arrayListM11711m5 != null) {
            for (List list : arrayListM11711m5) {
                if (list != null && !list.isEmpty() && m11708j((CharSequence) list.get(0))) {
                    C4245l c4245l = new C4245l(1, false);
                    c4245l.f21445d = (String) list.get(0);
                    c4245l.f21447f = EnumC4244k.ANNIVERSARY;
                    arrayList17.add(c4245l);
                }
                strArrM11716r = strArrM11716r;
            }
        }
        String[] strArr2 = strArrM11716r;
        List listM11709k8 = m11709k("TITLE", strM11728a, true, false);
        ArrayList arrayListM11711m6 = m11711m(TextConst.ENTITY_TYPE_URL, strM11728a, true, false);
        List listM11709k9 = m11709k("IMPP", strM11728a, true, false);
        List listM11709k10 = m11709k("GEO", strM11728a, true, false);
        String[] strArrSplit6 = listM11709k10 == null ? null : f21370r.split((CharSequence) listM11709k10.get(0));
        String[] strArr3 = (strArrSplit6 == null || strArrSplit6.length == 2) ? strArrSplit6 : null;
        ArrayList arrayListM11711m7 = m11711m("X-ANDROID-CUSTOM", strM11728a, true, false);
        if (arrayListM11711m7 != null && !arrayListM11711m7.isEmpty()) {
            Iterator it2 = arrayListM11711m7.iterator();
            while (it2.hasNext()) {
                List list2 = (List) it2.next();
                if (list2 == null || list2.isEmpty() || list2.get(0) == null) {
                    it = it2;
                    pattern8 = pattern13;
                } else {
                    pattern8 = pattern13;
                    String[] strArrSplit7 = pattern8.split((CharSequence) list2.get(0));
                    if (strArrSplit7 != null) {
                        it = it2;
                        if (strArrSplit7.length < 3) {
                            arrayListM11711m2 = arrayListM11711m2;
                            arrayListM11711m3 = arrayListM11711m3;
                        } else if ("vnd.android.cursor.item/contact_event".equals(strArrSplit7[0])) {
                            if (m11708j(strArrSplit7[1])) {
                                String str24 = strArrSplit7[2];
                                if (str24 != null) {
                                    arrayListM11711m2 = arrayListM11711m2;
                                    arrayListM11711m3 = arrayListM11711m3;
                                    C4245l c4245l2 = new C4245l(1, false);
                                    c4245l2.f21445d = strArrSplit7[1];
                                    if ("1".equals(str24)) {
                                        c4245l2.f21447f = EnumC4244k.ANNIVERSARY;
                                    } else if (!"2".equals(str24) && "0".equals(str24)) {
                                        c4245l2.f21447f = EnumC4244k.CUSTOM;
                                    } else {
                                        c4245l2.f21447f = EnumC4244k.OTHER;
                                    }
                                    if (strArrSplit7.length > 3 && (str6 = strArrSplit7[3]) != null && str6.length() > 0) {
                                        c4245l2.f21446e = strArrSplit7[3];
                                    }
                                    if (strArrSplit7.length == 16 && (str4 = strArrSplit7[15]) != null && (str5 = strArrSplit7[14]) != null) {
                                        c4245l2.f19914b = str4;
                                        c4245l2.f19915c = str5;
                                    }
                                    arrayList17.add(c4245l2);
                                } else {
                                    arrayListM11711m2 = arrayListM11711m2;
                                    arrayListM11711m3 = arrayListM11711m3;
                                }
                            } else {
                                arrayListM11711m2 = arrayListM11711m2;
                                arrayListM11711m3 = arrayListM11711m3;
                            }
                        }
                        pattern13 = pattern8;
                        it2 = it;
                        arrayListM11711m2 = arrayListM11711m2;
                        arrayListM11711m3 = arrayListM11711m3;
                    } else {
                        it = it2;
                    }
                }
                pattern13 = pattern8;
                it2 = it;
                arrayListM11711m2 = arrayListM11711m2;
                arrayListM11711m3 = arrayListM11711m3;
            }
        }
        ArrayList arrayList18 = arrayListM11711m2;
        ArrayList arrayList19 = arrayListM11711m3;
        String[] strArrM11716r2 = m11716r(arrayList2);
        C4250q[] c4250qArr = (arrayList5 == null || arrayList5.isEmpty()) ? null : (C4250q[]) arrayList5.toArray(new C4250q[0]);
        String[] strArrM11716r3 = m11716r(arrayList4);
        String strM11715q = m11715q(listM11709k);
        String[] strArrM11714p = m11714p(arrayList18);
        String[] strArrM11716r4 = m11716r(arrayList19);
        String[] strArrM11714p2 = m11714p(arrayList19);
        String strM11715q2 = m11715q(listM11709k9);
        String strM11715q3 = m11715q(listM11709k3);
        String[] strArrM11716r5 = m11716r(arrayListM11711m4);
        if (arrayListM11711m4 == null || arrayListM11711m4.isEmpty()) {
            strArr = null;
        } else {
            ArrayList arrayList20 = new ArrayList(arrayListM11711m4.size());
            for (List list3 : arrayListM11711m4) {
                String str25 = (String) list3.get(0);
                if (str25 != null && !str25.isEmpty()) {
                    int i38 = 1;
                    while (true) {
                        if (i38 >= list3.size()) {
                            strM11706h = null;
                            break;
                        }
                        strM11706h = (String) list3.get(i38);
                        int iIndexOf3 = strM11706h.indexOf(61);
                        if (iIndexOf3 < 0) {
                            break;
                        }
                        if ("TYPE".equalsIgnoreCase(strM11706h.substring(0, iIndexOf3))) {
                            strM11706h = strM11706h.substring(iIndexOf3 + 1);
                            break;
                        }
                        i38++;
                    }
                    if (strM11706h != null) {
                        Matcher matcher7 = f21371s.matcher(strM11706h);
                        Matcher matcher8 = f21372t.matcher(strM11706h);
                        if (matcher7.find()) {
                            strM11706h = m11706h(matcher7.group());
                        } else if (matcher8.find()) {
                            strM11706h = m11706h(matcher8.group());
                        }
                    }
                    arrayList20.add(strM11706h);
                }
            }
            strArr = (String[]) arrayList20.toArray(AbstractC4254u.f21485e);
        }
        String strM11715q4 = m11715q(listM11709k4);
        String strM11715q5 = m11715q(listM11709k5);
        String strM11715q6 = m11715q(listM11709k8);
        String[] strArrM11716r6 = m11716r(arrayListM11711m6);
        if (arrayListM11710l.isEmpty()) {
            c4236eArr = null;
            i12 = 0;
        } else {
            i12 = 0;
            c4236eArr = (C4236e[]) arrayListM11710l.toArray(new C4236e[0]);
        }
        return new C4234d(strArrM11716r2, c4250qArr, strArrM11716r3, strArrSplit5, strM11715q, strArr2, strArrM11714p, strArrM11716r4, strArrM11714p2, strM11715q2, strM11715q3, strArrM11716r5, strArr, strM11715q4, strM11715q5, c4238f, strM11715q6, strArrM11716r6, strArr3, c4236eArr, arrayList17.isEmpty() ? null : (C4245l[]) arrayList17.toArray(new C4245l[i12]));
    }
}
