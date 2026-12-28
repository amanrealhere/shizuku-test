package p522w9;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: w9.mf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11192mf {

    /* JADX INFO: renamed from: a */
    public static Boolean f44022a;

    /* JADX INFO: renamed from: b */
    public static Boolean f44023b;

    /* JADX INFO: renamed from: c */
    public static Boolean f44024c;

    /* JADX INFO: renamed from: d */
    public static Boolean f44025d;

    /* JADX INFO: renamed from: a */
    public static boolean m20491a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f44022a == null) {
            f44022a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f44022a.booleanValue();
        if (f44023b == null) {
            f44023b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f44023b.booleanValue();
    }
}
