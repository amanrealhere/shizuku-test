package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\f\r\u000eJ\u000f\u0010\u0005\u001a\u00020\u0002H ¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u000b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;", "", "Landroid/os/Bundle;", "toWireBundle$routine_plugin_sdk_4_0_27_release", "()Landroid/os/Bundle;", "toWireBundle", "Lcom/samsung/android/sdk/routines/v3/template/TemporalMode;", "a", "Lcom/samsung/android/sdk/routines/v3/template/TemporalMode;", "getMode$routine_plugin_sdk_4_0_27_release", "()Lcom/samsung/android/sdk/routines/v3/template/TemporalMode;", "mode", "DateTime", com.samsung.android.sdk.routines.p070v3.data.parameter.type.Date.TAG, "Time", "Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Date;", "Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$DateTime;", "Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Time;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class TemporalDefault {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TemporalMode mode;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Date;", "Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;", "", DateTimeParameter.FIELD_YEAR, DateTimeParameter.FIELD_MONTH, DateTimeParameter.FIELD_DAY, "<init>", "(III)V", "Landroid/os/Bundle;", "toWireBundle$routine_plugin_sdk_4_0_27_release", "()Landroid/os/Bundle;", "toWireBundle", "b", "I", "getYear", "()I", "c", "getMonth", "d", "getDay", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Date extends TemporalDefault {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int year;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int month;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int day;

        public Date(int i11, int i12, int i13) {
            super(TemporalMode.DATE, null);
            this.year = i11;
            this.month = i12;
            this.day = i13;
            try {
                LocalDate.of(i11, i12, i13);
            } catch (DateTimeException e2) {
                throw new IllegalArgumentException("date must be a valid calendar date", e2);
            }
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

        @Override // com.samsung.android.sdk.routines.p070v3.template.TemporalDefault
        public Bundle toWireBundle$routine_plugin_sdk_4_0_27_release() {
            Bundle bundle = new Bundle();
            bundle.putString("kind", "date");
            bundle.putInt(DateTimeParameter.FIELD_YEAR, this.year);
            bundle.putInt(DateTimeParameter.FIELD_MONTH, this.month);
            bundle.putInt(DateTimeParameter.FIELD_DAY, this.day);
            return bundle;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$DateTime;", "Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;", "", "epochMillis", "", "zoneId", "<init>", "(JLjava/lang/String;)V", "Landroid/os/Bundle;", "toWireBundle$routine_plugin_sdk_4_0_27_release", "()Landroid/os/Bundle;", "toWireBundle", "b", "J", "getEpochMillis", "()J", "c", "Ljava/lang/String;", "getZoneId", "()Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DateTime extends TemporalDefault {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long epochMillis;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String zoneId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DateTime(long j11, String zoneId) {
            super(TemporalMode.DATE_TIME, null);
            AbstractC6405j.m14278f(zoneId, "zoneId");
            this.epochMillis = j11;
            this.zoneId = zoneId;
            if (AbstractC12165o.m21648C(zoneId)) {
                throw new IllegalArgumentException("date-time zoneId must not be blank");
            }
            try {
                ZoneId.of(zoneId);
            } catch (DateTimeException e2) {
                throw new IllegalArgumentException("date-time zoneId must be valid", e2);
            }
        }

        public final long getEpochMillis() {
            return this.epochMillis;
        }

        public final String getZoneId() {
            return this.zoneId;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.template.TemporalDefault
        public Bundle toWireBundle$routine_plugin_sdk_4_0_27_release() {
            Bundle bundle = new Bundle();
            bundle.putString("kind", "date_time");
            bundle.putLong("epoch_millis", this.epochMillis);
            bundle.putString("zone_id", this.zoneId);
            return bundle;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault$Time;", "Lcom/samsung/android/sdk/routines/v3/template/TemporalDefault;", "", DateTimeParameter.FIELD_HOUR, DateTimeParameter.FIELD_MINUTE, "second", "<init>", "(III)V", "Landroid/os/Bundle;", "toWireBundle$routine_plugin_sdk_4_0_27_release", "()Landroid/os/Bundle;", "toWireBundle", "b", "I", "getHour", "()I", "c", "getMinute", "d", "getSecond", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Time extends TemporalDefault {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int hour;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int minute;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int second;

        public /* synthetic */ Time(int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11, i12, (i14 & 4) != 0 ? 0 : i13);
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public final int getSecond() {
            return this.second;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.template.TemporalDefault
        public Bundle toWireBundle$routine_plugin_sdk_4_0_27_release() {
            Bundle bundle = new Bundle();
            bundle.putString("kind", "time_of_day");
            bundle.putInt(DateTimeParameter.FIELD_HOUR, this.hour);
            bundle.putInt(DateTimeParameter.FIELD_MINUTE, this.minute);
            bundle.putInt("second", this.second);
            return bundle;
        }

        public Time(int i11, int i12, int i13) {
            super(TemporalMode.TIME, null);
            this.hour = i11;
            this.minute = i12;
            this.second = i13;
            if (i11 < 0 || i11 >= 24) {
                throw new IllegalArgumentException("time hour must be within 0..23");
            }
            if (i12 < 0 || i12 >= 60) {
                throw new IllegalArgumentException("time minute must be within 0..59");
            }
            if (i13 < 0 || i13 >= 60) {
                throw new IllegalArgumentException("time second must be within 0..59");
            }
        }
    }

    public TemporalDefault(TemporalMode temporalMode, DefaultConstructorMarker defaultConstructorMarker) {
        this.mode = temporalMode;
    }

    /* JADX INFO: renamed from: getMode$routine_plugin_sdk_4_0_27_release, reason: from getter */
    public final TemporalMode getMode() {
        return this.mode;
    }

    public abstract Bundle toWireBundle$routine_plugin_sdk_4_0_27_release();
}
