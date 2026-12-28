package p436s;

import android.util.Pair;
import d30.C3849d;
import java.util.Iterator;
import java.util.regex.Pattern;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: s.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9358a {

    /* JADX INFO: renamed from: c */
    public static final Pattern f38385c = Pattern.compile("(?s)(.*)\\((.+)\\)(.*)");

    /* JADX INFO: renamed from: a */
    public final C3849d f38386a;

    /* JADX INFO: renamed from: b */
    public final C3849d f38387b;

    public C9358a() {
        C3849d c3849d = new C3849d();
        c3849d.put("은(는)", new Pair("은", "는"));
        c3849d.put("(은)는", new Pair("은", "는"));
        c3849d.put("이(가)", new Pair("이", "가"));
        c3849d.put("(이)가", new Pair("이", "가"));
        c3849d.put("을(를)", new Pair("을", "를"));
        c3849d.put("(을)를", new Pair("을", "를"));
        c3849d.put("와(과)", new Pair("과", "와"));
        c3849d.put("(와)과", new Pair("과", "와"));
        c3849d.put("아(야)", new Pair("아", "야"));
        c3849d.put("(아)야", new Pair("아", "야"));
        c3849d.put("(이)여", new Pair("이여", "여"));
        c3849d.put("(으)로", new Pair("으로", "로"));
        c3849d.put("(이)라", new Pair("이라", "라"));
        c3849d.put("(이에)예", new Pair("이에", "예"));
        c3849d.put("이에(예)", new Pair("이에", "예"));
        c3849d.put("(이었)였", new Pair("이었", "였"));
        c3849d.put("이었(였)", new Pair("이었", "였"));
        c3849d.put("(이)네", new Pair("이네", "네"));
        this.f38386a = c3849d;
        C3849d c3849d2 = new C3849d();
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        c3849d2.put('0', new Pair(bool, bool2));
        c3849d2.put(AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool, bool, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool, bool, c3849d2, AbstractC8471a.m17544e(bool, bool, c3849d2, AbstractC8471a.m17544e(bool, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool, bool2, c3849d2, AbstractC8471a.m17544e(bool2, bool2, c3849d2, AbstractC8471a.m17544e(bool, bool, c3849d2, '1', '2'), '3'), '4'), '5'), '6'), '7'), '8'), '9'), '%'), (char) 65285), '$'), '#'), (char) 8451), (char) 8457), (char) 13221), '+'), (char) 176), (char) 186), (char) 13252), (char) 13206), (char) 8467), (char) 13256), (char) 13189), (char) 13190), (char) 13191), (char) 13268), new Pair(bool2, bool2));
        this.f38387b = c3849d2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final String m18524a(String str) {
        Boolean boolValueOf;
        String str2;
        String str3;
        String str4;
        boolean z9;
        char cCharAt;
        Boolean boolValueOf2;
        Pair pair;
        boolean zBooleanValue;
        if (str.isEmpty()) {
            return "";
        }
        if (!f38385c.matcher(str).matches()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = 0;
        char c11 = 0;
        while (length < str.length()) {
            String strSubstring = str.substring(length);
            C3849d c3849d = this.f38386a;
            Iterator it = c3849d.keySet().iterator();
            do {
                boolValueOf = null;
                if (!it.hasNext()) {
                    str2 = null;
                    break;
                }
                str2 = (String) it.next();
            } while (!strSubstring.startsWith(str2));
            if (str2 == null || str2.isEmpty()) {
                str3 = "";
                str4 = str3;
                str2 = str4;
            } else {
                str4 = (String) ((Pair) c3849d.get(str2)).first;
                str3 = (String) ((Pair) c3849d.get(str2)).second;
                if (str2.equals("(으)로")) {
                    z9 = true;
                }
                cCharAt = str.charAt(length);
                if (str4.isEmpty() || !str3.isEmpty()) {
                    if (44032 <= c11 || c11 > 55203) {
                        boolValueOf2 = null;
                    } else {
                        int i11 = (c11 - 44032) % 28;
                        if (z9 && (i11 == 0 || i11 == 8)) {
                            i11 = 0;
                        }
                        boolValueOf2 = Boolean.valueOf(i11 > 0);
                    }
                    if (boolValueOf2 == null) {
                        pair = (Pair) this.f38387b.get(Character.valueOf(c11));
                        if (pair != null) {
                            zBooleanValue = ((Boolean) pair.first).booleanValue();
                            if (((Boolean) pair.second).booleanValue() && z9) {
                                zBooleanValue = !zBooleanValue;
                            }
                            boolValueOf = Boolean.valueOf(zBooleanValue);
                        }
                        boolValueOf2 = boolValueOf;
                    }
                    if (boolValueOf2 != null) {
                        if (boolValueOf2.booleanValue()) {
                            str3 = str4;
                        }
                        sb2.append(str3);
                        length += str2.length() - 1;
                        cCharAt = str3.charAt(str3.length() - 1);
                    } else {
                        sb2.append(cCharAt);
                    }
                } else {
                    sb2.append(cCharAt);
                }
                if ("()[]<>{};:|`'\"\\.=!?&。 ♡♥…«»‘’‚‛“”„‟‹›❛❜❝❞〝〞〟＂＇".indexOf(cCharAt) < 0) {
                    c11 = cCharAt;
                }
                length++;
            }
            z9 = false;
            cCharAt = str.charAt(length);
            if (str4.isEmpty()) {
                if (44032 <= c11) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = null;
                }
                if (boolValueOf2 == null) {
                    pair = (Pair) this.f38387b.get(Character.valueOf(c11));
                    if (pair != null) {
                        zBooleanValue = ((Boolean) pair.first).booleanValue();
                        if (((Boolean) pair.second).booleanValue()) {
                            zBooleanValue = !zBooleanValue;
                        }
                        boolValueOf = Boolean.valueOf(zBooleanValue);
                    }
                    boolValueOf2 = boolValueOf;
                }
                if (boolValueOf2 != null) {
                    if (boolValueOf2.booleanValue()) {
                        str3 = str4;
                    }
                    sb2.append(str3);
                    length += str2.length() - 1;
                    cCharAt = str3.charAt(str3.length() - 1);
                } else {
                    sb2.append(cCharAt);
                }
            } else {
                if (44032 <= c11) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = null;
                }
                if (boolValueOf2 == null) {
                    pair = (Pair) this.f38387b.get(Character.valueOf(c11));
                    if (pair != null) {
                        zBooleanValue = ((Boolean) pair.first).booleanValue();
                        if (((Boolean) pair.second).booleanValue()) {
                            zBooleanValue = !zBooleanValue;
                        }
                        boolValueOf = Boolean.valueOf(zBooleanValue);
                    }
                    boolValueOf2 = boolValueOf;
                }
                if (boolValueOf2 != null) {
                    if (boolValueOf2.booleanValue()) {
                        str3 = str4;
                    }
                    sb2.append(str3);
                    length += str2.length() - 1;
                    cCharAt = str3.charAt(str3.length() - 1);
                } else {
                    sb2.append(cCharAt);
                }
            }
            if ("()[]<>{};:|`'\"\\.=!?&。 ♡♥…«»‘’‚‛“”„‟‹›❛❜❝❞〝〞〟＂＇".indexOf(cCharAt) < 0) {
                c11 = cCharAt;
            }
            length++;
        }
        return sb2.toString();
    }
}
