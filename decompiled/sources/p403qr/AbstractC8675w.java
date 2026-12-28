package p403qr;

import p578y9.AbstractC12562of;

/* JADX INFO: renamed from: qr.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8675w {

    /* JADX INFO: renamed from: a */
    public static final boolean f36478a = m17843a("GRPC_ENABLE_RFC3986_URIS", true);

    /* JADX INFO: renamed from: a */
    public static boolean m17843a(String str, boolean z9) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (z9) {
            return AbstractC12562of.m22086a(strTrim) || Boolean.parseBoolean(strTrim);
        }
        return !AbstractC12562of.m22086a(strTrim) && Boolean.parseBoolean(strTrim);
    }
}
