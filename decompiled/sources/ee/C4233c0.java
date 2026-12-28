package ee;

import com.samsung.android.ocr.MOCRLang;
import de.EnumC3990a;
import java.util.regex.Pattern;
import p004a3.C0080h;

/* JADX INFO: renamed from: ee.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4233c0 extends AbstractC4254u {

    /* JADX INFO: renamed from: f */
    public static final Pattern f21382f = Pattern.compile("[IOQ]");

    /* JADX INFO: renamed from: g */
    public static final Pattern f21383g = Pattern.compile("[A-Z0-9]{17}");

    /* JADX INFO: renamed from: h */
    public static String m11724h(String str) {
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        if (cCharAt == '9') {
            if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                return "BR";
            }
            if (cCharAt2 < '3' || cCharAt2 > '9') {
                return null;
            }
            return "BR";
        }
        if (cCharAt == 'S') {
            if (cCharAt2 >= 'A' && cCharAt2 <= 'M') {
                return "UK";
            }
            if (cCharAt2 < 'N' || cCharAt2 > 'T') {
                return null;
            }
            return "DE";
        }
        if (cCharAt == 'Z') {
            if (cCharAt2 < 'A' || cCharAt2 > 'R') {
                return null;
            }
            return "IT";
        }
        switch (cCharAt) {
            case '1':
            case '4':
            case MOCRLang.RUSSIAN /* 53 */:
                return "US";
            case MOCRLang.CYRILLIC /* 50 */:
                return "CA";
            case '3':
                if (cCharAt2 < 'A' || cCharAt2 > 'W') {
                    return null;
                }
                return "MX";
            default:
                switch (cCharAt) {
                    case 'J':
                        if (cCharAt2 < 'A' || cCharAt2 > 'T') {
                            return null;
                        }
                        return "JP";
                    case 'K':
                        if (cCharAt2 < 'L' || cCharAt2 > 'R') {
                            return null;
                        }
                        return "KO";
                    case 'L':
                        return "CN";
                    case 'M':
                        if (cCharAt2 < 'A' || cCharAt2 > 'E') {
                            return null;
                        }
                        return "IN";
                    default:
                        switch (cCharAt) {
                            case 'V':
                                if (cCharAt2 >= 'F' && cCharAt2 <= 'R') {
                                    return "FR";
                                }
                                if (cCharAt2 < 'S' || cCharAt2 > 'W') {
                                    return null;
                                }
                                return "ES";
                            case 'W':
                                return "DE";
                            case 'X':
                                if (cCharAt2 == '0') {
                                    return "RU";
                                }
                                if (cCharAt2 < '3' || cCharAt2 > '9') {
                                    return null;
                                }
                                return "RU";
                            default:
                                return null;
                        }
                }
        }
    }

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        char c11;
        int i11;
        int i12;
        if (((EnumC3990a) c0080h.f203c) != EnumC3990a.CODE_39) {
            return null;
        }
        String strTrim = f21382f.matcher((String) c0080h.f202b).replaceAll("").trim();
        if (!f21383g.matcher(strTrim).matches()) {
            return null;
        }
        int i13 = 0;
        int i14 = 0;
        while (true) {
            try {
                int i15 = 10;
                if (i13 >= strTrim.length()) {
                    char cCharAt = strTrim.charAt(8);
                    int i16 = i14 % 11;
                    if (i16 < 10) {
                        c11 = (char) (i16 + 48);
                    } else {
                        if (i16 != 10) {
                            throw new IllegalArgumentException();
                        }
                        c11 = 'X';
                    }
                    if (cCharAt != c11) {
                        return null;
                    }
                    String strSubstring = strTrim.substring(0, 3);
                    String strSubstring2 = strTrim.substring(3, 9);
                    String strSubstring3 = strTrim.substring(9, 17);
                    String strM11724h = m11724h(strSubstring);
                    strTrim.substring(3, 8);
                    char cCharAt2 = strTrim.charAt(9);
                    if (cCharAt2 >= 'E' && cCharAt2 <= 'H') {
                        i11 = cCharAt2 + 1915;
                    } else if (cCharAt2 >= 'J' && cCharAt2 <= 'N') {
                        i11 = cCharAt2 + 1914;
                    } else if (cCharAt2 == 'P') {
                        i11 = 1993;
                    } else if (cCharAt2 >= 'R' && cCharAt2 <= 'T') {
                        i11 = cCharAt2 + 1912;
                    } else if (cCharAt2 >= 'V' && cCharAt2 <= 'Y') {
                        i11 = cCharAt2 + 1911;
                    } else if (cCharAt2 >= '1' && cCharAt2 <= '9') {
                        i11 = cCharAt2 + 1952;
                    } else {
                        if (cCharAt2 < 'A' || cCharAt2 > 'D') {
                            throw new IllegalArgumentException();
                        }
                        i11 = cCharAt2 + 1945;
                    }
                    return new C4231b0(strSubstring, strSubstring2, strSubstring3, strM11724h, i11, strTrim.charAt(10), strTrim.substring(11));
                }
                int i17 = i13 + 1;
                if (i17 >= 1 && i17 <= 7) {
                    i15 = 9 - i17;
                } else if (i17 != 8) {
                    if (i17 == 9) {
                        i15 = 0;
                    } else {
                        if (i17 < 10 || i17 > 17) {
                            throw new IllegalArgumentException();
                        }
                        i15 = 19 - i17;
                    }
                }
                char cCharAt3 = strTrim.charAt(i13);
                if (cCharAt3 >= 'A' && cCharAt3 <= 'I') {
                    i12 = cCharAt3 - '@';
                } else if (cCharAt3 >= 'J' && cCharAt3 <= 'R') {
                    i12 = cCharAt3 - 'I';
                } else if (cCharAt3 >= 'S' && cCharAt3 <= 'Z') {
                    i12 = cCharAt3 - 'Q';
                } else {
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        throw new IllegalArgumentException();
                    }
                    i12 = cCharAt3 - '0';
                }
                i14 += i15 * i12;
                i13 = i17;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }
}
