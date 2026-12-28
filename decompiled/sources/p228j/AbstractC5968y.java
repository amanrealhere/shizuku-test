package p228j;

import android.os.PowerManager;
import java.util.Locale;

/* JADX INFO: renamed from: j.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5968y {
    /* JADX INFO: renamed from: a */
    public static boolean m13673a(PowerManager powerManager) {
        return powerManager.isPowerSaveMode();
    }

    /* JADX INFO: renamed from: b */
    public static String m13674b(Locale locale) {
        return locale.toLanguageTag();
    }
}
