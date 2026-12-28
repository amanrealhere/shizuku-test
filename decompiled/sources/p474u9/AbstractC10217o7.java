package p474u9;

import android.os.Build;
import android.util.Log;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: u9.o7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10217o7 {
    /* JADX INFO: renamed from: a */
    public static void m19475a(String str) {
        Log.d("SamsungAnalytics605079", str);
    }

    /* JADX INFO: renamed from: b */
    public static void m19476b(String str, String str2) {
        m19475a("[" + str + "] " + str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m19477c(String str) {
        Log.e("SamsungAnalytics605079", str);
    }

    /* JADX INFO: renamed from: d */
    public static void m19478d(String str) {
        if (Build.TYPE.equals("user")) {
            return;
        }
        AbstractC0073a.m145A("[DEBUG ONLY] ", str, "SamsungAnalytics605079");
    }

    /* JADX INFO: renamed from: e */
    public static void m19479e(Class cls, Exception exc) {
        Log.w("SamsungAnalytics605079", "[" + cls.getSimpleName() + "] " + exc.getClass().getSimpleName() + " " + exc.getMessage());
    }

    /* JADX INFO: renamed from: f */
    public static void m19480f(String str) {
        Log.i("SamsungAnalytics605079", str);
    }

    /* JADX INFO: renamed from: g */
    public static void m19481g(String str) {
        Log.e("SamsungAnalytics605079", "[LOGWING]" + str);
    }

    /* JADX INFO: renamed from: h */
    public static void m19482h(String str) {
        Log.w("SamsungAnalytics605079", "[LOGWING]" + str);
    }
}
