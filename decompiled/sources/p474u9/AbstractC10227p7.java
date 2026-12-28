package p474u9;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: u9.p7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10227p7 {
    /* JADX INFO: renamed from: a */
    public static String m19490a(String str) {
        String[] strArrSplit = Application.getProcessName().split(":", 2);
        if (strArrSplit.length != 2) {
            return str;
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, "_");
        sbM8500q.append(strArrSplit[1]);
        return sbM8500q.toString();
    }

    /* JADX INFO: renamed from: b */
    public static SharedPreferences m19491b(Context context) {
        return context.getSharedPreferences(m19490a("SamsungAnalyticsPrefs"), 0);
    }
}
