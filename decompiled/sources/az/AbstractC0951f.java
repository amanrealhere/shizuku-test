package az;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import mu.C7339v;
import okhttp3.Response;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p227iz.C5909j;
import p513vy.AbstractC10855c;
import p513vy.C10853b;
import p513vy.C10873l;
import p513vy.C10880s;
import p513vy.C10882u;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12595qc;

/* JADX INFO: renamed from: az.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0951f {
    static {
        C5909j c5909j = C5909j.f26513d;
        C7247b.m15586B("\"\\");
        C7247b.m15586B("\t ,=");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m2494a(Response response) {
        if (AbstractC6405j.m14274b((String) response.f32775a.f42934b, "HEAD")) {
            return false;
        }
        int i11 = response.f32778d;
        return (((i11 >= 100 && i11 < 200) || i11 == 204 || i11 == 304) && AbstractC11571b.m20831k(response) == -1 && !"chunked".equalsIgnoreCase(Response.m16615a("Transfer-Encoding", response))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006b A[PHI: r4
      0x006b: PHI (r4v2 int) = (r4v1 int), (r4v1 int), (r4v1 int), (r4v1 int), (r4v14 int) binds: [B:8:0x0049, B:11:0x0054, B:14:0x005c, B:17:0x0069, B:97:0x01bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m2495b(C10853b c10853b, C10882u url, C10880s headers) {
        List listUnmodifiableList;
        C10873l c10873l;
        long j11;
        AbstractC6405j.m14278f(c10853b, "<this>");
        AbstractC6405j.m14278f(url, "url");
        AbstractC6405j.m14278f(headers, "headers");
        if (c10853b == C10853b.f43221b) {
            return;
        }
        Pattern pattern = C10873l.f43291j;
        List listM20265l = headers.m20265l("Set-Cookie");
        int size = listM20265l.size();
        int i11 = 0;
        ArrayList arrayList = null;
        for (int i12 = 0; i12 < size; i12++) {
            String setCookie = (String) listM20265l.get(i12);
            AbstractC6405j.m14278f(setCookie, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c11 = ';';
            int iM20828h = AbstractC11571b.m20828h(setCookie, ';', i11, i11, 6);
            char c12 = '=';
            int iM20828h2 = AbstractC11571b.m20828h(setCookie, '=', i11, iM20828h, 2);
            if (iM20828h2 == iM20828h) {
                c10873l = null;
                break;
            }
            String strM20846z = AbstractC11571b.m20846z(i11, iM20828h2, setCookie);
            if (strM20846z.length() == 0 || AbstractC11571b.m20833m(strM20846z) != -1) {
                c10873l = null;
                break;
            }
            String strM20846z2 = AbstractC11571b.m20846z(iM20828h2 + 1, iM20828h, setCookie);
            if (AbstractC11571b.m20833m(strM20846z2) != -1) {
                c10873l = null;
                break;
            }
            int i13 = iM20828h + 1;
            int length = setCookie.length();
            int i14 = i11;
            int i15 = i14;
            int i16 = i15;
            long j12 = -1;
            long jM20243i = 253402300799999L;
            String str = null;
            String str2 = null;
            boolean z9 = true;
            while (true) {
                if (i13 >= length) {
                    if (j12 == Long.MIN_VALUE) {
                        j11 = Long.MIN_VALUE;
                    } else if (j12 != -1) {
                        long j13 = jCurrentTimeMillis + (j12 <= 9223372036854775L ? j12 * ((long) 1000) : Long.MAX_VALUE);
                        j11 = (j13 < jCurrentTimeMillis || j13 > 253402300799999L) ? 253402300799999L : j13;
                    } else {
                        j11 = jM20243i;
                    }
                    String str3 = url.f43334d;
                    if (str2 != null) {
                        if (AbstractC6405j.m14274b(str3, str2) || (AbstractC12172v.m21686g(str3, str2, false) && str3.charAt((str3.length() - str2.length()) - 1) == '.' && !AbstractC11571b.f44695f.m21642d(str3))) {
                        }
                        i11 = 0;
                        c10873l = null;
                        break;
                    }
                    str2 = str3;
                    if (str3.length() != str2.length() && PublicSuffixDatabase.f32784g.m16619a(str2) == null) {
                        i11 = 0;
                        c10873l = null;
                        break;
                    }
                    String strSubstring = "/";
                    i11 = 0;
                    if (str == null || !AbstractC12172v.m21694o(str, "/", false)) {
                        String strM20271b = url.m20271b();
                        int iM21651F = AbstractC12165o.m21651F(strM20271b, '/', 0, 6);
                        if (iM21651F != 0) {
                            strSubstring = strM20271b.substring(0, iM21651F);
                            AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        }
                        str = strSubstring;
                    }
                    c10873l = new C10873l(strM20846z, strM20846z2, j11, str2, str, i16, i14, i15, z9);
                    break;
                }
                int iM20827g = AbstractC11571b.m20827g(setCookie, c11, i13, length);
                int iM20827g2 = AbstractC11571b.m20827g(setCookie, c12, i13, iM20827g);
                String strM20846z3 = AbstractC11571b.m20846z(i13, iM20827g2, setCookie);
                String strM20846z4 = iM20827g2 < iM20827g ? AbstractC11571b.m20846z(iM20827g2 + 1, iM20827g, setCookie) : "";
                if (strM20846z3.equalsIgnoreCase("expires")) {
                    try {
                        jM20243i = AbstractC10855c.m20243i(strM20846z4.length(), strM20846z4);
                        i15 = 1;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (strM20846z3.equalsIgnoreCase("max-age")) {
                    try {
                        j12 = Long.parseLong(strM20846z4);
                        if (j12 <= 0) {
                            j12 = Long.MIN_VALUE;
                        }
                    } catch (NumberFormatException e2) {
                        Pattern patternCompile = Pattern.compile("-?\\d+");
                        AbstractC6405j.m14277e(patternCompile, "compile(...)");
                        if (!patternCompile.matcher(strM20846z4).matches()) {
                            throw e2;
                        }
                        j12 = AbstractC12172v.m21694o(strM20846z4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                    }
                    i15 = 1;
                } else if (strM20846z3.equalsIgnoreCase("domain")) {
                    if (AbstractC12172v.m21686g(strM20846z4, ".", false)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strM22125b = AbstractC12595qc.m22125b(AbstractC12165o.m21655J(strM20846z4, "."));
                    if (strM22125b == null) {
                        throw new IllegalArgumentException();
                    }
                    str2 = strM22125b;
                    z9 = false;
                } else if (strM20846z3.equalsIgnoreCase("path")) {
                    str = strM20846z4;
                } else if (strM20846z3.equalsIgnoreCase("secure")) {
                    i16 = 1;
                } else if (strM20846z3.equalsIgnoreCase("httponly")) {
                    i14 = 1;
                }
                i13 = iM20827g + 1;
                c11 = ';';
                c12 = '=';
            }
            if (c10873l != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c10873l);
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            AbstractC6405j.m14277e(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
        } else {
            listUnmodifiableList = C7339v.f30921a;
        }
        listUnmodifiableList.isEmpty();
    }
}
