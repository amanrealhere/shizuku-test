package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.C12163m;
import p566xx.InterfaceC12160j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/TimeOnlyParser;", "", "<init>", "()V", "", "dateString", "Lxx/j;", "isMatch", "(Ljava/lang/String;)Lxx/j;", "", "groups", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "parse", "(Ljava/util/List;)Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "Lxx/m;", "TIME_ONLY_REGEX", "Lxx/m;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TimeOnlyParser {
    private final C12163m TIME_ONLY_REGEX = new C12163m("^(\\d{1,2}):(\\d{1,2})(?::(\\d{1,2}))?\\s*(AM|PM|am|pm)?$");

    public final InterfaceC12160j isMatch(String dateString) {
        AbstractC6405j.m14278f(dateString, "dateString");
        return this.TIME_ONLY_REGEX.m21641b(AbstractC12165o.m21669X(dateString).toString());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    public final ParsedDate parse(List<String> groups) {
        Object objM20541a;
        int i11;
        int i12;
        AbstractC6405j.m14278f(groups, "groups");
        try {
            String str = groups.get(1);
            AbstractC6405j.m14277e(str, "get(...)");
            int i13 = Integer.parseInt(str);
            String str2 = groups.get(2);
            AbstractC6405j.m14277e(str2, "get(...)");
            int i14 = Integer.parseInt(str2);
            if (groups.size() > 3) {
                String str3 = groups.get(3);
                AbstractC6405j.m14277e(str3, "get(...)");
                if (str3.length() > 0) {
                    String str4 = groups.get(3);
                    AbstractC6405j.m14277e(str4, "get(...)");
                    i11 = Integer.parseInt(str4);
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            String str5 = groups.size() > 4 ? groups.get(4) : null;
            if (str5 != null) {
                String upperCase = str5.toUpperCase(Locale.ROOT);
                AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                boolean zEquals = upperCase.equals("PM");
                if (zEquals && i13 < 12) {
                    i13 += 12;
                } else if (!zEquals && i13 == 12) {
                    i12 = 0;
                }
                i12 = i13;
            } else {
                i12 = i13;
            }
            if (i12 >= 0 && i12 <= 23 && i14 >= 0 && i14 <= 59 && i11 >= 0 && i11 <= 59) {
                LocalDate localDateNow = LocalDate.now();
                LocalDateTime localDateTimeOf = LocalDateTime.of(localDateNow.getYear(), localDateNow.getMonth(), localDateNow.getDayOfMonth(), i12, i14, i11);
                AbstractC6405j.m14277e(localDateTimeOf, "of(...)");
                objM20541a = new ParsedDate(localDateTimeOf, false, false, false, true);
                return (ParsedDate) (objM20541a instanceof C6864m ? null : objM20541a);
            }
            return null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
    }
}
