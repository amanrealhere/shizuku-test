package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJB\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "", "Ljava/time/LocalDateTime;", "localDateTime", "", "hasYear", "hasMonth", "hasDay", "hasHourMinute", "<init>", "(Ljava/time/LocalDateTime;ZZZZ)V", "copy", "(Ljava/time/LocalDateTime;ZZZZ)Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDateTime;", "getLocalDateTime", "()Ljava/time/LocalDateTime;", "Z", "getHasYear", "()Z", "getHasMonth", "getHasDay", "getHasHourMinute", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ParsedDate {
    private final boolean hasDay;
    private final boolean hasHourMinute;
    private final boolean hasMonth;
    private final boolean hasYear;
    private final LocalDateTime localDateTime;

    public ParsedDate(LocalDateTime localDateTime, boolean z9, boolean z11, boolean z12, boolean z13) {
        AbstractC6405j.m14278f(localDateTime, "localDateTime");
        this.localDateTime = localDateTime;
        this.hasYear = z9;
        this.hasMonth = z11;
        this.hasDay = z12;
        this.hasHourMinute = z13;
    }

    public static /* synthetic */ ParsedDate copy$default(ParsedDate parsedDate, LocalDateTime localDateTime, boolean z9, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            localDateTime = parsedDate.localDateTime;
        }
        if ((i11 & 2) != 0) {
            z9 = parsedDate.hasYear;
        }
        if ((i11 & 4) != 0) {
            z11 = parsedDate.hasMonth;
        }
        if ((i11 & 8) != 0) {
            z12 = parsedDate.hasDay;
        }
        if ((i11 & 16) != 0) {
            z13 = parsedDate.hasHourMinute;
        }
        boolean z14 = z13;
        boolean z15 = z11;
        return parsedDate.copy(localDateTime, z9, z15, z12, z14);
    }

    public final ParsedDate copy(LocalDateTime localDateTime, boolean hasYear, boolean hasMonth, boolean hasDay, boolean hasHourMinute) {
        AbstractC6405j.m14278f(localDateTime, "localDateTime");
        return new ParsedDate(localDateTime, hasYear, hasMonth, hasDay, hasHourMinute);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedDate)) {
            return false;
        }
        ParsedDate parsedDate = (ParsedDate) other;
        return AbstractC6405j.m14274b(this.localDateTime, parsedDate.localDateTime) && this.hasYear == parsedDate.hasYear && this.hasMonth == parsedDate.hasMonth && this.hasDay == parsedDate.hasDay && this.hasHourMinute == parsedDate.hasHourMinute;
    }

    public final boolean getHasDay() {
        return this.hasDay;
    }

    public final boolean getHasHourMinute() {
        return this.hasHourMinute;
    }

    public final boolean getHasMonth() {
        return this.hasMonth;
    }

    public final boolean getHasYear() {
        return this.hasYear;
    }

    public final LocalDateTime getLocalDateTime() {
        return this.localDateTime;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasHourMinute) + AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC0073a.m151c(this.localDateTime.hashCode() * 31, 31, this.hasYear), 31, this.hasMonth), 31, this.hasDay);
    }

    public String toString() {
        return "ParsedDate(localDateTime=" + this.localDateTime + ", hasYear=" + this.hasYear + ", hasMonth=" + this.hasMonth + ", hasDay=" + this.hasDay + ", hasHourMinute=" + this.hasHourMinute + ")";
    }
}
