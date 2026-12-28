package p491v;

import android.os.LocaleList;
import android.widget.TextView;

/* JADX INFO: renamed from: v.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10572p0 {
    /* JADX INFO: renamed from: a */
    public static LocaleList m19856a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m19857b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
