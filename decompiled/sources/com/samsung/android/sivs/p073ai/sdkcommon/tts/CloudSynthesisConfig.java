package com.samsung.android.sivs.p073ai.sdkcommon.tts;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class CloudSynthesisConfig implements Parcelable {
    public static final Parcelable.Creator<CloudSynthesisConfig> CREATOR = new Parcelable.Creator<CloudSynthesisConfig>() { // from class: com.samsung.android.sivs.ai.sdkcommon.tts.CloudSynthesisConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CloudSynthesisConfig createFromParcel(Parcel parcel) {
            return new CloudSynthesisConfig(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CloudSynthesisConfig[] newArray(int i11) {
            return new CloudSynthesisConfig[i11];
        }
    };
    public static final int DEFAULT_BIT_RATE = 24000;
    public static final String DEFAULT_CODING = "opus";
    public static final int DEFAULT_SAMPLE_RATE = 24000;
    private int mBitRate;
    private String mCoding;
    private Bundle mExtraParam;
    private int mSampleRate;

    public static class Builder {
        private CloudSynthesisConfig mConfig = new CloudSynthesisConfig();

        public CloudSynthesisConfig build() {
            return this.mConfig;
        }

        public Builder setBitRate(int i11) {
            this.mConfig.setBitRate(i11);
            return this;
        }

        public Builder setCoding(String str) {
            this.mConfig.setCoding(str);
            return this;
        }

        public Builder setExtraParam(Bundle bundle) {
            this.mConfig.setExtraParam(bundle);
            return this;
        }

        public Builder setSampleRate(int i11) {
            this.mConfig.setSampleRate(i11);
            return this;
        }
    }

    public /* synthetic */ CloudSynthesisConfig(Parcel parcel, int i11) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBitRate() {
        return this.mBitRate;
    }

    public String getCoding() {
        return this.mCoding;
    }

    public Bundle getExtraParam() {
        return this.mExtraParam;
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public void setBitRate(int i11) {
        this.mBitRate = i11;
    }

    public void setCoding(String str) {
        this.mCoding = str;
    }

    public void setExtraParam(Bundle bundle) {
        this.mExtraParam = bundle;
    }

    public void setSampleRate(int i11) {
        this.mSampleRate = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.mSampleRate);
        parcel.writeString(this.mCoding);
        parcel.writeInt(this.mBitRate);
        parcel.writeBundle(this.mExtraParam);
    }

    public CloudSynthesisConfig() {
        this.mSampleRate = 24000;
        this.mCoding = DEFAULT_CODING;
        this.mBitRate = 24000;
        this.mExtraParam = null;
    }

    private CloudSynthesisConfig(Parcel parcel) {
        this.mSampleRate = 24000;
        this.mCoding = DEFAULT_CODING;
        this.mBitRate = 24000;
        this.mExtraParam = null;
        this.mSampleRate = parcel.readInt();
        this.mCoding = parcel.readString();
        this.mBitRate = parcel.readInt();
        this.mExtraParam = parcel.readBundle(Bundle.class.getClassLoader());
    }
}
