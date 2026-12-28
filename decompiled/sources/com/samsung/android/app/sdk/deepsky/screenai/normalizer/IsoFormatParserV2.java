package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nR\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/IsoFormatParserV2;", "", "<init>", "()V", "formatter", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "parse", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "dateTimeString", "", "parsePerfectString", "parseImperfectString", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class IsoFormatParserV2 {
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    public final ParsedDate parse(String dateTimeString) {
        AbstractC6405j.m14278f(dateTimeString, "dateTimeString");
        ParsedDate perfectString = parsePerfectString(dateTimeString);
        return perfectString == null ? parseImperfectString(dateTimeString) : perfectString;
    }

    public final ParsedDate parseImperfectString(String dateTimeString) {
        Object objM20541a;
        AbstractC6405j.m14278f(dateTimeString, "dateTimeString");
        try {
            LocalDateTime localDateTime = LocalDateTime.parse(LocalDate.now().getYear() + "-" + dateTimeString, this.formatter);
            AbstractC6405j.m14277e(localDateTime, "parse(...)");
            objM20541a = new ParsedDate(localDateTime, false, true, true, true);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (Result.m14262a(objM20541a) != null) {
            try {
                LocalDateTime localDateTime2 = LocalDateTime.parse(dateTimeString.concat("'T'00:00:00"), this.formatter);
                AbstractC6405j.m14277e(localDateTime2, "parse(...)");
                objM20541a = new ParsedDate(localDateTime2, true, true, true, false);
            } catch (Throwable th3) {
                objM20541a = AbstractC11267qe.m20541a(th3);
            }
        }
        if (Result.m14262a(objM20541a) != null) {
            try {
                LocalDateTime localDateTime3 = LocalDateTime.parse(LocalDate.now().getYear() + "-" + dateTimeString + "'T'00:00:00", this.formatter);
                AbstractC6405j.m14277e(localDateTime3, "parse(...)");
                objM20541a = new ParsedDate(localDateTime3, false, true, true, false);
            } catch (Throwable th4) {
                objM20541a = AbstractC11267qe.m20541a(th4);
            }
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (ParsedDate) objM20541a;
    }

    public final ParsedDate parsePerfectString(String dateTimeString) {
        Object objM20541a;
        String dateTimeString2 = dateTimeString;
        AbstractC6405j.m14278f(dateTimeString2, "dateTimeString");
        if (dateTimeString2.length() < 19) {
            return null;
        }
        String strSubstring = dateTimeString2.substring(0, 4);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        boolean zEqualsIgnoreCase = AbstractC12172v.m21691l(strSubstring, "0000", "YYYY", false).equalsIgnoreCase("YYYY");
        boolean z9 = !zEqualsIgnoreCase;
        String strSubstring2 = dateTimeString2.substring(5, 7);
        AbstractC6405j.m14277e(strSubstring2, "substring(...)");
        boolean zEqualsIgnoreCase2 = AbstractC12172v.m21691l(strSubstring2, "00", "MM", false).equalsIgnoreCase("MM");
        boolean z11 = !zEqualsIgnoreCase2;
        String strSubstring3 = dateTimeString2.substring(8, 10);
        AbstractC6405j.m14277e(strSubstring3, "substring(...)");
        boolean zEqualsIgnoreCase3 = AbstractC12172v.m21691l(strSubstring3, "00", "dd", false).equalsIgnoreCase("dd");
        boolean z12 = !zEqualsIgnoreCase3;
        String strSubstring4 = dateTimeString2.substring(11, 13);
        AbstractC6405j.m14277e(strSubstring4, "substring(...)");
        boolean zEqualsIgnoreCase4 = AbstractC12172v.m21691l(strSubstring4, "00", "HH", false).equalsIgnoreCase("HH");
        String strSubstring5 = dateTimeString2.substring(14, 16);
        AbstractC6405j.m14277e(strSubstring5, "substring(...)");
        boolean zEqualsIgnoreCase5 = AbstractC12172v.m21691l(strSubstring5, "00", "mm", false).equalsIgnoreCase("mm");
        String strSubstring6 = dateTimeString2.substring(17, 19);
        AbstractC6405j.m14277e(strSubstring6, "substring(...)");
        boolean zEqualsIgnoreCase6 = AbstractC12172v.m21691l(strSubstring6, "00", "ss", false).equalsIgnoreCase("ss");
        if (zEqualsIgnoreCase) {
            dateTimeString2 = AbstractC12165o.m21657L(0, 4, dateTimeString2, String.valueOf(LocalDateTime.now().getYear())).toString();
        }
        if (zEqualsIgnoreCase2) {
            dateTimeString2 = AbstractC12165o.m21657L(5, 7, dateTimeString2, "01").toString();
        }
        if (zEqualsIgnoreCase3) {
            dateTimeString2 = AbstractC12165o.m21657L(8, 10, dateTimeString2, "01").toString();
        }
        if (zEqualsIgnoreCase4) {
            dateTimeString2 = AbstractC12165o.m21657L(11, 13, dateTimeString2, "00").toString();
        }
        if (zEqualsIgnoreCase5) {
            dateTimeString2 = AbstractC12165o.m21657L(14, 16, dateTimeString2, "00").toString();
        }
        if (zEqualsIgnoreCase6) {
            dateTimeString2 = AbstractC12165o.m21657L(17, 19, dateTimeString2, "00").toString();
        }
        try {
            LocalDateTime localDateTime = LocalDateTime.parse(dateTimeString2, this.formatter);
            AbstractC6405j.m14277e(localDateTime, "parse(...)");
            objM20541a = new ParsedDate(localDateTime, z9, z11, z12, (zEqualsIgnoreCase4 && zEqualsIgnoreCase5) ? false : true);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        return (ParsedDate) (objM20541a instanceof C6864m ? null : objM20541a);
    }
}
