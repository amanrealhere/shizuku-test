package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/CloudProvisioning;", "Landroid/os/Parcelable;", "", "", "a", "Ljava/util/List;", "getCouponBrandsLanguages", "()Ljava/util/List;", "couponBrandsLanguages", "b", "getMemberShipBrandsLanguages", "memberShipBrandsLanguages", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class CloudProvisioning implements Parcelable {
    public static final Parcelable.Creator<CloudProvisioning> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("couponBrandsLanguages")
    private final List<String> couponBrandsLanguages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("memberShipBrandsLanguages")
    private final List<String> memberShipBrandsLanguages;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<CloudProvisioning> {
        @Override // android.os.Parcelable.Creator
        public final CloudProvisioning createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new CloudProvisioning(parcel.createStringArrayList(), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final CloudProvisioning[] newArray(int i11) {
            return new CloudProvisioning[i11];
        }
    }

    public CloudProvisioning(ArrayList couponBrandsLanguages, ArrayList memberShipBrandsLanguages) {
        AbstractC6405j.m14278f(couponBrandsLanguages, "couponBrandsLanguages");
        AbstractC6405j.m14278f(memberShipBrandsLanguages, "memberShipBrandsLanguages");
        this.couponBrandsLanguages = couponBrandsLanguages;
        this.memberShipBrandsLanguages = memberShipBrandsLanguages;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudProvisioning)) {
            return false;
        }
        CloudProvisioning cloudProvisioning = (CloudProvisioning) obj;
        return AbstractC6405j.m14274b(this.couponBrandsLanguages, cloudProvisioning.couponBrandsLanguages) && AbstractC6405j.m14274b(this.memberShipBrandsLanguages, cloudProvisioning.memberShipBrandsLanguages);
    }

    public final int hashCode() {
        return this.memberShipBrandsLanguages.hashCode() + (this.couponBrandsLanguages.hashCode() * 31);
    }

    public final String toString() {
        return "CloudProvisioning(couponBrandsLanguages=" + this.couponBrandsLanguages + ", memberShipBrandsLanguages=" + this.memberShipBrandsLanguages + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeStringList(this.couponBrandsLanguages);
        dest.writeStringList(this.memberShipBrandsLanguages);
    }
}
