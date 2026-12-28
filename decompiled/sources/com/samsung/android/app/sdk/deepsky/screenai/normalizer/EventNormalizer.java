package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import com.google.gson.JsonElement;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventParameter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import lu.C6867p;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR,\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00100\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/EventNormalizer;", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/JsonNormalizer;", "<init>", "()V", "Lzc/q;", "rawJson", "Ljava/time/LocalDateTime;", "nowDateTime", "normalize", "(Lzc/q;Ljava/time/LocalDateTime;)Lzc/q;", "jsonObject", "", "getPriority", "(Lzc/q;Ljava/time/LocalDateTime;)I", "", "", "", "keyAliases", "Ljava/util/Map;", "getKeyAliases", "()Ljava/util/Map;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class EventNormalizer implements JsonNormalizer {
    private final Map<String, List<String>> keyAliases = AbstractC7313b0.m15640g(new Pair("name", AbstractC7333p.m15780j("name", "title", "reservation_name", "exhibition_name", "Booking", "Reservation", "eventFullName")), new Pair("location", AbstractC7333p.m15780j("location", "event_location", "venue")), new Pair(EventParameter.FIELD_START_DATE, AbstractC7333p.m15780j("start", EventParameter.FIELD_START_DATE, "dates", "event_dates", "event_date", "schedule", "date_time", "date", "period", "event_period", "date_range", "schedule", "reservation_time", "check_in_date", "visit_date", "validity_period")), new Pair(EventParameter.FIELD_END_DATE, AbstractC7333p.m15780j("end", EventParameter.FIELD_END_DATE, "check_out_date")), new Pair("provider", AbstractC7333p.m15779i("provider")), new Pair("rRule", AbstractC7333p.m15780j("rRule", "rrule", "recurrenceRule")));

    @Override // com.samsung.android.app.sdk.deepsky.screenai.normalizer.JsonNormalizer
    public Map<String, List<String>> getKeyAliases() {
        return this.keyAliases;
    }

    @Override // com.samsung.android.app.sdk.deepsky.screenai.normalizer.JsonNormalizer
    public int getPriority(C13113q jsonObject, LocalDateTime nowDateTime) {
        JsonElement jsonElementM22587A;
        String strMo3828t;
        Object objM20541a;
        LocalDate localDate;
        AbstractC6405j.m14278f(jsonObject, "jsonObject");
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        LocalDate localDate2 = nowDateTime.toLocalDate();
        if (localDate2 == null || (jsonElementM22587A = jsonObject.m22587A(EventParameter.FIELD_START_DATE)) == null || (strMo3828t = jsonElementM22587A.mo3828t()) == null) {
            return Integer.MIN_VALUE;
        }
        try {
            objM20541a = LocalDateTime.parse(strMo3828t, dateTimeFormatterOfPattern);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        LocalDateTime localDateTime = (LocalDateTime) objM20541a;
        if (localDateTime == null || (localDate = localDateTime.toLocalDate()) == null) {
            return Integer.MIN_VALUE;
        }
        int iBetween = (int) ChronoUnit.DAYS.between(localDate2, localDate);
        return iBetween >= 0 ? EnumC1814f0.EDITION_MAX_VALUE - iBetween : iBetween;
    }

    @Override // com.samsung.android.app.sdk.deepsky.screenai.normalizer.JsonNormalizer
    public C13113q normalize(C13113q rawJson, LocalDateTime nowDateTime) {
        AbstractC6405j.m14278f(rawJson, "rawJson");
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        Map<String, String> normalizedData = getNormalizedData(rawJson);
        C6867p c6867pNormalize = DateNormalizer.INSTANCE.normalize(normalizedData.get(EventParameter.FIELD_START_DATE), normalizedData.get(EventParameter.FIELD_END_DATE), normalizedData.get("rRule"), nowDateTime);
        String str = (String) c6867pNormalize.f29838a;
        String str2 = (String) c6867pNormalize.f29839b;
        String str3 = (String) c6867pNormalize.f29840c;
        normalizedData.put(EventParameter.FIELD_START_DATE, str);
        normalizedData.put(EventParameter.FIELD_END_DATE, str2);
        normalizedData.put("rRule", str3);
        return toJsonObject(normalizedData);
    }
}
