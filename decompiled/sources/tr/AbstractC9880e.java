package tr;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import md.C7247b;
import p227iz.C5909j;

/* JADX INFO: renamed from: tr.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9880e {

    /* JADX INFO: renamed from: a */
    public static final C5909j f40523a;

    /* JADX INFO: renamed from: b */
    public static final C9877b[] f40524b;

    /* JADX INFO: renamed from: c */
    public static final Map f40525c;

    static {
        C5909j c5909j = C5909j.f26513d;
        f40523a = C7247b.m15586B(":");
        C9877b c9877b = new C9877b(C9877b.f40506h, "");
        C5909j c5909j2 = C9877b.f40503e;
        C9877b c9877b2 = new C9877b(c5909j2, "GET");
        C9877b c9877b3 = new C9877b(c5909j2, "POST");
        C5909j c5909j3 = C9877b.f40504f;
        C9877b c9877b4 = new C9877b(c5909j3, "/");
        C9877b c9877b5 = new C9877b(c5909j3, "/index.html");
        C5909j c5909j4 = C9877b.f40505g;
        C9877b c9877b6 = new C9877b(c5909j4, "http");
        C9877b c9877b7 = new C9877b(c5909j4, "https");
        C5909j c5909j5 = C9877b.f40502d;
        C9877b[] c9877bArr = {c9877b, c9877b2, c9877b3, c9877b4, c9877b5, c9877b6, c9877b7, new C9877b(c5909j5, "200"), new C9877b(c5909j5, "204"), new C9877b(c5909j5, "206"), new C9877b(c5909j5, "304"), new C9877b(c5909j5, "400"), new C9877b(c5909j5, "404"), new C9877b(c5909j5, "500"), new C9877b("accept-charset", ""), new C9877b("accept-encoding", "gzip, deflate"), new C9877b("accept-language", ""), new C9877b("accept-ranges", ""), new C9877b("accept", ""), new C9877b("access-control-allow-origin", ""), new C9877b("age", ""), new C9877b("allow", ""), new C9877b("authorization", ""), new C9877b("cache-control", ""), new C9877b("content-disposition", ""), new C9877b("content-encoding", ""), new C9877b("content-language", ""), new C9877b("content-length", ""), new C9877b("content-location", ""), new C9877b("content-range", ""), new C9877b("content-type", ""), new C9877b("cookie", ""), new C9877b("date", ""), new C9877b("etag", ""), new C9877b("expect", ""), new C9877b("expires", ""), new C9877b("from", ""), new C9877b("host", ""), new C9877b("if-match", ""), new C9877b("if-modified-since", ""), new C9877b("if-none-match", ""), new C9877b("if-range", ""), new C9877b("if-unmodified-since", ""), new C9877b("last-modified", ""), new C9877b("link", ""), new C9877b("location", ""), new C9877b("max-forwards", ""), new C9877b("proxy-authenticate", ""), new C9877b("proxy-authorization", ""), new C9877b("range", ""), new C9877b("referer", ""), new C9877b(ExtensionConst.VALUE_SCS_OP_REFRESH, ""), new C9877b("retry-after", ""), new C9877b("server", ""), new C9877b("set-cookie", ""), new C9877b("strict-transport-security", ""), new C9877b("transfer-encoding", ""), new C9877b("user-agent", ""), new C9877b("vary", ""), new C9877b("via", ""), new C9877b("www-authenticate", "")};
        f40524b = c9877bArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i11 = 0; i11 < 61; i11++) {
            if (!linkedHashMap.containsKey(c9877bArr[i11].f40507a)) {
                linkedHashMap.put(c9877bArr[i11].f40507a, Integer.valueOf(i11));
            }
        }
        f40525c = Collections.unmodifiableMap(linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public static void m19112a(C5909j c5909j) throws IOException {
        int iMo13546c = c5909j.mo13546c();
        for (int i11 = 0; i11 < iMo13546c; i11++) {
            byte bMo13549f = c5909j.mo13549f(i11);
            if (bMo13549f >= 65 && bMo13549f <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c5909j.m13554l()));
            }
        }
    }
}
