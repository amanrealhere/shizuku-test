package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/MembershipRule;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "parserPatternCode", "b", "membershipKeywords", "negativeMembershipRegexPattern", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class MembershipRule implements Parcelable {
    public static final Parcelable.Creator<MembershipRule> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("parserPatternCode")
    private final String parserPatternCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("membershipKeywords")
    private final String membershipKeywords;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("negativeMembershipRegexPattern")
    private final String negativeMembershipRegexPattern;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<MembershipRule> {
        @Override // android.os.Parcelable.Creator
        public final MembershipRule createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new MembershipRule(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final MembershipRule[] newArray(int i11) {
            return new MembershipRule[i11];
        }
    }

    public MembershipRule(String str, String str2, String str3) {
        this.parserPatternCode = str;
        this.membershipKeywords = str2;
        this.negativeMembershipRegexPattern = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMembershipKeywords() {
        return this.membershipKeywords;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNegativeMembershipRegexPattern() {
        return this.negativeMembershipRegexPattern;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getParserPatternCode() {
        return this.parserPatternCode;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MembershipRule)) {
            return false;
        }
        MembershipRule membershipRule = (MembershipRule) obj;
        return AbstractC6405j.m14274b(this.parserPatternCode, membershipRule.parserPatternCode) && AbstractC6405j.m14274b(this.membershipKeywords, membershipRule.membershipKeywords) && AbstractC6405j.m14274b(this.negativeMembershipRegexPattern, membershipRule.negativeMembershipRegexPattern);
    }

    public final int hashCode() {
        String str = this.parserPatternCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.membershipKeywords;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.negativeMembershipRegexPattern;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.parserPatternCode;
        String str2 = this.membershipKeywords;
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("MembershipRule(parserPatternCode=", str, ", membershipKeywords=", str2, ", negativeMembershipRegexPattern="), this.negativeMembershipRegexPattern, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.parserPatternCode);
        dest.writeString(this.membershipKeywords);
        dest.writeString(this.negativeMembershipRegexPattern);
    }
}
