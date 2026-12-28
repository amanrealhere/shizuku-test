package cz;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5909j;

/* JADX INFO: renamed from: cz.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3597g {

    /* JADX INFO: renamed from: a */
    public static final C3591d[] f19470a;

    /* JADX INFO: renamed from: b */
    public static final Map f19471b;

    static {
        C3591d c3591d = new C3591d(C3591d.f19445i, "");
        C5909j c5909j = C3591d.f19442f;
        C3591d c3591d2 = new C3591d(c5909j, "GET");
        C3591d c3591d3 = new C3591d(c5909j, "POST");
        C5909j c5909j2 = C3591d.f19443g;
        C3591d c3591d4 = new C3591d(c5909j2, "/");
        C3591d c3591d5 = new C3591d(c5909j2, "/index.html");
        C5909j c5909j3 = C3591d.f19444h;
        C3591d c3591d6 = new C3591d(c5909j3, "http");
        C3591d c3591d7 = new C3591d(c5909j3, "https");
        C5909j c5909j4 = C3591d.f19441e;
        C3591d[] c3591dArr = {c3591d, c3591d2, c3591d3, c3591d4, c3591d5, c3591d6, c3591d7, new C3591d(c5909j4, "200"), new C3591d(c5909j4, "204"), new C3591d(c5909j4, "206"), new C3591d(c5909j4, "304"), new C3591d(c5909j4, "400"), new C3591d(c5909j4, "404"), new C3591d(c5909j4, "500"), new C3591d("accept-charset", ""), new C3591d("accept-encoding", "gzip, deflate"), new C3591d("accept-language", ""), new C3591d("accept-ranges", ""), new C3591d("accept", ""), new C3591d("access-control-allow-origin", ""), new C3591d("age", ""), new C3591d("allow", ""), new C3591d("authorization", ""), new C3591d("cache-control", ""), new C3591d("content-disposition", ""), new C3591d("content-encoding", ""), new C3591d("content-language", ""), new C3591d("content-length", ""), new C3591d("content-location", ""), new C3591d("content-range", ""), new C3591d("content-type", ""), new C3591d("cookie", ""), new C3591d("date", ""), new C3591d("etag", ""), new C3591d("expect", ""), new C3591d("expires", ""), new C3591d("from", ""), new C3591d("host", ""), new C3591d("if-match", ""), new C3591d("if-modified-since", ""), new C3591d("if-none-match", ""), new C3591d("if-range", ""), new C3591d("if-unmodified-since", ""), new C3591d("last-modified", ""), new C3591d("link", ""), new C3591d("location", ""), new C3591d("max-forwards", ""), new C3591d("proxy-authenticate", ""), new C3591d("proxy-authorization", ""), new C3591d("range", ""), new C3591d("referer", ""), new C3591d(ExtensionConst.VALUE_SCS_OP_REFRESH, ""), new C3591d("retry-after", ""), new C3591d("server", ""), new C3591d("set-cookie", ""), new C3591d("strict-transport-security", ""), new C3591d("transfer-encoding", ""), new C3591d("user-agent", ""), new C3591d("vary", ""), new C3591d("via", ""), new C3591d("www-authenticate", "")};
        f19470a = c3591dArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i11 = 0; i11 < 61; i11++) {
            if (!linkedHashMap.containsKey(c3591dArr[i11].f19446a)) {
                linkedHashMap.put(c3591dArr[i11].f19446a, Integer.valueOf(i11));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC6405j.m14277e(mapUnmodifiableMap, "unmodifiableMap(result)");
        f19471b = mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: a */
    public static void m10837a(C5909j name) throws IOException {
        AbstractC6405j.m14278f(name, "name");
        int iMo13546c = name.mo13546c();
        for (int i11 = 0; i11 < iMo13546c; i11++) {
            byte bMo13549f = name.mo13549f(i11);
            if (65 <= bMo13549f && bMo13549f < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(name.m13554l()));
            }
        }
    }
}
