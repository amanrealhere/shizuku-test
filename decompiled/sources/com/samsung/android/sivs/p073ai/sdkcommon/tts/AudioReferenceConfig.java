package com.samsung.android.sivs.p073ai.sdkcommon.tts;

import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.samsung.android.imagetranslation.common.Config;

/* JADX INFO: loaded from: classes2.dex */
public class AudioReferenceConfig implements Parcelable {
    public static final Parcelable.Creator<AudioReferenceConfig> CREATOR = new Parcelable.Creator<AudioReferenceConfig>() { // from class: com.samsung.android.sivs.ai.sdkcommon.tts.AudioReferenceConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioReferenceConfig createFromParcel(Parcel parcel) {
            return new AudioReferenceConfig(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioReferenceConfig[] newArray(int i11) {
            return new AudioReferenceConfig[i11];
        }
    };
    private ParcelFileDescriptor mAudioFileDescriptor;
    private Bundle mExtraParam;
    private int mSampleRate;
    private String mScript;
    private String mScriptLocale;

    public static class Builder {
        private AudioReferenceConfig mConfig = new AudioReferenceConfig();

        public AudioReferenceConfig build() {
            return this.mConfig;
        }

        public Builder setAudioFileDescriptor(int i11, ParcelFileDescriptor parcelFileDescriptor) {
            this.mConfig.setAudioFileDescriptor(i11, parcelFileDescriptor);
            return this;
        }

        public Builder setExtraParam(Bundle bundle) {
            this.mConfig.setExtraParam(bundle);
            return this;
        }

        public Builder setScript(String str, String str2) {
            this.mConfig.setScript(str, str2);
            return this;
        }
    }

    public /* synthetic */ AudioReferenceConfig(Parcel parcel, int i11) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ParcelFileDescriptor getAudioFileDescriptor() {
        return this.mAudioFileDescriptor;
    }

    public int getAudioSampleRate() {
        return this.mSampleRate;
    }

    public Bundle getExtraParam() {
        return this.mExtraParam;
    }

    public String getScript() {
        return this.mScript;
    }

    public String getScriptLocale() {
        return this.mScriptLocale;
    }

    public void setAudioFileDescriptor(int i11, ParcelFileDescriptor parcelFileDescriptor) {
        this.mSampleRate = i11;
        this.mAudioFileDescriptor = parcelFileDescriptor;
    }

    public void setExtraParam(Bundle bundle) {
        this.mExtraParam = bundle;
    }

    public void setScript(String str, String str2) {
        this.mScriptLocale = str;
        this.mScript = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mScriptLocale);
        parcel.writeString(this.mScript);
        parcel.writeInt(this.mSampleRate);
        parcel.writeParcelable(this.mAudioFileDescriptor, i11);
        parcel.writeBundle(this.mExtraParam);
    }

    public AudioReferenceConfig() {
        this.mScriptLocale = null;
        this.mScript = null;
        this.mSampleRate = Config.MAX_RESOLUTION_SUPPORTED;
        this.mAudioFileDescriptor = null;
        this.mExtraParam = null;
    }

    private AudioReferenceConfig(Parcel parcel) {
        this.mScriptLocale = null;
        this.mScript = null;
        this.mSampleRate = Config.MAX_RESOLUTION_SUPPORTED;
        this.mAudioFileDescriptor = null;
        this.mExtraParam = null;
        this.mScriptLocale = parcel.readString();
        this.mScript = parcel.readString();
        this.mSampleRate = parcel.readInt();
        this.mAudioFileDescriptor = (ParcelFileDescriptor) parcel.readParcelable(ParcelFileDescriptor.class.getClassLoader(), ParcelFileDescriptor.class);
        this.mExtraParam = parcel.readBundle(Bundle.class.getClassLoader());
    }
}
