package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventParameter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import lu.C6867p;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7323g0;
import p426rm.C8956d;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12161k;
import p566xx.C12163m;
import p566xx.InterfaceC12160j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\t\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ%\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0015j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00162\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%J)\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020#2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010+J+\u0010-\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010#2\u0006\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020'2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J%\u00104\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010#2\b\u0010,\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b4\u00105J#\u00106\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010#2\b\u0010,\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b9\u0010:J)\u0010;\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\f¢\u0006\u0004\b;\u0010<J9\u0010;\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040?2\b\u0010=\u001a\u0004\u0018\u00010\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\u0006\u0010)\u001a\u00020\f¢\u0006\u0004\b;\u0010@JK\u0010;\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b2\b\u0010=\u001a\u0004\u0018\u00010\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010)\u001a\u00020\f¢\u0006\u0004\b;\u0010AR\u001c\u0010D\u001a\n C*\u0004\u0018\u00010B0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010F\u001a\n C*\u0004\u0018\u00010B0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010ER\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010IR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006N"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/DateNormalizer;", "", "<init>", "()V", "", EventParameter.FIELD_START_DATE, EventParameter.FIELD_END_DATE, "rRule", "Llu/p;", "alignPeriodCarrier", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Llu/p;", "dateTimeString", "Ljava/time/LocalDateTime;", "parseNormalized", "(Ljava/lang/String;)Ljava/time/LocalDateTime;", "until", "endOfDay", "normalizedStartDate", "normalizeRRule", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "body", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "parseRRule", "(Ljava/lang/String;)Ljava/util/LinkedHashMap;", "", "parts", "Ljava/time/LocalDate;", "start", "resolveRecurrenceBound", "(Ljava/util/Map;Ljava/time/LocalDate;)Ljava/time/LocalDate;", "bound", "parseRecurrenceUntil", "(Ljava/lang/String;Ljava/time/LocalDate;)Ljava/time/LocalDate;", "dateString", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "parse", "(Ljava/lang/String;)Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "parsedDate", "", "isEndTime", "nowDateTime", "fillPlaceHolder", "(Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;ZLjava/time/LocalDateTime;)Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "referenceDate", "fixYearMonth", "(Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;Ljava/time/LocalDateTime;)Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "", DateTimeParameter.FIELD_YEAR, "nowYear", "isBuddhistEra", "(II)Z", "fixHourMinuteSecond", "(Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;)Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "isEndDateValid", "(Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;)Z", "localDateTime", "formatToDateTime", "(Ljava/time/LocalDateTime;)Ljava/lang/String;", "normalize", "(Ljava/lang/String;ZLjava/time/LocalDateTime;)Ljava/lang/String;", "startDateString", "endDateString", "Lkotlin/Pair;", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)Lkotlin/Pair;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)Llu/p;", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "ISO_FORMATTER", "Ljava/time/format/DateTimeFormatter;", "UNTIL_FORMATTER", "Ljava/time/LocalTime;", "NO_START_TIME", "Ljava/time/LocalTime;", "NO_END_TIME", "Lxx/m;", "MONTH_DAY_REGEX", "Lxx/m;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DateNormalizer {
    private static final C12163m MONTH_DAY_REGEX;
    private static final LocalTime NO_END_TIME;
    private static final LocalTime NO_START_TIME;
    public static final DateNormalizer INSTANCE = new DateNormalizer();
    private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter UNTIL_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    static {
        LocalTime MIDNIGHT = LocalTime.MIDNIGHT;
        AbstractC6405j.m14277e(MIDNIGHT, "MIDNIGHT");
        NO_START_TIME = MIDNIGHT;
        LocalTime localTimeOf = LocalTime.of(23, 59, 59);
        AbstractC6405j.m14277e(localTimeOf, "of(...)");
        NO_END_TIME = localTimeOf;
        MONTH_DAY_REGEX = new C12163m("(\\d{2})\\D?(\\d{2})$");
    }

    private DateNormalizer() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    private final C6867p alignPeriodCarrier(String startDate, String endDate, String rRule) {
        DateNormalizer dateNormalizer;
        LocalDateTime normalized;
        String str;
        String upperCase;
        if (startDate == null || (normalized = (dateNormalizer = INSTANCE).parseNormalized(startDate)) == null) {
            return new C6867p(startDate, endDate, rRule);
        }
        String toDateTime = null;
        LocalDateTime normalized2 = endDate != null ? dateNormalizer.parseNormalized(endDate) : null;
        LinkedHashMap<String, String> rRule2 = rRule != null ? dateNormalizer.parseRRule(AbstractC12165o.m21655J(rRule, "RRULE:")) : null;
        boolean zM14274b = AbstractC6405j.m14274b(normalized.toLocalTime(), NO_START_TIME);
        if (rRule2 == null) {
            str = null;
        } else {
            String str2 = rRule2.get("FREQ");
            if (str2 != null) {
                upperCase = str2.toUpperCase(Locale.ROOT);
                AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
            } else {
                upperCase = null;
            }
            LinkedHashMap<String, String> linkedHashMap = (AbstractC6405j.m14274b(upperCase, "DAILY") && rRule2.get("BYDAY") == null) ? rRule2 : null;
            if (linkedHashMap == null || (str = linkedHashMap.get("UNTIL")) == null || str.length() != 8) {
                str = null;
            }
        }
        boolean z9 = normalized2 == null || (AbstractC6405j.m14274b(normalized2.toLocalDate(), normalized.toLocalDate()) && AbstractC6405j.m14274b(normalized2.toLocalTime(), NO_END_TIME));
        if (str != null && z9 && zM14274b) {
            LocalDateTime localDateTimeEndOfDay = endOfDay(str);
            return localDateTimeEndOfDay == null ? new C6867p(startDate, endDate, rRule) : new C6867p(startDate, formatToDateTime(localDateTimeEndOfDay), null);
        }
        boolean z11 = (normalized2 == null || AbstractC6405j.m14274b(normalized2.toLocalTime(), NO_END_TIME)) ? false : true;
        boolean z12 = normalized2 != null && AbstractC6405j.m14274b(normalized2.toLocalDate(), normalized.toLocalDate().plusDays(1L)) && normalized2.toLocalTime().compareTo(normalized.toLocalTime()) < 0;
        if (rRule2 != null || normalized2 == null || !normalized2.toLocalDate().isAfter(normalized.toLocalDate()) || zM14274b || !z11 || z12) {
            return new C6867p(startDate, endDate, rRule);
        }
        LocalTime localTime = normalized2.toLocalTime();
        if (AbstractC6405j.m14274b(localTime, normalized.toLocalTime())) {
            localTime = null;
        }
        if (localTime != null) {
            LocalDateTime localDateTimeAtTime = normalized.toLocalDate().atTime(localTime);
            AbstractC6405j.m14277e(localDateTimeAtTime, "atTime(...)");
            toDateTime = dateNormalizer.formatToDateTime(localDateTimeAtTime);
        }
        return new C6867p(startDate, toDateTime, AbstractC2834b.m8492i("FREQ=DAILY;UNTIL=", normalized2.format(UNTIL_FORMATTER)));
    }

    private final LocalDateTime endOfDay(String until) {
        Object objM20541a;
        try {
            String strSubstring = until.substring(0, 4);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            int i11 = Integer.parseInt(strSubstring);
            String strSubstring2 = until.substring(4, 6);
            AbstractC6405j.m14277e(strSubstring2, "substring(...)");
            int i12 = Integer.parseInt(strSubstring2);
            String strSubstring3 = until.substring(6, 8);
            AbstractC6405j.m14277e(strSubstring3, "substring(...)");
            objM20541a = LocalDate.of(i11, i12, Integer.parseInt(strSubstring3)).atTime(NO_END_TIME);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (LocalDateTime) objM20541a;
    }

    private final ParsedDate fillPlaceHolder(ParsedDate parsedDate, boolean isEndTime, LocalDateTime nowDateTime) {
        LocalDateTime localDateTime = parsedDate.getLocalDateTime();
        if (!parsedDate.getHasYear()) {
            localDateTime = localDateTime.withYear(nowDateTime.getYear());
            AbstractC6405j.m14277e(localDateTime, "withYear(...)");
        }
        if (!parsedDate.getHasMonth()) {
            if (!parsedDate.getHasYear()) {
                localDateTime = localDateTime.withMonth(nowDateTime.getMonthValue());
                AbstractC6405j.m14277e(localDateTime, "withMonth(...)");
            } else if (isEndTime) {
                localDateTime = localDateTime.withMonth(12);
                AbstractC6405j.m14277e(localDateTime, "withMonth(...)");
            } else {
                localDateTime = localDateTime.withMonth(1);
                AbstractC6405j.m14277e(localDateTime, "withMonth(...)");
            }
        }
        if (!parsedDate.getHasDay()) {
            if (!parsedDate.getHasYear() && !parsedDate.getHasMonth()) {
                localDateTime = localDateTime.withDayOfMonth(nowDateTime.getDayOfMonth());
                AbstractC6405j.m14277e(localDateTime, "withDayOfMonth(...)");
            } else if (isEndTime) {
                localDateTime = localDateTime.with(TemporalAdjusters.lastDayOfMonth());
                AbstractC6405j.m14277e(localDateTime, "with(...)");
            } else {
                localDateTime = localDateTime.with(TemporalAdjusters.firstDayOfMonth());
                AbstractC6405j.m14277e(localDateTime, "with(...)");
            }
        }
        if (!parsedDate.getHasHourMinute()) {
            if (!parsedDate.getHasYear() && !parsedDate.getHasMonth() && !parsedDate.getHasDay()) {
                return null;
            }
            if (isEndTime) {
                localDateTime = localDateTime.withHour(23).withMinute(59).withSecond(59);
                AbstractC6405j.m14277e(localDateTime, "withSecond(...)");
            } else {
                localDateTime = localDateTime.withHour(0).withMinute(0).withSecond(0);
                AbstractC6405j.m14277e(localDateTime, "withSecond(...)");
            }
        }
        return ParsedDate.copy$default(parsedDate, localDateTime, false, false, false, false, 30, null);
    }

    private final ParsedDate fixHourMinuteSecond(ParsedDate parsedDate, ParsedDate referenceDate) {
        if (parsedDate == null && referenceDate != null && !referenceDate.getHasHourMinute()) {
            LocalDateTime localDateTimeWithSecond = referenceDate.getLocalDateTime().withHour(23).withMinute(59).withSecond(59);
            AbstractC6405j.m14277e(localDateTimeWithSecond, "withSecond(...)");
            return ParsedDate.copy$default(referenceDate, localDateTimeWithSecond, false, false, false, false, 30, null);
        }
        if (parsedDate == null || parsedDate.getLocalDateTime().getHour() != 23 || parsedDate.getLocalDateTime().getMinute() != 59) {
            return parsedDate;
        }
        LocalDateTime localDateTimeWithSecond2 = parsedDate.getLocalDateTime().withSecond(59);
        AbstractC6405j.m14277e(localDateTimeWithSecond2, "withSecond(...)");
        return ParsedDate.copy$default(parsedDate, localDateTimeWithSecond2, false, false, false, false, 30, null);
    }

    private final ParsedDate fixYearMonth(ParsedDate parsedDate, ParsedDate referenceDate, LocalDateTime nowDateTime) {
        LocalDateTime localDateTime;
        LocalDateTime localDateTime2 = parsedDate.getLocalDateTime();
        if (isBuddhistEra(localDateTime2.getYear(), nowDateTime.getYear())) {
            localDateTime2 = localDateTime2.minusYears(543L);
            AbstractC6405j.m14277e(localDateTime2, "minusYears(...)");
        }
        if (referenceDate == null || (localDateTime = referenceDate.getLocalDateTime()) == null) {
            localDateTime = localDateTime2;
        }
        if (!parsedDate.getHasYear() && parsedDate.getHasMonth() && localDateTime.toLocalDate().compareTo((ChronoLocalDate) nowDateTime.toLocalDate()) < 0) {
            localDateTime2 = localDateTime2.plusYears(1L);
            AbstractC6405j.m14277e(localDateTime2, "plusYears(...)");
        }
        if (!parsedDate.getHasYear() && !parsedDate.getHasMonth() && parsedDate.getHasDay() && localDateTime.getDayOfMonth() < nowDateTime.getDayOfMonth()) {
            localDateTime2 = localDateTime2.plusMonths(1L);
            AbstractC6405j.m14277e(localDateTime2, "plusMonths(...)");
        }
        if (!parsedDate.getHasYear() && !parsedDate.getHasMonth() && !parsedDate.getHasDay() && parsedDate.getHasHourMinute() && localDateTime.toLocalTime().compareTo(nowDateTime.toLocalTime()) < 0) {
            localDateTime2 = localDateTime2.plusDays(1L);
            AbstractC6405j.m14277e(localDateTime2, "plusDays(...)");
        }
        return ParsedDate.copy$default(parsedDate, localDateTime2, false, false, false, false, 30, null);
    }

    private final String formatToDateTime(LocalDateTime localDateTime) {
        String str = localDateTime.format(ISO_FORMATTER);
        AbstractC6405j.m14277e(str, "format(...)");
        return str;
    }

    private final boolean isBuddhistEra(int year, int nowYear) {
        double d11 = nowYear;
        double d12 = year;
        return 488.7d + d11 <= d12 && d12 < d11 + 597.3000000000001d;
    }

    private final boolean isEndDateValid(ParsedDate parsedDate, ParsedDate referenceDate) {
        if (parsedDate != null && referenceDate != null && !parsedDate.getHasHourMinute() && referenceDate.getHasHourMinute()) {
            return false;
        }
        LocalDateTime localDateTime = parsedDate != null ? parsedDate.getLocalDateTime() : null;
        LocalDateTime localDateTime2 = referenceDate != null ? referenceDate.getLocalDateTime() : null;
        return (localDateTime2 == null || localDateTime == null || !localDateTime.isAfter(localDateTime2)) ? false : true;
    }

    private final String normalizeRRule(String rRule, String normalizedStartDate) {
        LocalDateTime normalized;
        LocalDate localDate;
        if (rRule != null) {
            String str = !AbstractC12165o.m21648C(rRule) ? rRule : null;
            if (str != null && normalizedStartDate != null && (normalized = INSTANCE.parseNormalized(normalizedStartDate)) != null && (localDate = normalized.toLocalDate()) != null) {
                String str2 = AbstractC12172v.m21694o(str, "RRULE:", true) ? "RRULE:" : "";
                LinkedHashMap<String, String> rRule2 = parseRRule(AbstractC12165o.m21655J(str, str2));
                LocalDate localDateResolveRecurrenceBound = resolveRecurrenceBound(rRule2, localDate);
                if (localDateResolveRecurrenceBound != null) {
                    rRule2.remove("UNTIL");
                    rRule2.remove("COUNT");
                    rRule2.put("UNTIL", localDateResolveRecurrenceBound.format(UNTIL_FORMATTER));
                    Set<Map.Entry<String, String>> setEntrySet = rRule2.entrySet();
                    AbstractC6405j.m14277e(setEntrySet, "<get-entries>(...)");
                    return AbstractC7332o.m15727O(setEntrySet, ";", str2, null, new C8956d(20), 28);
                }
            }
        }
        return rRule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence normalizeRRule$lambda$25(Map.Entry it) {
        AbstractC6405j.m14278f(it, "it");
        return it.getKey() + "=" + it.getValue();
    }

    private final ParsedDate parse(String dateString) {
        ParsedDate parsedDate;
        ParsedDate parsedDate2;
        ParsedDate parsedDate3 = new JsonFormatParser().parse(dateString);
        if (parsedDate3 != null) {
            return parsedDate3;
        }
        ParsedDate parsedDate4 = new IsoFormatParser().parse(dateString);
        if (parsedDate4 != null) {
            return parsedDate4;
        }
        ParsedDate parsedDate5 = new IsoFormatParserV2().parse(dateString);
        if (parsedDate5 != null) {
            return parsedDate5;
        }
        TimeOnlyParser timeOnlyParser = new TimeOnlyParser();
        InterfaceC12160j interfaceC12160jIsMatch = timeOnlyParser.isMatch(dateString);
        if (interfaceC12160jIsMatch != null && (parsedDate2 = timeOnlyParser.parse(((C12161k) interfaceC12160jIsMatch).m21635a())) != null) {
            return parsedDate2;
        }
        DateTimeParser dateTimeParser = new DateTimeParser();
        InterfaceC12160j interfaceC12160jIsMatch2 = dateTimeParser.isMatch(dateString);
        return (interfaceC12160jIsMatch2 == null || (parsedDate = dateTimeParser.parse(((C12161k) interfaceC12160jIsMatch2).m21635a())) == null) ? new DateOnlyParser().parse(dateString) : parsedDate;
    }

    private final LocalDateTime parseNormalized(String dateTimeString) {
        Object objM20541a;
        try {
            objM20541a = LocalDateTime.parse(dateTimeString, ISO_FORMATTER);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (LocalDateTime) objM20541a;
    }

    private final LinkedHashMap<String, String> parseRRule(String body) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        for (String str : AbstractC12165o.m21661P(body, new String[]{";"}, 6)) {
            String upperCase = AbstractC12165o.m21669X(AbstractC12165o.m21666U(str, "=", "")).toString().toUpperCase(Locale.ROOT);
            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
            if (upperCase.length() > 0) {
                linkedHashMap.put(upperCase, AbstractC12165o.m21669X(AbstractC12165o.m21664S(str, "=", "")).toString());
            }
        }
        return linkedHashMap;
    }

    private final LocalDate parseRecurrenceUntil(String bound, LocalDate start) {
        String strSubstring;
        Object objM20541a;
        int length = bound.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                strSubstring = bound;
                break;
            }
            if (!Character.isDigit(bound.charAt(i11))) {
                strSubstring = bound.substring(0, i11);
                AbstractC6405j.m14277e(strSubstring, "substring(...)");
                break;
            }
            i11++;
        }
        try {
            if (strSubstring.length() >= 8) {
                String strSubstring2 = strSubstring.substring(0, 4);
                AbstractC6405j.m14277e(strSubstring2, "substring(...)");
                int i12 = Integer.parseInt(strSubstring2);
                String strSubstring3 = strSubstring.substring(4, 6);
                AbstractC6405j.m14277e(strSubstring3, "substring(...)");
                int i13 = Integer.parseInt(strSubstring3);
                String strSubstring4 = strSubstring.substring(6, 8);
                AbstractC6405j.m14277e(strSubstring4, "substring(...)");
                objM20541a = LocalDate.of(i12, i13, Integer.parseInt(strSubstring4));
            } else {
                C12161k c12161kM21641b = MONTH_DAY_REGEX.m21641b(bound);
                if (c12161kM21641b == null) {
                    return null;
                }
                LocalDate localDateOf = LocalDate.of(start.getYear(), Integer.parseInt((String) ((C7323g0) c12161kM21641b.m21635a()).get(1)), Integer.parseInt((String) ((C7323g0) c12161kM21641b.m21635a()).get(2)));
                boolean zIsBefore = localDateOf.isBefore(start);
                objM20541a = localDateOf;
                if (zIsBefore) {
                    objM20541a = localDateOf.plusYears(1L);
                }
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        return (LocalDate) (objM20541a instanceof C6864m ? null : objM20541a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final LocalDate resolveRecurrenceBound(Map<String, String> parts, LocalDate start) {
        Integer numM21695p;
        int iIntValue;
        String upperCase;
        String str = parts.get("UNTIL");
        if (str != null) {
            return INSTANCE.parseRecurrenceUntil(str, start);
        }
        String str2 = parts.get("COUNT");
        if (str2 != null && (numM21695p = AbstractC12172v.m21695p(str2)) != null) {
            if (numM21695p.intValue() <= 0) {
                numM21695p = null;
            }
            if (numM21695p != null) {
                int iIntValue2 = numM21695p.intValue();
                String str3 = parts.get("BYDAY");
                if (str3 != null) {
                    List listM21661P = AbstractC12165o.m21661P(str3, new String[]{","}, 6);
                    int i11 = 0;
                    if (!listM21661P.isEmpty()) {
                        Iterator it = listM21661P.iterator();
                        while (it.hasNext()) {
                            if (!AbstractC12165o.m21648C((String) it.next()) && (i11 = i11 + 1) < 0) {
                                AbstractC7333p.m15784n();
                                throw null;
                            }
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i11);
                    if (i11 <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 1;
                    }
                } else {
                    iIntValue = 1;
                }
                long j11 = (((iIntValue2 + iIntValue) - 1) / iIntValue) - 1;
                String str4 = parts.get("FREQ");
                if (str4 != null) {
                    upperCase = str4.toUpperCase(Locale.ROOT);
                    AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                } else {
                    upperCase = null;
                }
                if (upperCase != null) {
                    switch (upperCase.hashCode()) {
                        case -1738378111:
                            if (upperCase.equals("WEEKLY")) {
                                return start.plusWeeks(j11);
                            }
                            break;
                        case -1681232246:
                            if (upperCase.equals("YEARLY")) {
                                return start.plusYears(j11);
                            }
                            break;
                        case 64808441:
                            if (upperCase.equals("DAILY")) {
                                return start.plusDays(iIntValue2 - 1);
                            }
                            break;
                        case 1954618349:
                            if (upperCase.equals("MONTHLY")) {
                                return start.plusMonths(j11);
                            }
                            break;
                    }
                }
            }
        }
        return null;
    }

    public final String normalize(String dateString, boolean isEndTime, LocalDateTime nowDateTime) {
        LocalDateTime localDateTime;
        DateNormalizer dateNormalizer;
        ParsedDate parsedDate;
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        ParsedDate parsedDateFillPlaceHolder = (dateString == null || (parsedDate = (dateNormalizer = INSTANCE).parse(dateString)) == null) ? null : dateNormalizer.fillPlaceHolder(parsedDate, isEndTime, nowDateTime);
        ParsedDate parsedDateFixYearMonth = parsedDateFillPlaceHolder != null ? INSTANCE.fixYearMonth(parsedDateFillPlaceHolder, null, nowDateTime) : null;
        if (parsedDateFixYearMonth == null || (localDateTime = parsedDateFixYearMonth.getLocalDateTime()) == null) {
            return null;
        }
        return INSTANCE.formatToDateTime(localDateTime);
    }

    public final Pair normalize(String startDateString, String endDateString, LocalDateTime nowDateTime) {
        LocalDateTime localDateTime;
        LocalDateTime localDateTime2;
        DateNormalizer dateNormalizer;
        ParsedDate parsedDate;
        DateNormalizer dateNormalizer2;
        ParsedDate parsedDate2;
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        String toDateTime = null;
        ParsedDate parsedDateFillPlaceHolder = (startDateString == null || (parsedDate2 = (dateNormalizer2 = INSTANCE).parse(startDateString)) == null) ? null : dateNormalizer2.fillPlaceHolder(parsedDate2, false, nowDateTime);
        ParsedDate parsedDateFillPlaceHolder2 = (endDateString == null || (parsedDate = (dateNormalizer = INSTANCE).parse(endDateString)) == null) ? null : dateNormalizer.fillPlaceHolder(parsedDate, true, nowDateTime);
        ParsedDate parsedDateFixYearMonth = parsedDateFillPlaceHolder != null ? INSTANCE.fixYearMonth(parsedDateFillPlaceHolder, parsedDateFillPlaceHolder2, nowDateTime) : null;
        ParsedDate parsedDateFixYearMonth2 = parsedDateFillPlaceHolder2 != null ? INSTANCE.fixYearMonth(parsedDateFillPlaceHolder2, null, nowDateTime) : null;
        DateNormalizer dateNormalizer3 = INSTANCE;
        ParsedDate parsedDateFixHourMinuteSecond = dateNormalizer3.fixHourMinuteSecond(parsedDateFixYearMonth2, parsedDateFixYearMonth);
        if (!dateNormalizer3.isEndDateValid(parsedDateFixHourMinuteSecond, parsedDateFixYearMonth)) {
            parsedDateFixHourMinuteSecond = null;
        }
        String toDateTime2 = (parsedDateFixYearMonth == null || (localDateTime2 = parsedDateFixYearMonth.getLocalDateTime()) == null) ? null : dateNormalizer3.formatToDateTime(localDateTime2);
        if (parsedDateFixHourMinuteSecond != null && (localDateTime = parsedDateFixHourMinuteSecond.getLocalDateTime()) != null) {
            toDateTime = dateNormalizer3.formatToDateTime(localDateTime);
        }
        return new Pair(toDateTime2, toDateTime);
    }

    public final C6867p normalize(String startDateString, String endDateString, String rRule, LocalDateTime nowDateTime) {
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        Pair pairNormalize = normalize(startDateString, endDateString, nowDateTime);
        String str = (String) pairNormalize.f28131a;
        return alignPeriodCarrier(str, (String) pairNormalize.f28132b, normalizeRRule(rRule, str));
    }
}
