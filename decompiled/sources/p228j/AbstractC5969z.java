package p228j;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.Locale;
import p603z3.AbstractC12985c;
import p603z3.C12986d;
import p603z3.C12987e;

/* JADX INFO: renamed from: j.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5969z {
    /* JADX INFO: renamed from: a */
    public static void m13675a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    /* JADX INFO: renamed from: b */
    public static C12986d m13676b(Configuration configuration) {
        String languageTags = configuration.getLocales().toLanguageTags();
        if (languageTags != null) {
            C12986d c12986d = C12986d.f47996b;
            if (!languageTags.isEmpty()) {
                String[] strArrSplit = languageTags.split(",", -1);
                int length = strArrSplit.length;
                Locale[] localeArr = new Locale[length];
                for (int i11 = 0; i11 < length; i11++) {
                    String str = strArrSplit[i11];
                    int i12 = AbstractC12985c.f47995a;
                    localeArr[i11] = Locale.forLanguageTag(str);
                }
                return new C12986d(new C12987e(new LocaleList(localeArr)));
            }
        }
        return C12986d.f47996b;
    }

    /* JADX INFO: renamed from: c */
    public static void m13677c(C12986d c12986d) {
        LocaleList.setDefault(LocaleList.forLanguageTags(c12986d.f47997a.f47998a.toLanguageTags()));
    }

    /* JADX INFO: renamed from: d */
    public static void m13678d(Configuration configuration, C12986d c12986d) {
        configuration.setLocales(LocaleList.forLanguageTags(c12986d.f47997a.f47998a.toLanguageTags()));
    }
}
