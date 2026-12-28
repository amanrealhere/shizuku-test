package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import java.time.LocalTime;
import java.time.OffsetTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import p566xx.C12163m;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/SchemaTimeOfDay;", "", "", "value", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;", "parse", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;", "Ljava/time/ZoneOffset;", "offset", "format", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;Ljava/time/ZoneOffset;)Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SchemaTimeOfDay {
    public static final SchemaTimeOfDay INSTANCE = new SchemaTimeOfDay();

    /* JADX INFO: renamed from: a */
    public static final C12163m f17998a = new C12163m("^[0-9]{2}:[0-9]{2}:(?:[0-5][0-9]|60)(?:\\.[0-9]+)?(?:[Zz]|[+-][0-9]{2}:[0-9]{2})$");

    public final String format(TimeOfDayParameter.Impl value, ZoneOffset offset) {
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(offset, "offset");
        boolean z9 = value.getSeconds() == 60;
        OffsetTime offsetTimeOf = OffsetTime.of(LocalTime.of(value.getHours(), value.getMinutes(), z9 ? 59 : value.getSeconds(), value.getNanos()), offset);
        if (z9) {
            AbstractC6405j.m14275c(offsetTimeOf);
            OffsetTime offsetTimeWithOffsetSameInstant = offsetTimeOf.withOffsetSameInstant(ZoneOffset.UTC);
            if (offsetTimeWithOffsetSameInstant.getHour() == 23 && offsetTimeWithOffsetSameInstant.getMinute() == 59) {
                String str = offsetTimeOf.format(DateTimeFormatter.ISO_OFFSET_TIME);
                AbstractC6405j.m14277e(str, "format(...)");
                return AbstractC12165o.m21657L(6, 8, str, "60").toString();
            }
        }
        if (z9) {
            offsetTimeOf = offsetTimeOf.plusSeconds(1L);
        }
        String str2 = offsetTimeOf.format(DateTimeFormatter.ISO_OFFSET_TIME);
        AbstractC6405j.m14277e(str2, "format(...)");
        return str2;
    }

    public final TimeOfDayParameter.Impl parse(String value) {
        AbstractC6405j.m14278f(value, "value");
        if (!f17998a.m21642d(value)) {
            throw new DateTimeParseException("Invalid RFC 3339 full-time", value, 0);
        }
        String strSubstring = value.substring(6, 8);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        boolean zEquals = strSubstring.equals("60");
        OffsetTime offsetTime = OffsetTime.parse(zEquals ? AbstractC12165o.m21657L(6, 8, value, "59").toString() : value, DateTimeFormatter.ISO_OFFSET_TIME);
        if (zEquals) {
            AbstractC6405j.m14275c(offsetTime);
            OffsetTime offsetTimeWithOffsetSameInstant = offsetTime.withOffsetSameInstant(ZoneOffset.UTC);
            if (offsetTimeWithOffsetSameInstant.getHour() != 23 || offsetTimeWithOffsetSameInstant.getMinute() != 59) {
                throw new DateTimeParseException("Leap second must correspond to 23:59 UTC", value, 6);
            }
        }
        return new TimeOfDayParameter.Impl(offsetTime.getHour(), offsetTime.getMinute(), zEquals ? 60 : offsetTime.getSecond(), offsetTime.getNano());
    }
}
