package p578y9;

import p457t9.C9778s;

/* JADX INFO: renamed from: y9.mg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12527mg {

    /* JADX INFO: renamed from: a */
    public static C9778s f46838a;

    /* JADX INFO: renamed from: a */
    public static synchronized C12491kg m22047a(String str) {
        C12491kg c12491kg;
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        byte b9 = (byte) (((byte) 1) | 2);
        if (b9 != 3) {
            StringBuilder sb2 = new StringBuilder();
            if ((b9 & 1) == 0) {
                sb2.append(" enableFirelog");
            }
            if ((b9 & 2) == 0) {
                sb2.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
        }
        C12384eg c12384eg = new C12384eg(str);
        synchronized (AbstractC12527mg.class) {
            try {
                if (f46838a == null) {
                    f46838a = new C9778s(5);
                }
                c12491kg = (C12491kg) f46838a.m15600c(c12384eg);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c12491kg;
        return c12491kg;
    }
}
