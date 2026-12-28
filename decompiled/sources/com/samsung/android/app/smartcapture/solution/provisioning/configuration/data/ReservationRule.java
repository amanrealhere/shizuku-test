package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ReservationRule;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", SearchIndexablesContract.RawData.COLUMN_KEYWORDS, "d", "regex", "c", "negativeReservationRegexPattern", "dateRegex", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ReservationRule implements Parcelable {
    public static final Parcelable.Creator<ReservationRule> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b(SearchIndexablesContract.RawData.COLUMN_KEYWORDS)
    private final String keywords;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("regex")
    private final String regex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("negativeReservationRegexPattern")
    private final String negativeReservationRegexPattern;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("dateRegex")
    private final String dateRegex;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ReservationRule> {
        @Override // android.os.Parcelable.Creator
        public final ReservationRule createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new ReservationRule(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final ReservationRule[] newArray(int i11) {
            return new ReservationRule[i11];
        }
    }

    public ReservationRule(String str, String str2, String str3, String str4) {
        this.keywords = str;
        this.regex = str2;
        this.negativeReservationRegexPattern = str3;
        this.dateRegex = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDateRegex() {
        return this.dateRegex;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getKeywords() {
        return this.keywords;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNegativeReservationRegexPattern() {
        return this.negativeReservationRegexPattern;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReservationRule)) {
            return false;
        }
        ReservationRule reservationRule = (ReservationRule) obj;
        return AbstractC6405j.m14274b(this.keywords, reservationRule.keywords) && AbstractC6405j.m14274b(this.regex, reservationRule.regex) && AbstractC6405j.m14274b(this.negativeReservationRegexPattern, reservationRule.negativeReservationRegexPattern) && AbstractC6405j.m14274b(this.dateRegex, reservationRule.dateRegex);
    }

    public final int hashCode() {
        String str = this.keywords;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.regex;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.negativeReservationRegexPattern;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dateRegex;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.keywords;
        String str2 = this.regex;
        return AbstractC0073a.m168t(AbstractC8471a.m17555p("ReservationRule(keywords=", str, ", regex=", str2, ", negativeReservationRegexPattern="), this.negativeReservationRegexPattern, ", dateRegex=", this.dateRegex, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.keywords);
        dest.writeString(this.regex);
        dest.writeString(this.negativeReservationRegexPattern);
        dest.writeString(this.dateRegex);
    }
}
