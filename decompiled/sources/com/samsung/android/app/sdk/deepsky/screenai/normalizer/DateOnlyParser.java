package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7333p;
import p500v9.C10736h;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.C12163m;
import p566xx.EnumC12164n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0002J$\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0010H\u0002R\u001c\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/DateOnlyParser;", "", "<init>", "()V", "FULL_DATE_FORMATTERS", "", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "MONTH_DATE_FORMATTERS", "parse", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "dateString", "", "normalizeSeparators", "input", "preserveTime", "", "tryParseDate", "Ljava/time/LocalDate;", "formatter", "isNoYearParsing", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DateOnlyParser {
    private final List<DateTimeFormatter> FULL_DATE_FORMATTERS;
    private final List<DateTimeFormatter> MONTH_DATE_FORMATTERS;

    public DateOnlyParser() {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yy MM dd");
        Locale locale = Locale.ENGLISH;
        this.FULL_DATE_FORMATTERS = AbstractC7333p.m15780j(dateTimeFormatterOfPattern, DateTimeFormatter.ofPattern("MMMM yy dd", locale), DateTimeFormatter.ofPattern("MMM yy dd", locale), DateTimeFormatter.ofPattern("yyMMdd"), DateTimeFormatter.ofPattern("yy MMdd"), DateTimeFormatter.ofPattern("yyMM dd"), DateTimeFormatter.ofPattern("yy M d"), DateTimeFormatter.ofPattern("MMM yy d", locale), DateTimeFormatter.ofPattern("MMMM yy d", locale), DateTimeFormatter.ofPattern("MMM d yy", locale), DateTimeFormatter.ofPattern("MMMM d yy", locale), DateTimeFormatter.ofPattern("yyM d"), DateTimeFormatter.ofPattern("yy Md"), DateTimeFormatter.ofPattern("yyM d"), DateTimeFormatter.ofPattern("MM dd yy"), DateTimeFormatter.ofPattern("MMdd yy"), DateTimeFormatter.ofPattern("MM ddyy"), DateTimeFormatter.ofPattern("MMddyy"), DateTimeFormatter.ofPattern("M dd yy"), DateTimeFormatter.ofPattern("M dd yyyy"), DateTimeFormatter.ofPattern("M d yy"), DateTimeFormatter.ofPattern("M d yyyy"), DateTimeFormatter.ofPattern("yyyy MM dd"), DateTimeFormatter.ofPattern("MMMM yyyy dd", locale), DateTimeFormatter.ofPattern("MMM yyyy dd", locale), DateTimeFormatter.ofPattern("yyyyMMdd"), DateTimeFormatter.ofPattern("yyyy MMdd"), DateTimeFormatter.ofPattern("yyyyMM dd"), DateTimeFormatter.ofPattern("yyyy M d"), DateTimeFormatter.ofPattern("MMM yyyy d", locale), DateTimeFormatter.ofPattern("MMMM yyyy d", locale), DateTimeFormatter.ofPattern("MMM d yyyy", locale), DateTimeFormatter.ofPattern("MMMM d yyyy", locale), DateTimeFormatter.ofPattern("yyyyM d"), DateTimeFormatter.ofPattern("yyyy Md"), DateTimeFormatter.ofPattern("yyyyM d"), DateTimeFormatter.ofPattern("MM dd yyyy"), DateTimeFormatter.ofPattern("MMdd yyyy"), DateTimeFormatter.ofPattern("MM ddyyyy"), DateTimeFormatter.ofPattern("MMddyyyy"), DateTimeFormatter.ISO_LOCAL_DATE);
        this.MONTH_DATE_FORMATTERS = AbstractC7333p.m15780j(DateTimeFormatter.ofPattern("yyyy MMdd"), DateTimeFormatter.ofPattern("yyyy MM dd"), DateTimeFormatter.ofPattern("yyyy Md"), DateTimeFormatter.ofPattern("yyyy M d"), DateTimeFormatter.ofPattern("yyyy MMM dd"), DateTimeFormatter.ofPattern("yyyy MMMd"), DateTimeFormatter.ofPattern("yyyy MMM d"), DateTimeFormatter.ofPattern("yyyy MMMM dd"), DateTimeFormatter.ofPattern("yyyy MMMMd"), DateTimeFormatter.ofPattern("yyyy MMMM d"));
    }

    private final String normalizeSeparators(String input, boolean preserveTime) {
        Pattern patternCompile = Pattern.compile("\\(.*\\)");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        String strM21643e = (preserveTime ? new C12163m("[./\\-,T가-힣\"']") : new C12163m("[./\\-,가-힣a-zA-Z\"']")).m21643e(strReplaceAll, " ");
        if (!preserveTime) {
            EnumC12164n option = EnumC12164n.IGNORE_CASE;
            AbstractC6405j.m14278f(option, "option");
            Pattern patternCompile2 = Pattern.compile("(\\d{1,2}:\\d{2}(:\\d{2})?(am|pm)?)", C10736h.m20068b(option.m21645a()));
            AbstractC6405j.m14277e(patternCompile2, "compile(...)");
            strM21643e = patternCompile2.matcher(strM21643e).replaceAll("");
            AbstractC6405j.m14277e(strM21643e, "replaceAll(...)");
        }
        Pattern patternCompile3 = Pattern.compile("\\s+");
        AbstractC6405j.m14277e(patternCompile3, "compile(...)");
        String strReplaceAll2 = patternCompile3.matcher(strM21643e).replaceAll(" ");
        AbstractC6405j.m14277e(strReplaceAll2, "replaceAll(...)");
        return AbstractC12165o.m21669X(strReplaceAll2).toString();
    }

    public static /* synthetic */ String normalizeSeparators$default(DateOnlyParser dateOnlyParser, String str, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        return dateOnlyParser.normalizeSeparators(str, z9);
    }

    private final LocalDate tryParseDate(String dateString, DateTimeFormatter formatter, boolean isNoYearParsing) {
        if (isNoYearParsing) {
            dateString = LocalDate.now().getYear() + " " + dateString;
        }
        try {
            LocalDate localDate = LocalDate.parse(dateString, formatter);
            return localDate.getYear() < 1000 ? localDate.plusYears(2000L) : localDate;
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ LocalDate tryParseDate$default(DateOnlyParser dateOnlyParser, String str, DateTimeFormatter dateTimeFormatter, boolean z9, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return dateOnlyParser.tryParseDate(str, dateTimeFormatter, z9);
    }

    public final ParsedDate parse(String dateString) {
        Object objM20541a;
        AbstractC6405j.m14278f(dateString, "dateString");
        try {
            String strNormalizeSeparators$default = normalizeSeparators$default(this, dateString, false, 2, null);
            Iterator<DateTimeFormatter> it = this.FULL_DATE_FORMATTERS.iterator();
            while (true) {
                if (!it.hasNext()) {
                    Iterator<DateTimeFormatter> it2 = this.MONTH_DATE_FORMATTERS.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            objM20541a = null;
                            break;
                        }
                        DateTimeFormatter next = it2.next();
                        AbstractC6405j.m14275c(next);
                        LocalDate localDateTryParseDate = tryParseDate(strNormalizeSeparators$default, next, true);
                        if (localDateTryParseDate != null) {
                            LocalDateTime localDateTimeAtTime = localDateTryParseDate.atTime(0, 0, 0);
                            AbstractC6405j.m14277e(localDateTimeAtTime, "atTime(...)");
                            objM20541a = new ParsedDate(localDateTimeAtTime, false, true, true, false);
                            break;
                        }
                    }
                } else {
                    DateTimeFormatter next2 = it.next();
                    AbstractC6405j.m14275c(next2);
                    LocalDate localDateTryParseDate$default = tryParseDate$default(this, strNormalizeSeparators$default, next2, false, 4, null);
                    if (localDateTryParseDate$default != null) {
                        LocalDateTime localDateTimeAtTime2 = localDateTryParseDate$default.atTime(0, 0, 0);
                        AbstractC6405j.m14277e(localDateTimeAtTime2, "atTime(...)");
                        objM20541a = new ParsedDate(localDateTimeAtTime2, true, true, true, false);
                        break;
                    }
                }
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        return (ParsedDate) (objM20541a instanceof C6864m ? null : objM20541a);
    }
}
