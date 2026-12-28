package p410qz;

import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: qz.w1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8803w1 {

    /* JADX INFO: renamed from: a */
    public static final Locale f36743a;

    static {
        Locale locale;
        new HashMap();
        if ("en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
            locale = Locale.getDefault();
        } else {
            Locale[] availableLocales = Locale.getAvailableLocales();
            for (int i11 = 0; i11 != availableLocales.length; i11++) {
                if ("en".equalsIgnoreCase(availableLocales[i11].getLanguage())) {
                    locale = availableLocales[i11];
                }
            }
            locale = Locale.getDefault();
        }
        f36743a = locale;
    }
}
