package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/LocationRule;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "directionWords", "b", "c", "placeKeywords", "invalidPoiPattern", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class LocationRule implements Parcelable {
    public static final Parcelable.Creator<LocationRule> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("directionWords")
    private final String directionWords;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("placeKeywords")
    private final String placeKeywords;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("invalidPoiPattern")
    private final String invalidPoiPattern;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<LocationRule> {
        @Override // android.os.Parcelable.Creator
        public final LocationRule createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new LocationRule(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final LocationRule[] newArray(int i11) {
            return new LocationRule[i11];
        }
    }

    public LocationRule(String str, String str2, String str3) {
        this.directionWords = str;
        this.placeKeywords = str2;
        this.invalidPoiPattern = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDirectionWords() {
        return this.directionWords;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getInvalidPoiPattern() {
        return this.invalidPoiPattern;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPlaceKeywords() {
        return this.placeKeywords;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRule)) {
            return false;
        }
        LocationRule locationRule = (LocationRule) obj;
        return AbstractC6405j.m14274b(this.directionWords, locationRule.directionWords) && AbstractC6405j.m14274b(this.placeKeywords, locationRule.placeKeywords) && AbstractC6405j.m14274b(this.invalidPoiPattern, locationRule.invalidPoiPattern);
    }

    public final int hashCode() {
        String str = this.directionWords;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.placeKeywords;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.invalidPoiPattern;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.directionWords;
        String str2 = this.placeKeywords;
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("LocationRule(directionWords=", str, ", placeKeywords=", str2, ", invalidPoiPattern="), this.invalidPoiPattern, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.directionWords);
        dest.writeString(this.placeKeywords);
        dest.writeString(this.invalidPoiPattern);
    }
}
