package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.internal.DateTimeFormatter;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J'\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u0003J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0011HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006("}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Date;", "Landroid/os/Parcelable;", DateTimeParameter.FIELD_YEAR, "", DateTimeParameter.FIELD_MONTH, DateTimeParameter.FIELD_DAY, "<init>", "(III)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getYear", "()I", "getMonth", "getDay", "copyWith", "dateType", "", "newValue", "toMillis", "", "toText", "context", "Landroid/content/Context;", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "flags", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class Date implements Parcelable {
    public static final String DATE_TYPE_DAY = "DAY";
    public static final String DATE_TYPE_MONTH = "MONTH";
    public static final String DATE_TYPE_YEAR = "YEAR";
    public static final String TAG = "Date";
    private final int day;
    private final int month;
    private final int year;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<Date> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Date$Companion;", "", "", "epochMilli", "Ljava/time/ZoneId;", "timeZoneId", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Date;", "create", "(JLjava/time/ZoneId;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Date;", "", "TAG", "Ljava/lang/String;", "DATE_TYPE_YEAR", "DATE_TYPE_MONTH", "DATE_TYPE_DAY", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ Date create$default(Companion companion, long j11, ZoneId zoneId, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                zoneId = ZoneId.systemDefault();
            }
            return companion.create(j11, zoneId);
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [java.time.LocalDateTime] */
        public final Date create(long epochMilli, ZoneId timeZoneId) {
            AbstractC6405j.m14278f(timeZoneId, "timeZoneId");
            ?? localDateTime = Instant.ofEpochMilli(epochMilli).atZone(timeZoneId).toLocalDateTime();
            Log.m8643d(Date.TAG, "create year=" + localDateTime.getYear() + ", month=" + localDateTime.getMonthValue() + " day=" + localDateTime.getDayOfMonth());
            return new Date(localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth());
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<Date> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Date createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new Date(parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Date[] newArray(int i11) {
            return new Date[i11];
        }
    }

    public Date() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ Date copy$default(Date date, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = date.year;
        }
        if ((i14 & 2) != 0) {
            i12 = date.month;
        }
        if ((i14 & 4) != 0) {
            i13 = date.day;
        }
        return date.copy(i11, i12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    public final Date copy(int year, int month, int day) {
        return new Date(year, month, day);
    }

    public final Date copyWith(String dateType, int newValue) {
        Date date;
        AbstractC6405j.m14278f(dateType, "dateType");
        int iHashCode = dateType.hashCode();
        if (iHashCode == 67452) {
            date = this;
            if (dateType.equals("DAY")) {
                return copy$default(date, 0, 0, newValue, 3, null);
            }
        } else if (iHashCode == 2719805) {
            date = this;
            if (dateType.equals("YEAR")) {
                return copy$default(date, newValue, 0, 0, 6, null);
            }
        } else {
            if (iHashCode == 73542240 && dateType.equals("MONTH")) {
                return copy$default(this, 0, newValue, 0, 5, null);
            }
            date = this;
        }
        Log.m8644e(TAG, "copyWithChangedValue error");
        return new Date(date.year, date.month, date.day);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Date)) {
            return false;
        }
        Date date = (Date) other;
        return this.year == date.year && this.month == date.month && this.day == date.day;
    }

    public final int getDay() {
        return this.day;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        return Integer.hashCode(this.day) + AbstractC2834b.m8485b(this.month, Integer.hashCode(this.year) * 31, 31);
    }

    public final long toMillis() {
        return LocalDate.of(this.year, this.month, this.day).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Date(year=");
        sb2.append(this.year);
        sb2.append(", month=");
        sb2.append(this.month);
        sb2.append(", day=");
        return AbstractC0073a.m166r(sb2, this.day, ')');
    }

    public final String toText(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return DateTimeFormatter.INSTANCE.formatDate(context, toMillis());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeInt(this.year);
        dest.writeInt(this.month);
        dest.writeInt(this.day);
    }

    public Date(int i11, int i12, int i13) {
        this.year = i11;
        this.month = i12;
        this.day = i13;
    }

    public /* synthetic */ Date(int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 1970 : i11, (i14 & 2) != 0 ? 1 : i12, (i14 & 4) != 0 ? 1 : i13);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Date(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt());
        AbstractC6405j.m14278f(parcel, "parcel");
    }
}
