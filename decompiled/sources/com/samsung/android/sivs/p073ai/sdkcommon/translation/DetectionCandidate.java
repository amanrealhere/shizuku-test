package com.samsung.android.sivs.p073ai.sdkcommon.translation;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class DetectionCandidate implements Parcelable {
    public static final Parcelable.Creator<DetectionCandidate> CREATOR = new Parcelable.Creator<DetectionCandidate>() { // from class: com.samsung.android.sivs.ai.sdkcommon.translation.DetectionCandidate.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DetectionCandidate createFromParcel(Parcel parcel) {
            return new DetectionCandidate(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DetectionCandidate[] newArray(int i11) {
            return new DetectionCandidate[i11];
        }
    };
    public String languageCode;
    public float probability;

    public DetectionCandidate(String str, float f11) {
        this.languageCode = str;
        this.probability = f11;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.languageCode);
        parcel.writeFloat(this.probability);
    }

    public DetectionCandidate(Parcel parcel) {
        this.languageCode = parcel.readString();
        this.probability = parcel.readFloat();
    }
}
