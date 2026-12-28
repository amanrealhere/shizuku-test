package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/PoiResource;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "getPlaceTypeRegex", "()Ljava/lang/String;", "placeTypeRegex", "b", "getCapitalCaseRegex", "capitalCaseRegex", "c", "getPlaceNameKeywords", "placeNameKeywords", "d", "getCapitalCasePostRegex", "capitalCasePostRegex", "e", "getPlaceKeywordsRegex", "placeKeywordsRegex", "f", "getRatingRegex", "ratingRegex", "s", "getDirectionWords", "directionWords", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class PoiResource implements Parcelable {
    public static final Parcelable.Creator<PoiResource> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("placeTypeRegex")
    private final String placeTypeRegex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("capitalCaseRegex")
    private final String capitalCaseRegex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("placeNameKeywords")
    private final String placeNameKeywords;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("capitalCasePostRegex")
    private final String capitalCasePostRegex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("placeKeywordsRegex")
    private final String placeKeywordsRegex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @InterfaceC0241b("ratingRegex")
    private final String ratingRegex;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @InterfaceC0241b("directionWords")
    private final String directionWords;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<PoiResource> {
        @Override // android.os.Parcelable.Creator
        public final PoiResource createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new PoiResource(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PoiResource[] newArray(int i11) {
            return new PoiResource[i11];
        }
    }

    public PoiResource(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.placeTypeRegex = str;
        this.capitalCaseRegex = str2;
        this.placeNameKeywords = str3;
        this.capitalCasePostRegex = str4;
        this.placeKeywordsRegex = str5;
        this.ratingRegex = str6;
        this.directionWords = str7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiResource)) {
            return false;
        }
        PoiResource poiResource = (PoiResource) obj;
        return AbstractC6405j.m14274b(this.placeTypeRegex, poiResource.placeTypeRegex) && AbstractC6405j.m14274b(this.capitalCaseRegex, poiResource.capitalCaseRegex) && AbstractC6405j.m14274b(this.placeNameKeywords, poiResource.placeNameKeywords) && AbstractC6405j.m14274b(this.capitalCasePostRegex, poiResource.capitalCasePostRegex) && AbstractC6405j.m14274b(this.placeKeywordsRegex, poiResource.placeKeywordsRegex) && AbstractC6405j.m14274b(this.ratingRegex, poiResource.ratingRegex) && AbstractC6405j.m14274b(this.directionWords, poiResource.directionWords);
    }

    public final int hashCode() {
        String str = this.placeTypeRegex;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.capitalCaseRegex;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placeNameKeywords;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.capitalCasePostRegex;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.placeKeywordsRegex;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ratingRegex;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.directionWords;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        String str = this.placeTypeRegex;
        String str2 = this.capitalCaseRegex;
        String str3 = this.placeNameKeywords;
        String str4 = this.capitalCasePostRegex;
        String str5 = this.placeKeywordsRegex;
        String str6 = this.ratingRegex;
        String str7 = this.directionWords;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("PoiResource(placeTypeRegex=", str, ", capitalCaseRegex=", str2, ", placeNameKeywords=");
        AbstractC0073a.m146B(sbM17555p, str3, ", capitalCasePostRegex=", str4, ", placeKeywordsRegex=");
        AbstractC0073a.m146B(sbM17555p, str5, ", ratingRegex=", str6, ", directionWords=");
        return AbstractC0073a.m167s(sbM17555p, str7, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.placeTypeRegex);
        dest.writeString(this.capitalCaseRegex);
        dest.writeString(this.placeNameKeywords);
        dest.writeString(this.capitalCasePostRegex);
        dest.writeString(this.placeKeywordsRegex);
        dest.writeString(this.ratingRegex);
        dest.writeString(this.directionWords);
    }
}
