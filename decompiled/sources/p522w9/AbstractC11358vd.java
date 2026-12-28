package p522w9;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;

/* JADX INFO: renamed from: w9.vd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11358vd {

    /* JADX INFO: renamed from: a */
    public static String f44229a;

    /* JADX INFO: renamed from: b */
    public static PackageInfo f44230b;

    /* JADX INFO: renamed from: a */
    public static int m20604a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.sec.android.diagmonagent", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("DIAGMON_SDK", "DMA Client is not exist");
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m20605b(Context context) {
        if (f44229a == null) {
            PackageInfo packageInfoM20606c = m20606c(context);
            if (packageInfoM20606c != null) {
                f44229a = packageInfoM20606c.versionName;
            } else {
                f44229a = "";
            }
        }
        return f44229a;
    }

    /* JADX INFO: renamed from: c */
    public static PackageInfo m20606c(Context context) {
        if (f44230b == null) {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                try {
                    f44230b = packageManager.getPackageInfo(packageName, SpenSettingSelectionInfo.FIND_TYPE_WEB);
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("DIAGMON_SDK", packageName + " is not found");
                }
            }
        }
        return f44230b;
    }
}
