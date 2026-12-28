package p228j;

import android.app.LocaleManager;
import android.os.LocaleList;

/* JADX INFO: renamed from: j.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5962s {
    /* JADX INFO: renamed from: a */
    public static LocaleList m13668a(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    /* JADX INFO: renamed from: b */
    public static void m13669b(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }
}
