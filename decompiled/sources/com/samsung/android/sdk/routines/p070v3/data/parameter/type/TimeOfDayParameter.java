package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import java.time.Instant;
import java.time.LocalTime;
import java.time.OffsetTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0010J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "hours", "", "getHours", "()I", "minutes", "getMinutes", "seconds", "getSeconds", "nanos", "getNanos", "toMillis", "", "toHoursMinutesString", "", "Impl", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface TimeOfDayParameter extends Parameter {

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static String toJsonString(TimeOfDayParameter timeOfDayParameter) {
            return Parameter.DefaultImpls.toJsonString(timeOfDayParameter);
        }
    }

    @Keep
    @Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fB\u0011\b\u0012\u0012\u0006\u0010\n\u001a\u00020\r¢\u0006\u0004\b\b\u0010\u000eJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u000bH\u0016J\b\u0010\u001b\u001a\u00020\u000bH\u0016J\u0016\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0004J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0004HÆ\u0003J1\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0006\u0010$\u001a\u00020\u0004J\u0013\u0010%\u001a\u00020\u00172\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0004HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006/"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter;", "Landroid/os/Parcelable;", "hours", "", "minutes", "seconds", "nanos", "<init>", "(IIII)V", "value", "", "(Ljava/lang/String;)V", "Ljava/time/OffsetTime;", "(Ljava/time/OffsetTime;)V", "getHours", "()I", "getMinutes", "getSeconds", "getNanos", "getType", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "isValid", "", "toMillis", "", "toHoursMinutesString", "toString", "copyWith", "dateType", "newValue", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "other", "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Impl implements TimeOfDayParameter, Parcelable {
        public static final String DATE_TYPE_HOUR = "HOUR";
        public static final String DATE_TYPE_MINUTE = "MINUTE";
        public static final String TAG = "TimeOfDayParameter";
        private final int hours;
        private final int minutes;
        private final int nanos;
        private final int seconds;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final Parcelable.Creator<Impl> CREATOR = new Creator();

        @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl$Companion;", "", "", "milliseconds", "Ljava/time/ZoneId;", "timeZoneId", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;", "create", "(JLjava/time/ZoneId;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/TimeOfDayParameter$Impl;", "", "TAG", "Ljava/lang/String;", "DATE_TYPE_HOUR", "DATE_TYPE_MINUTE", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Companion {
            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            }

            public static final OffsetTime access$parseTime(Companion companion, String str) {
                companion.getClass();
                OffsetTime offsetTime = OffsetTime.parse(str, DateTimeFormatter.ISO_OFFSET_TIME);
                AbstractC6405j.m14277e(offsetTime, "parse(...)");
                return offsetTime;
            }

            public static /* synthetic */ Impl create$default(Companion companion, long j11, ZoneId zoneId, int i11, Object obj) {
                if ((i11 & 2) != 0) {
                    zoneId = ZoneId.systemDefault();
                }
                return companion.create(j11, zoneId);
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [java.time.LocalDateTime] */
            public final Impl create(long milliseconds, ZoneId timeZoneId) {
                AbstractC6405j.m14278f(timeZoneId, "timeZoneId");
                ?? localDateTime = Instant.ofEpochMilli(milliseconds).atZone(timeZoneId).toLocalDateTime();
                return new Impl(localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond(), localDateTime.getNano());
            }
        }

        @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<Impl> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Impl createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                return new Impl(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Impl[] newArray(int i11) {
                return new Impl[i11];
            }
        }

        public Impl() {
            this(0, 0, 0, 0, 15, null);
        }

        public static /* synthetic */ Impl copy$default(Impl impl, int i11, int i12, int i13, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i11 = impl.hours;
            }
            if ((i15 & 2) != 0) {
                i12 = impl.minutes;
            }
            if ((i15 & 4) != 0) {
                i13 = impl.seconds;
            }
            if ((i15 & 8) != 0) {
                i14 = impl.nanos;
            }
            return impl.copy(i11, i12, i13, i14);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getHours() {
            return this.hours;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMinutes() {
            return this.minutes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSeconds() {
            return this.seconds;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getNanos() {
            return this.nanos;
        }

        public final Impl copy(int hours, int minutes, int seconds, int nanos) {
            return new Impl(hours, minutes, seconds, nanos);
        }

        public final Impl copyWith(String dateType, int newValue) {
            AbstractC6405j.m14278f(dateType, "dateType");
            if (dateType.equals("HOUR")) {
                return copy$default(this, newValue, 0, 0, 0, 14, null);
            }
            if (dateType.equals("MINUTE")) {
                return copy$default(this, 0, newValue, 0, 0, 13, null);
            }
            Log.m8644e(TAG, "copyWithChangedValue error");
            LocalTime localTimeNow = LocalTime.now();
            return new Impl(localTimeNow.getHour(), localTimeNow.getMinute(), localTimeNow.getSecond(), 0, 8, null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Impl)) {
                return false;
            }
            Impl impl = (Impl) other;
            return this.hours == impl.hours && this.minutes == impl.minutes && this.seconds == impl.seconds && this.nanos == impl.nanos;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter
        public int getHours() {
            return this.hours;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter
        public int getMinutes() {
            return this.minutes;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter
        public int getNanos() {
            return this.nanos;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter
        public int getSeconds() {
            return this.seconds;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
        public ParameterType getType() {
            return ParameterType.TIME_OF_DAY;
        }

        public int hashCode() {
            return Integer.hashCode(this.nanos) + AbstractC2834b.m8485b(this.seconds, AbstractC2834b.m8485b(this.minutes, Integer.hashCode(this.hours) * 31, 31), 31);
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
        public boolean isValid() {
            return toMillis() > 0;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter
        public String toHoursMinutesString() {
            String str = LocalTime.of(getHours(), getMinutes(), getSeconds() == 60 ? 59 : getSeconds()).format(DateTimeFormatter.ofPattern("HH:mm"));
            AbstractC6405j.m14277e(str, "format(...)");
            return str;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
        public String toJsonString() {
            return DefaultImpls.toJsonString(this);
        }

        @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.TimeOfDayParameter
        public long toMillis() {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, getHours());
            calendar.set(12, getMinutes());
            calendar.set(13, 0);
            return calendar.getTimeInMillis();
        }

        public String toString() {
            String str = LocalTime.of(getHours(), getMinutes(), getSeconds() == 60 ? 59 : getSeconds()).format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            int seconds = getSeconds();
            AbstractC6405j.m14275c(str);
            return seconds == 60 ? AbstractC12165o.m21657L(6, 8, str, "60").toString() : str;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeInt(this.hours);
            dest.writeInt(this.minutes);
            dest.writeInt(this.seconds);
            dest.writeInt(this.nanos);
        }

        public Impl(int i11, int i12, int i13, int i14) {
            this.hours = i11;
            this.minutes = i12;
            this.seconds = i13;
            this.nanos = i14;
        }

        public /* synthetic */ Impl(int i11, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this((i15 & 1) != 0 ? 0 : i11, (i15 & 2) != 0 ? 0 : i12, (i15 & 4) != 0 ? 0 : i13, (i15 & 8) != 0 ? 0 : i14);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Impl(String value) {
            OffsetTime offsetTimeNow;
            AbstractC6405j.m14278f(value, "value");
            try {
                offsetTimeNow = Companion.access$parseTime(INSTANCE, value);
            } catch (DateTimeParseException e2) {
                Log.m8645e(TAG, "Invalid time format: ".concat(value), e2);
                offsetTimeNow = OffsetTime.now();
            }
            AbstractC6405j.m14275c(offsetTimeNow);
            this(offsetTimeNow);
        }

        private Impl(OffsetTime offsetTime) {
            this(offsetTime.getHour(), offsetTime.getMinute(), offsetTime.getSecond(), offsetTime.getNano());
        }
    }

    int getHours();

    int getMinutes();

    int getNanos();

    int getSeconds();

    String toHoursMinutesString();

    long toMillis();
}
