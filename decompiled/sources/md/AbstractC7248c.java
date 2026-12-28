package md;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import p009a8.C0175j;

/* JADX INFO: renamed from: md.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7248c {

    /* JADX INFO: renamed from: a */
    public static final C0175j f30710a = new C0175j("CommonUtils", "", 1);

    /* JADX INFO: renamed from: a */
    public static String m15597a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e2) {
            String strConcat = "Exception thrown when trying to get app version ".concat(e2.toString());
            C0175j c0175j = f30710a;
            if (!Log.isLoggable(c0175j.f505b, 6)) {
                return "";
            }
            Log.e("CommonUtils", c0175j.m408a(strConcat));
            return "";
        }
    }
}
