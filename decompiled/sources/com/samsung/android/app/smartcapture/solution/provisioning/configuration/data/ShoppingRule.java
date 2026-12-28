package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ShoppingRule;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "getSiteKeywords", "()Ljava/lang/String;", "siteKeywords", "b", "getProbableKeywords", "probableKeywords", "c", "shoppingKeywords", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ShoppingRule implements Parcelable {
    public static final Parcelable.Creator<ShoppingRule> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("siteKeywords")
    private final String siteKeywords;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("probableKeywords")
    private final String probableKeywords;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("shoppingKeywords")
    private final String shoppingKeywords;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ShoppingRule> {
        @Override // android.os.Parcelable.Creator
        public final ShoppingRule createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new ShoppingRule(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final ShoppingRule[] newArray(int i11) {
            return new ShoppingRule[i11];
        }
    }

    public ShoppingRule(String str, String str2, String str3) {
        this.siteKeywords = str;
        this.probableKeywords = str2;
        this.shoppingKeywords = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getShoppingKeywords() {
        return this.shoppingKeywords;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShoppingRule)) {
            return false;
        }
        ShoppingRule shoppingRule = (ShoppingRule) obj;
        return AbstractC6405j.m14274b(this.siteKeywords, shoppingRule.siteKeywords) && AbstractC6405j.m14274b(this.probableKeywords, shoppingRule.probableKeywords) && AbstractC6405j.m14274b(this.shoppingKeywords, shoppingRule.shoppingKeywords);
    }

    public final int hashCode() {
        String str = this.siteKeywords;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.probableKeywords;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shoppingKeywords;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.siteKeywords;
        String str2 = this.probableKeywords;
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("ShoppingRule(siteKeywords=", str, ", probableKeywords=", str2, ", shoppingKeywords="), this.shoppingKeywords, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.siteKeywords);
        dest.writeString(this.probableKeywords);
        dest.writeString(this.shoppingKeywords);
    }
}
