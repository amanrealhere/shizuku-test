package p545x9;

import aq.C0726b0;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import p040c0.C1308v0;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p442s7.AbstractC9417d;
import p442s7.C9424k;
import p456t7.C9759a;
import p472u7.C10047a;

/* JADX INFO: renamed from: x9.r9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11867r9 {
    /* JADX INFO: renamed from: a */
    public static C1308v0 m21222a(String str, String str2) {
        int i11;
        int i12;
        C9759a c9759a;
        boolean z9;
        int i13;
        if (str == null || str2 == null) {
            throw new C8914b("Parameter must not be null", 4);
        }
        C1308v0 c1308v0 = new C1308v0(3);
        c1308v0.f5413b = new ArrayList(5);
        int i14 = 0;
        while (i14 < str2.length() && "/[*".indexOf(str2.charAt(i14)) < 0) {
            i14++;
        }
        if (i14 == 0) {
            throw new C8914b("Empty initial XMPPath step", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        String strM21225d = m21225d(str, str2.substring(0, i14));
        C9424k c9424kM2231Q = AbstractC8915c.f37108a.m2231Q(strM21225d);
        int i15 = 3;
        int i16 = 1;
        if (c9424kM2231Q == null) {
            c1308v0.m3028a(new C9759a(str, Integer.MIN_VALUE));
            c1308v0.m3028a(new C9759a(strM21225d, 1));
        } else {
            String str3 = c9424kM2231Q.f38810a;
            C10047a c10047a = c9424kM2231Q.f38813d;
            c1308v0.m3028a(new C9759a(str3, Integer.MIN_VALUE));
            C9759a c9759a2 = new C9759a(m21225d(str3, c9424kM2231Q.f38812c), 1);
            c9759a2.f40133c = true;
            c9759a2.f40134d = c10047a.f41088a;
            c1308v0.m3028a(c9759a2);
            if (c10047a.m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
                C9759a c9759a3 = new C9759a("[?xml:lang='x-default']", 5);
                c9759a3.f40133c = true;
                c9759a3.f40134d = c10047a.f41088a;
                c1308v0.m3028a(c9759a3);
            } else if (c10047a.m19313c(512)) {
                C9759a c9759a4 = new C9759a("[1]", 3);
                c9759a4.f40133c = true;
                c9759a4.f40134d = c10047a.f41088a;
                c1308v0.m3028a(c9759a4);
            }
        }
        int i17 = 0;
        int i18 = 0;
        while (i14 < str2.length()) {
            if (str2.charAt(i14) == '/' && (i14 = i14 + 1) >= str2.length()) {
                throw new C8914b("Empty XMPPath segment", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            if (str2.charAt(i14) == '*' && ((i14 = i14 + 1) >= str2.length() || str2.charAt(i14) != '[')) {
                throw new C8914b("Missing '[' after '*'", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            if (str2.charAt(i14) == '[') {
                int i19 = i14 + 1;
                if ('0' <= str2.charAt(i19)) {
                    i11 = i16;
                    if (str2.charAt(i19) <= '9') {
                        while (i19 < str2.length() && '0' <= str2.charAt(i19) && str2.charAt(i19) <= '9') {
                            i19++;
                        }
                        int i21 = i18;
                        c9759a = new C9759a(null, i15);
                        i12 = i21;
                    }
                    if (i19 < str2.length() || str2.charAt(i19) != ']') {
                        throw new C8914b("Missing ']' for array index", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                    }
                    int i22 = i19 + 1;
                    c9759a.f40131a = str2.substring(i14, i22);
                    i14 = i22;
                } else {
                    i11 = i16;
                }
                i12 = i19;
                while (i12 < str2.length() && str2.charAt(i12) != ']' && str2.charAt(i12) != '=') {
                    i12++;
                }
                if (i12 >= str2.length()) {
                    throw new C8914b("Missing ']' or '=' for array index", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                }
                if (str2.charAt(i12) != ']') {
                    char cCharAt = str2.charAt(i12 + 1);
                    if (cCharAt != '\'' && cCharAt != '\"') {
                        throw new C8914b("Invalid quote in array selector", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                    }
                    int i23 = i12 + 2;
                    while (i23 < str2.length()) {
                        if (str2.charAt(i23) == cCharAt) {
                            int i24 = i23 + 1;
                            if (i24 >= str2.length() || str2.charAt(i24) != cCharAt) {
                                break;
                            }
                            i23 = i24;
                        }
                        i23++;
                    }
                    if (i23 >= str2.length()) {
                        throw new C8914b("No terminating quote for array selector", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                    }
                    int i25 = i23 + 1;
                    c9759a = new C9759a(null, 6);
                    i19 = i25;
                    i17 = i19;
                } else {
                    if (!"[last()".equals(str2.substring(i14, i12))) {
                        throw new C8914b("Invalid non-numeric array index", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                    }
                    i19 = i12;
                    i12 = i18;
                    c9759a = new C9759a(null, 4);
                }
                if (i19 < str2.length()) {
                }
                throw new C8914b("Missing ']' for array index", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            int i26 = i14;
            while (i26 < str2.length() && "/[*".indexOf(str2.charAt(i26)) < 0) {
                i26++;
            }
            if (i26 == i14) {
                throw new C8914b("Empty XMPPath segment", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            c9759a = new C9759a(str2.substring(i14, i26), i16);
            i12 = i26;
            i11 = i16;
            i17 = i14;
            i14 = i12;
            int i27 = c9759a.f40132b;
            int i28 = i11;
            if (i27 == i28) {
                if (c9759a.f40131a.charAt(0) == '@') {
                    String str4 = "?" + c9759a.f40131a.substring(i28);
                    c9759a.f40131a = str4;
                    if (!"?xml:lang".equals(str4)) {
                        throw new C8914b("Only xml:lang allowed with '@'", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                    }
                }
                z9 = false;
                if (c9759a.f40131a.charAt(0) == '?') {
                    i17++;
                    c9759a.f40132b = 2;
                }
                m21223b(str2.substring(i17, i12));
            } else {
                z9 = false;
                if (i27 == 6) {
                    if (c9759a.f40131a.charAt(1) == '@') {
                        String str5 = "[?" + c9759a.f40131a.substring(2);
                        c9759a.f40131a = str5;
                        if (!str5.startsWith("[?xml:lang=")) {
                            throw new C8914b("Only xml:lang allowed with '@'", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                        }
                    }
                    i13 = 1;
                    if (c9759a.f40131a.charAt(1) == '?') {
                        i17++;
                        c9759a.f40132b = 5;
                        m21223b(str2.substring(i17, i12));
                    }
                }
                c1308v0.m3028a(c9759a);
                i18 = i12;
                i16 = i13;
                i15 = 3;
            }
            i13 = 1;
            c1308v0.m3028a(c9759a);
            i18 = i12;
            i16 = i13;
            i15 = 3;
        }
        return c1308v0;
    }

    /* JADX INFO: renamed from: b */
    public static void m21223b(String str) throws C8914b {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf > 0) {
            String strSubstring = str.substring(0, iIndexOf);
            if (AbstractC9417d.m18537d(strSubstring)) {
                if (AbstractC8915c.f37108a.m2237W(strSubstring) == null) {
                    throw new C8914b("Unknown namespace prefix for qualified name", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                }
                return;
            }
        }
        throw new C8914b("Ill-formed qualified name", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
    }

    /* JADX INFO: renamed from: c */
    public static void m21224c(String str) throws C8914b {
        boolean[] zArr = AbstractC9417d.f38781a;
        if (str.length() <= 0 || AbstractC9417d.m18536c(str.charAt(0))) {
            for (int i11 = 1; i11 < str.length(); i11++) {
                if (AbstractC9417d.m18535b(str.charAt(i11))) {
                }
            }
            return;
        }
        throw new C8914b("Bad XML name", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
    }

    /* JADX INFO: renamed from: d */
    public static String m21225d(String str, String str2) throws C8914b {
        if (str == null || str.length() == 0) {
            throw new C8914b("Schema namespace URI is required", 101);
        }
        if (str2.charAt(0) == '?' || str2.charAt(0) == '@') {
            throw new C8914b("Top level name must not be a qualifier", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        if (str2.indexOf(47) >= 0 || str2.indexOf(91) >= 0) {
            throw new C8914b("Top level name must be simple", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        C0726b0 c0726b0 = AbstractC8915c.f37108a;
        String strM2236V = c0726b0.m2236V(str);
        if (strM2236V == null) {
            throw new C8914b("Unregistered schema namespace URI", 101);
        }
        int iIndexOf = str2.indexOf(58);
        if (iIndexOf < 0) {
            m21224c(str2);
            return strM2236V.concat(str2);
        }
        m21224c(str2.substring(0, iIndexOf));
        m21224c(str2.substring(iIndexOf));
        String strSubstring = str2.substring(0, iIndexOf + 1);
        String strM2236V2 = c0726b0.m2236V(str);
        if (strM2236V2 == null) {
            throw new C8914b("Unknown schema namespace prefix", 101);
        }
        if (strSubstring.equals(strM2236V2)) {
            return str2;
        }
        throw new C8914b("Schema namespace URI and prefix mismatch", 101);
    }
}
