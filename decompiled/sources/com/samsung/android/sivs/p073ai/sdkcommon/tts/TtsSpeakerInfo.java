package com.samsung.android.sivs.p073ai.sdkcommon.tts;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class TtsSpeakerInfo implements Parcelable {
    public static final Parcelable.Creator<TtsSpeakerInfo> CREATOR = new Parcelable.Creator<TtsSpeakerInfo>() { // from class: com.samsung.android.sivs.ai.sdkcommon.tts.TtsSpeakerInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TtsSpeakerInfo createFromParcel(Parcel parcel) {
            return new TtsSpeakerInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TtsSpeakerInfo[] newArray(int i11) {
            return new TtsSpeakerInfo[i11];
        }
    };
    private final String displayName;

    /* JADX INFO: renamed from: id */
    private final String f18633id;

    public TtsSpeakerInfo(String str, String str2) {
        this.f18633id = str;
        this.displayName = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof TtsSpeakerInfo)) {
            return false;
        }
        return this.f18633id.equals(((TtsSpeakerInfo) obj).f18633id);
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getId() {
        return this.f18633id;
    }

    public int hashCode() {
        return Objects.hash(this.f18633id);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Speaker {id='");
        sb2.append(this.f18633id);
        sb2.append("', Name='");
        return AbstractC0073a.m167s(sb2, this.displayName, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f18633id);
        parcel.writeString(this.displayName);
    }

    public TtsSpeakerInfo(Parcel parcel) {
        this.f18633id = parcel.readString();
        this.displayName = parcel.readString();
    }
}
