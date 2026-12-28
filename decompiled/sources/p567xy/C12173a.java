package p567xy;

import okhttp3.Response;
import p513vy.C10862f0;

/* JADX INFO: renamed from: xy.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12173a {
    /* JADX INFO: renamed from: a */
    public static final Response m21697a(Response response) {
        if ((response != null ? response.f32781s : null) == null) {
            return response;
        }
        C10862f0 c10862f0M16617e = response.m16617e();
        c10862f0M16617e.f43246g = null;
        return c10862f0M16617e.m20246a();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21698b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
