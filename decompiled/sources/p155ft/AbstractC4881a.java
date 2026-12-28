package p155ft;

import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ft.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4881a {

    /* JADX INFO: renamed from: a */
    public static final TimeZone f23307a = TimeZone.getTimeZone("GMT");

    /* JADX INFO: renamed from: a */
    public static final C4882b m12342a(Long l11) {
        Calendar calendar = Calendar.getInstance(f23307a, Locale.ROOT);
        AbstractC6405j.m14275c(calendar);
        if (l11 != null) {
            calendar.setTimeInMillis(l11.longValue());
        }
        int i11 = calendar.get(16) + calendar.get(15);
        int i12 = calendar.get(13);
        int i13 = calendar.get(12);
        int i14 = calendar.get(11);
        int i15 = (calendar.get(7) + 5) % 7;
        EnumC4886f.Companion.getClass();
        EnumC4886f enumC4886f = EnumC4886f.values()[i15];
        int i16 = calendar.get(5);
        int i17 = calendar.get(6);
        C4883c c4883c = EnumC4884d.Companion;
        int i18 = calendar.get(2);
        c4883c.getClass();
        return new C4882b(i12, i13, i14, enumC4886f, i16, i17, EnumC4884d.values()[i18], calendar.get(1), calendar.getTimeInMillis() + ((long) i11));
    }
}
