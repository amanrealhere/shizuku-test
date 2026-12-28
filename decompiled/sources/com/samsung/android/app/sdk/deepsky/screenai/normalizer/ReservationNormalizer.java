package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import com.google.gson.JsonElement;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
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
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR,\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00100\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ReservationNormalizer;", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/JsonNormalizer;", "<init>", "()V", "Lzc/q;", "rawJson", "Ljava/time/LocalDateTime;", "nowDateTime", "normalize", "(Lzc/q;Ljava/time/LocalDateTime;)Lzc/q;", "jsonObject", "", "getPriority", "(Lzc/q;Ljava/time/LocalDateTime;)I", "", "", "", "keyAliases", "Ljava/util/Map;", "getKeyAliases", "()Ljava/util/Map;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ReservationNormalizer implements JsonNormalizer {
    private final Map<String, List<String>> keyAliases = AbstractC7313b0.m15640g(new Pair("name", AbstractC7333p.m15780j("name", "title", "reservation_name", "exhibition_name", "Booking", "Reservation", "eventFullName")), new Pair("from", AbstractC7333p.m15780j("from", "fromLocation")), new Pair("to", AbstractC7333p.m15780j("to", "toLocation")), new Pair("start", AbstractC7333p.m15780j("start", EventParameter.FIELD_START_DATE, "dates", "event_dates", "event_date", "schedule", "date_time", "date", "period", "event_period", "date_range", "schedule", "reservation_time", "check_in_date", "visit_date", "validity_period")), new Pair("end", AbstractC7333p.m15780j("end", EventParameter.FIELD_END_DATE, "check_out_date")), new Pair("code", AbstractC7333p.m15779i("code")), new Pair("provider", AbstractC7333p.m15779i("provider")), new Pair("category", AbstractC7333p.m15779i("category")), new Pair(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, AbstractC7333p.m15779i(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS)), new Pair("seatNumber", AbstractC7333p.m15780j("seat", "seat_number", "seatNumber")), new Pair("reservedItem", AbstractC7333p.m15780j("item", "reserved_item", "reservedItem")));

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
        if (localDate2 == null || (jsonElementM22587A = jsonObject.m22587A("start")) == null || (strMo3828t = jsonElementM22587A.mo3828t()) == null) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.samsung.android.app.sdk.deepsky.screenai.normalizer.JsonNormalizer
    public C13113q normalize(C13113q rawJson, LocalDateTime nowDateTime) {
        AbstractC6405j.m14278f(rawJson, "rawJson");
        AbstractC6405j.m14278f(nowDateTime, "nowDateTime");
        Map<String, String> normalizedData = getNormalizedData(rawJson);
        Pair pairNormalize = DateNormalizer.INSTANCE.normalize((String) normalizedData.get("start"), (String) normalizedData.get("end"), nowDateTime);
        normalizedData.put("start", pairNormalize.f28131a);
        normalizedData.put("end", pairNormalize.f28132b);
        return toJsonObject(normalizedData);
    }
}
