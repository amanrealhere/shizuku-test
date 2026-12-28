package p545x9;

import android.os.Build;
import android.util.Log;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12691w0;

/* JADX INFO: renamed from: x9.j9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11771j9 {
    /* JADX INFO: renamed from: a */
    public static final int m21081a(String str) {
        String strM22207a;
        if (AbstractC12172v.m21687h(Build.TYPE, "user", true)) {
            return -1;
        }
        try {
            try {
                strM22207a = AbstractC12691w0.m22207a(str);
                if (strM22207a == null) {
                    return -1;
                }
                try {
                    if (strM22207a.length() == 0) {
                        return -1;
                    }
                    return Integer.parseInt(strM22207a);
                } catch (NumberFormatException unused) {
                    Log.w("SeslDebug", str + "Wrong property Value " + strM22207a);
                    return -1;
                }
            } catch (Exception e2) {
                Log.w("SeslDebug", str + "Can't check debug condition " + e2);
                return -1;
            }
        } catch (NumberFormatException unused2) {
            strM22207a = "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m21082b(String str) {
        if (!AbstractC12172v.m21687h(Build.TYPE, "user", true)) {
            try {
                String strM22207a = AbstractC12691w0.m22207a(str);
                if (strM22207a != null) {
                    return strM22207a.equals("1");
                }
            } catch (Exception e2) {
                Log.w("SeslDebug", str + "Can't check debug condition " + e2);
                return false;
            }
        }
        return false;
    }
}
