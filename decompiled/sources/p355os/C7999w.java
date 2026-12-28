package p355os;

import com.samsung.android.scs.p069ai.sdkcommon.ResultCode;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: os.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C7999w implements Comparable {

    /* JADX INFO: renamed from: H */
    public static final C7999w f33913H;

    /* JADX INFO: renamed from: L */
    public static final C7999w f33914L;

    /* JADX INFO: renamed from: M */
    public static final C7999w f33915M;

    /* JADX INFO: renamed from: Q */
    public static final C7999w f33916Q;

    /* JADX INFO: renamed from: X */
    public static final C7999w f33917X;

    /* JADX INFO: renamed from: Y */
    public static final List f33918Y;

    /* JADX INFO: renamed from: c */
    public static final C7999w f33919c;

    /* JADX INFO: renamed from: d */
    public static final C7999w f33920d;

    /* JADX INFO: renamed from: e */
    public static final C7999w f33921e;

    /* JADX INFO: renamed from: f */
    public static final C7999w f33922f;

    /* JADX INFO: renamed from: s */
    public static final C7999w f33923s;

    /* JADX INFO: renamed from: a */
    public final int f33924a;

    /* JADX INFO: renamed from: b */
    public final String f33925b;

    static {
        C7999w c7999w = new C7999w(100, "Continue");
        f33919c = c7999w;
        C7999w c7999w2 = new C7999w(101, "Switching Protocols");
        f33920d = c7999w2;
        C7999w c7999w3 = new C7999w(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, "Processing");
        C7999w c7999w4 = new C7999w(200, "OK");
        C7999w c7999w5 = new C7999w(201, "Created");
        C7999w c7999w6 = new C7999w(202, "Accepted");
        C7999w c7999w7 = new C7999w(203, "Non-Authoritative Information");
        C7999w c7999w8 = new C7999w(204, "No Content");
        f33921e = c7999w8;
        C7999w c7999w9 = new C7999w(205, "Reset Content");
        C7999w c7999w10 = new C7999w(206, "Partial Content");
        C7999w c7999w11 = new C7999w(207, "Multi-Status");
        C7999w c7999w12 = new C7999w(300, "Multiple Choices");
        C7999w c7999w13 = new C7999w(ResultCode.RESULT_TERMS_NOT_ACCEPTED, "Moved Permanently");
        f33922f = c7999w13;
        C7999w c7999w14 = new C7999w(302, "Found");
        f33923s = c7999w14;
        C7999w c7999w15 = new C7999w(303, "See Other");
        f33913H = c7999w15;
        C7999w c7999w16 = new C7999w(304, "Not Modified");
        f33914L = c7999w16;
        C7999w c7999w17 = new C7999w(305, "Use Proxy");
        C7999w c7999w18 = new C7999w(306, "Switch Proxy");
        C7999w c7999w19 = new C7999w(307, "Temporary Redirect");
        f33915M = c7999w19;
        C7999w c7999w20 = new C7999w(308, "Permanent Redirect");
        f33916Q = c7999w20;
        C7999w c7999w21 = new C7999w(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, "Bad Request");
        C7999w c7999w22 = new C7999w(401, "Unauthorized");
        C7999w c7999w23 = new C7999w(402, "Payment Required");
        C7999w c7999w24 = new C7999w(403, "Forbidden");
        C7999w c7999w25 = new C7999w(404, "Not Found");
        C7999w c7999w26 = new C7999w(405, "Method Not Allowed");
        C7999w c7999w27 = new C7999w(406, "Not Acceptable");
        C7999w c7999w28 = new C7999w(407, "Proxy Authentication Required");
        C7999w c7999w29 = new C7999w(408, "Request Timeout");
        C7999w c7999w30 = new C7999w(409, "Conflict");
        C7999w c7999w31 = new C7999w(410, "Gone");
        C7999w c7999w32 = new C7999w(411, "Length Required");
        C7999w c7999w33 = new C7999w(412, "Precondition Failed");
        C7999w c7999w34 = new C7999w(413, "Payload Too Large");
        C7999w c7999w35 = new C7999w(414, "Request-URI Too Long");
        C7999w c7999w36 = new C7999w(415, "Unsupported Media Type");
        C7999w c7999w37 = new C7999w(416, "Requested Range Not Satisfiable");
        C7999w c7999w38 = new C7999w(417, "Expectation Failed");
        f33917X = c7999w38;
        List listM15780j = AbstractC7333p.m15780j(c7999w, c7999w2, c7999w3, c7999w4, c7999w5, c7999w6, c7999w7, c7999w8, c7999w9, c7999w10, c7999w11, c7999w12, c7999w13, c7999w14, c7999w15, c7999w16, c7999w17, c7999w18, c7999w19, c7999w20, c7999w21, c7999w22, c7999w23, c7999w24, c7999w25, c7999w26, c7999w27, c7999w28, c7999w29, c7999w30, c7999w31, c7999w32, c7999w33, c7999w34, c7999w35, c7999w36, c7999w37, c7999w38, new C7999w(422, "Unprocessable Entity"), new C7999w(423, "Locked"), new C7999w(424, "Failed Dependency"), new C7999w(425, "Too Early"), new C7999w(426, "Upgrade Required"), new C7999w(429, "Too Many Requests"), new C7999w(431, "Request Header Fields Too Large"), new C7999w(500, "Internal Server Error"), new C7999w(501, "Not Implemented"), new C7999w(502, "Bad Gateway"), new C7999w(503, "Service Unavailable"), new C7999w(504, "Gateway Timeout"), new C7999w(505, "HTTP Version Not Supported"), new C7999w(506, "Variant Also Negotiates"), new C7999w(507, "Insufficient Storage"));
        f33918Y = listM15780j;
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(listM15780j, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : listM15780j) {
            linkedHashMap.put(Integer.valueOf(((C7999w) obj).f33924a), obj);
        }
    }

    public C7999w(int i11, String description) {
        AbstractC6405j.m14278f(description, "description");
        this.f33924a = i11;
        this.f33925b = description;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C7999w other = (C7999w) obj;
        AbstractC6405j.m14278f(other, "other");
        return this.f33924a - other.f33924a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C7999w) && ((C7999w) obj).f33924a == this.f33924a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33924a);
    }

    public final String toString() {
        return this.f33924a + ' ' + this.f33925b;
    }
}
