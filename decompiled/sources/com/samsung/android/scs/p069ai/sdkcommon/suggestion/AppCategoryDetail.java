package com.samsung.android.scs.p069ai.sdkcommon.suggestion;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class AppCategoryDetail implements Parcelable {
    public static final Parcelable.Creator<AppCategoryDetail> CREATOR = new Parcelable.Creator<AppCategoryDetail>() { // from class: com.samsung.android.scs.ai.sdkcommon.suggestion.AppCategoryDetail.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppCategoryDetail createFromParcel(Parcel parcel) {
            return AppCategoryDetail.readAppCategoryDataFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppCategoryDetail[] newArray(int i11) {
            return new AppCategoryDetail[i11];
        }
    };
    private int mCategoryId;
    private String mCategoryString;
    private String mPackageName;

    private AppCategoryDetail() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AppCategoryDetail readAppCategoryDataFromParcel(Parcel parcel) {
        AppCategoryDetail appCategoryDetail = new AppCategoryDetail();
        appCategoryDetail.mPackageName = parcel.readString();
        appCategoryDetail.mCategoryString = parcel.readString();
        appCategoryDetail.mCategoryId = parcel.readInt();
        return appCategoryDetail;
    }

    private void writeAppCategoryDataToParcel(Parcel parcel, AppCategoryDetail appCategoryDetail) {
        parcel.writeString(appCategoryDetail.mPackageName);
        parcel.writeString(appCategoryDetail.mCategoryString);
        parcel.writeInt(appCategoryDetail.mCategoryId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCategoryId() {
        return this.mCategoryId;
    }

    public String getCategoryString() {
        return this.mCategoryString;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public void setCategoryId(int i11) {
        this.mCategoryId = i11;
    }

    public void setCategoryString(String str) {
        this.mCategoryString = str;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AppCategoryDetail{mPackageName='");
        sb2.append(this.mPackageName);
        sb2.append("', mCategoryString='");
        sb2.append(this.mCategoryString);
        sb2.append("', mCategoryId=");
        return AbstractC0073a.m166r(sb2, this.mCategoryId, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        writeAppCategoryDataToParcel(parcel, this);
    }

    public AppCategoryDetail(String str, String str2, int i11) {
        this.mPackageName = str;
        this.mCategoryString = str2;
        this.mCategoryId = i11;
    }
}
