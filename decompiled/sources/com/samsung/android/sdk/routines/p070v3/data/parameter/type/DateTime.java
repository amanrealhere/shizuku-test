package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import com.samsung.android.sdk.routines.p070v3.internal.TimeHelper;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2933b;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0001DB/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u001cJ\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020-J\r\u0010/\u001a\u0004\u0018\u00010-¢\u0006\u0002\u00100J\b\u00101\u001a\u000202H\u0002J\u0006\u00103\u001a\u00020\u0007J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J1\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u00109\u001a\u00020\u001cJ\u0013\u0010:\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020\u001cHÖ\u0001J\t\u0010>\u001a\u00020\u0007HÖ\u0001J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0011\u0010!\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0011\u0010#\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u0011\u0010%\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001eR\u0011\u0010'\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001e¨\u0006E"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/DateTime;", "Landroid/os/Parcelable;", "date", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Date;", DateTimeParameter.FIELD_TIME_OF_DAY, "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;", "timeZoneId", "", "is24HourFormat", "", "<init>", "(Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Date;Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;Ljava/lang/String;Z)V", "getDate", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Date;", "getTimeOfDay", "()Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;", "getTimeZoneId", "()Ljava/lang/String;", "()Z", "timeZone", "Ljava/time/ZoneId;", "getTimeZone", "()Ljava/time/ZoneId;", "offset", "Ljava/time/ZoneOffset;", "getOffset", "()Ljava/time/ZoneOffset;", DateTimeParameter.FIELD_YEAR, "", "getYear", "()I", DateTimeParameter.FIELD_MONTH, "getMonth", DateTimeParameter.FIELD_DAY, "getDay", "hours", "getHours", "minutes", "getMinutes", "seconds", "getSeconds", "copyWith", "dateType", "newValue", "toMillis", "", "toEpochSecond", "toEpochSecondOrNull", "()Ljava/lang/Long;", "toInstant", "Ljava/time/Instant;", "toSimpleDateString", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class DateTime implements Parcelable {
    public static final String DATE_TYPE_DAY = "DAY";
    public static final String DATE_TYPE_HOUR = "HOUR";
    public static final String DATE_TYPE_MINUTE = "MINUTE";
    public static final String DATE_TYPE_MONTH = "MONTH";
    public static final String DATE_TYPE_YEAR = "YEAR";
    private static final String TAG = "DateTime";
    private final Date date;
    private final boolean is24HourFormat;
    private final TimeOfDayParameter.Impl timeOfDay;
    private final String timeZoneId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<DateTime> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/DateTime$Companion;", "", "", "milliseconds", "Ljava/time/ZoneId;", "timeZoneId", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/DateTime;", "create", "(JLjava/time/ZoneId;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/DateTime;", "", "TAG", "Ljava/lang/String;", "DATE_TYPE_YEAR", "DATE_TYPE_MONTH", "DATE_TYPE_DAY", "DATE_TYPE_HOUR", "DATE_TYPE_MINUTE", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ DateTime create$default(Companion companion, long j11, ZoneId zoneId, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                zoneId = ZoneId.systemDefault();
            }
            return companion.create(j11, zoneId);
        }

        public final DateTime create(long milliseconds, ZoneId timeZoneId) {
            AbstractC6405j.m14278f(timeZoneId, "timeZoneId");
            Log.m8643d(DateTime.TAG, "create unixTimeStamp : " + milliseconds + ", timeZoneId : " + timeZoneId);
            Date dateCreate = Date.INSTANCE.create(milliseconds, timeZoneId);
            TimeOfDayParameter.Impl implCreate = TimeOfDayParameter.Impl.INSTANCE.create(milliseconds, timeZoneId);
            String id2 = timeZoneId.getId();
            AbstractC6405j.m14277e(id2, "getId(...)");
            return new DateTime(dateCreate, implCreate, id2, false, 8, null);
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<DateTime> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DateTime createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new DateTime(Date.CREATOR.createFromParcel(parcel), TimeOfDayParameter.Impl.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DateTime[] newArray(int i11) {
            return new DateTime[i11];
        }
    }

    public DateTime() {
        this(null, null, null, false, 15, null);
    }

    public static /* synthetic */ DateTime copy$default(DateTime dateTime, Date date, TimeOfDayParameter.Impl impl, String str, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            date = dateTime.date;
        }
        if ((i11 & 2) != 0) {
            impl = dateTime.timeOfDay;
        }
        if ((i11 & 4) != 0) {
            str = dateTime.timeZoneId;
        }
        if ((i11 & 8) != 0) {
            z9 = dateTime.is24HourFormat;
        }
        return dateTime.copy(date, impl, str, z9);
    }

    private final Instant toInstant() {
        boolean z9 = getSeconds() == 60;
        Instant instant = LocalDateTime.of(getYear(), getMonth(), getDay(), getHours(), getMinutes(), z9 ? 59 : getSeconds(), this.timeOfDay.getNanos()).atZone(ZoneId.of(this.timeZoneId)).toInstant();
        if (!z9) {
            AbstractC6405j.m14275c(instant);
            return instant;
        }
        Instant instantPlusSeconds = instant.plusSeconds(1L);
        AbstractC6405j.m14277e(instantPlusSeconds, "plusSeconds(...)");
        return instantPlusSeconds;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TimeOfDayParameter.Impl getTimeOfDay() {
        return this.timeOfDay;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTimeZoneId() {
        return this.timeZoneId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIs24HourFormat() {
        return this.is24HourFormat;
    }

    public final DateTime copy(Date date, TimeOfDayParameter.Impl timeOfDay, String timeZoneId, boolean is24HourFormat) {
        AbstractC6405j.m14278f(date, "date");
        AbstractC6405j.m14278f(timeOfDay, "timeOfDay");
        AbstractC6405j.m14278f(timeZoneId, "timeZoneId");
        return new DateTime(date, timeOfDay, timeZoneId, is24HourFormat);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (r9.equals("MINUTE") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DateTime copyWith(String dateType, int newValue) {
        DateTime dateTime;
        AbstractC6405j.m14278f(dateType, "dateType");
        switch (dateType.hashCode()) {
            case -2020697580:
                dateTime = this;
                break;
            case 67452:
                if (!dateType.equals("DAY")) {
                    dateTime = this;
                    Log.m8644e(TAG, "copyWithChangedValue error");
                    return dateTime;
                }
                return copy$default(this, this.date.copyWith(dateType, newValue), null, null, false, 14, null);
            case 2223588:
                if (dateType.equals("HOUR")) {
                    dateTime = this;
                    return copy$default(dateTime, null, dateTime.timeOfDay.copyWith(dateType, newValue), null, false, 13, null);
                }
                dateTime = this;
                Log.m8644e(TAG, "copyWithChangedValue error");
                return dateTime;
            case 2719805:
                if (!dateType.equals("YEAR")) {
                    dateTime = this;
                    Log.m8644e(TAG, "copyWithChangedValue error");
                    return dateTime;
                }
                return copy$default(this, this.date.copyWith(dateType, newValue), null, null, false, 14, null);
            case 73542240:
                if (!dateType.equals("MONTH")) {
                    dateTime = this;
                    Log.m8644e(TAG, "copyWithChangedValue error");
                    return dateTime;
                }
                return copy$default(this, this.date.copyWith(dateType, newValue), null, null, false, 14, null);
            default:
                dateTime = this;
                Log.m8644e(TAG, "copyWithChangedValue error");
                return dateTime;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateTime)) {
            return false;
        }
        DateTime dateTime = (DateTime) other;
        return AbstractC6405j.m14274b(this.date, dateTime.date) && AbstractC6405j.m14274b(this.timeOfDay, dateTime.timeOfDay) && AbstractC6405j.m14274b(this.timeZoneId, dateTime.timeZoneId) && this.is24HourFormat == dateTime.is24HourFormat;
    }

    public final Date getDate() {
        return this.date;
    }

    public final int getDay() {
        return this.date.getDay();
    }

    public final int getHours() {
        return this.timeOfDay.getHours();
    }

    public final int getMinutes() {
        return this.timeOfDay.getMinutes();
    }

    public final int getMonth() {
        return this.date.getMonth();
    }

    public final ZoneOffset getOffset() {
        Object objM20541a;
        ZoneId timeZone = getTimeZone();
        if (timeZone == null) {
            return null;
        }
        try {
            if (timeZone instanceof ZoneOffset) {
                objM20541a = (ZoneOffset) timeZone;
            } else {
                objM20541a = timeZone.getRules().getOffset(LocalDateTime.of(getYear(), getMonth(), getDay(), getHours(), getMinutes(), getSeconds() == 60 ? 59 : getSeconds(), this.timeOfDay.getNanos()));
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        return (ZoneOffset) (objM20541a instanceof C6864m ? null : objM20541a);
    }

    public final int getSeconds() {
        return this.timeOfDay.getSeconds();
    }

    public final TimeOfDayParameter.Impl getTimeOfDay() {
        return this.timeOfDay;
    }

    public final ZoneId getTimeZone() {
        Object objM20541a;
        try {
            objM20541a = ZoneId.of(this.timeZoneId);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (ZoneId) objM20541a;
    }

    public final String getTimeZoneId() {
        return this.timeZoneId;
    }

    public final int getYear() {
        return this.date.getYear();
    }

    public int hashCode() {
        return Boolean.hashCode(this.is24HourFormat) + AbstractC2933b.m8661a(this.timeZoneId, (this.timeOfDay.hashCode() + (this.date.hashCode() * 31)) * 31, 31);
    }

    public final boolean is24HourFormat() {
        return this.is24HourFormat;
    }

    public final long toEpochSecond() {
        return toInstant().getEpochSecond();
    }

    public final Long toEpochSecondOrNull() {
        try {
            return Long.valueOf(toInstant().getEpochSecond());
        } catch (DateTimeException e2) {
            Log.m8644e(TAG, "toEpochSecondOrNull error = " + e2.getMessage());
            return null;
        }
    }

    public final long toMillis() {
        try {
            return toInstant().toEpochMilli();
        } catch (DateTimeException e2) {
            Log.m8644e(TAG, "toMillis  error = " + e2.getMessage());
            return 0L;
        }
    }

    public final String toSimpleDateString() {
        Long epochSecondOrNull = toEpochSecondOrNull();
        if (epochSecondOrNull != null) {
            try {
                return TimeHelper.getSimpleReadableTime(Math.multiplyExact(epochSecondOrNull.longValue(), 1000L));
            } catch (ArithmeticException e2) {
                Log.m8644e(TAG, "toSimpleDateString error = " + e2.getMessage());
            }
        }
        return "invalid time";
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DateTime(date=");
        sb2.append(this.date);
        sb2.append(", timeOfDay=");
        sb2.append(this.timeOfDay);
        sb2.append(", timeZoneId=");
        sb2.append(this.timeZoneId);
        sb2.append(", is24HourFormat=");
        return AbstractC2834b.m8497n(sb2, this.is24HourFormat, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        this.date.writeToParcel(dest, flags);
        this.timeOfDay.writeToParcel(dest, flags);
        dest.writeString(this.timeZoneId);
        dest.writeInt(this.is24HourFormat ? 1 : 0);
    }

    public DateTime(Date date, TimeOfDayParameter.Impl timeOfDay, String timeZoneId, boolean z9) {
        AbstractC6405j.m14278f(date, "date");
        AbstractC6405j.m14278f(timeOfDay, "timeOfDay");
        AbstractC6405j.m14278f(timeZoneId, "timeZoneId");
        this.date = date;
        this.timeOfDay = timeOfDay;
        this.timeZoneId = timeZoneId;
        this.is24HourFormat = z9;
    }

    public /* synthetic */ DateTime(Date date, TimeOfDayParameter.Impl impl, String str, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new Date(0, 0, 0, 7, null) : date, (i11 & 2) != 0 ? new TimeOfDayParameter.Impl(0, 0, 0, 0, 15, null) : impl, (i11 & 4) != 0 ? ZoneId.systemDefault().getId() : str, (i11 & 8) != 0 ? true : z9);
    }
}
