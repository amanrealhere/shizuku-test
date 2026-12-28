package p578y9;

import java.lang.reflect.Method;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.w0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12691w0 {
    /* JADX INFO: renamed from: a */
    public static String m22207a(String str) {
        Method methodM21106e = AbstractC11804m6.m21106e("android.os.SemSystemProperties", "get", String.class);
        if (methodM21106e != null) {
            Object objM21109h = AbstractC11804m6.m21109h(null, methodM21106e, str);
            if (objM21109h instanceof String) {
                return (String) objM21109h;
            }
        }
        return null;
    }
}
