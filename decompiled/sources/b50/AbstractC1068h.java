package b50;

import java.security.AccessControlException;
import java.security.AccessController;
import java.util.Map;

/* JADX INFO: renamed from: b50.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1068h {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f4807a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static int m2667a(int i11, String str) {
        String strM2668b = m2668b(str);
        return strM2668b != null ? Integer.parseInt(strM2668b) : i11;
    }

    /* JADX INFO: renamed from: b */
    public static String m2668b(String str) {
        String str2;
        String str3 = (String) AccessController.doPrivileged(new C1067g(str, 0));
        if (str3 != null) {
            return str3;
        }
        Map map = (Map) f4807a.get();
        return (map == null || (str2 = (String) map.get(str)) == null) ? (String) AccessController.doPrivileged(new C1067g(str, 1)) : str2;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2669c(String str) {
        try {
            return m2671e(m2668b(str));
        } catch (AccessControlException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2670d(String str, boolean z9) {
        try {
            String strM2668b = m2668b(str);
            if (z9) {
                return m2671e(strM2668b);
            }
            return strM2668b != null && strM2668b.length() == 5 && (strM2668b.charAt(0) == 'f' || strM2668b.charAt(0) == 'F') && ((strM2668b.charAt(1) == 'a' || strM2668b.charAt(1) == 'A') && ((strM2668b.charAt(2) == 'l' || strM2668b.charAt(2) == 'L') && ((strM2668b.charAt(3) == 's' || strM2668b.charAt(3) == 'S') && (strM2668b.charAt(4) == 'e' || strM2668b.charAt(4) == 'E'))));
        } catch (AccessControlException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2671e(String str) {
        if (str == null || str.length() != 4) {
            return false;
        }
        return (str.charAt(0) == 't' || str.charAt(0) == 'T') && (str.charAt(1) == 'r' || str.charAt(1) == 'R') && ((str.charAt(2) == 'u' || str.charAt(2) == 'U') && (str.charAt(3) == 'e' || str.charAt(3) == 'E'));
    }
}
