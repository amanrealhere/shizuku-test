package com.samsung.android.sivs.p073ai.sdkcommon.tts;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class IncrementalSynthesisConfig implements Parcelable {
    public static final Parcelable.Creator<IncrementalSynthesisConfig> CREATOR = new Parcelable.Creator<IncrementalSynthesisConfig>() { // from class: com.samsung.android.sivs.ai.sdkcommon.tts.IncrementalSynthesisConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IncrementalSynthesisConfig createFromParcel(Parcel parcel) {
            return new IncrementalSynthesisConfig(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IncrementalSynthesisConfig[] newArray(int i11) {
            return new IncrementalSynthesisConfig[i11];
        }
    };
    private boolean mBOS;
    private boolean mEOS;
    private Bundle mExtraParam;
    private String mUID;

    public static class Builder {
        private IncrementalSynthesisConfig mConfig = new IncrementalSynthesisConfig();

        public IncrementalSynthesisConfig build() {
            return this.mConfig;
        }

        public Builder setBeginningOfSynthesis(boolean z9) {
            this.mConfig.setBeginningOfSynthesis(z9);
            return this;
        }

        public Builder setEndOfSynthesis(boolean z9) {
            this.mConfig.setEndOfSynthesis(z9);
            return this;
        }

        public Builder setExtraParam(Bundle bundle) {
            this.mConfig.setExtraParam(bundle);
            return this;
        }

        public Builder setUtteranceId(String str) {
            this.mConfig.setUtteranceId(str);
            return this;
        }
    }

    public /* synthetic */ IncrementalSynthesisConfig(Parcel parcel, int i11) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean getBeginningOfSynthesis() {
        return this.mBOS;
    }

    public boolean getEndOfSynthesis() {
        return this.mEOS;
    }

    public Bundle getExtraParam() {
        return this.mExtraParam;
    }

    public String getUtteranceId() {
        return this.mUID;
    }

    public void setBeginningOfSynthesis(boolean z9) {
        this.mBOS = z9;
    }

    public void setEndOfSynthesis(boolean z9) {
        this.mEOS = z9;
    }

    public void setExtraParam(Bundle bundle) {
        this.mExtraParam = bundle;
    }

    public void setUtteranceId(String str) {
        this.mUID = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mUID);
        parcel.writeBoolean(this.mBOS);
        parcel.writeBoolean(this.mEOS);
        parcel.writeBundle(this.mExtraParam);
    }

    public IncrementalSynthesisConfig() {
        this.mUID = null;
        this.mBOS = false;
        this.mEOS = false;
        this.mExtraParam = null;
    }

    private IncrementalSynthesisConfig(Parcel parcel) {
        this.mUID = null;
        this.mBOS = false;
        this.mEOS = false;
        this.mExtraParam = null;
        this.mUID = parcel.readString();
        this.mBOS = parcel.readBoolean();
        this.mEOS = parcel.readBoolean();
        this.mExtraParam = parcel.readBundle(Bundle.class.getClassLoader());
    }
}
