package com.samsung.android.sivs.p073ai.sdkcommon.tts;

import android.media.AudioAttributes;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class SpeechConfig implements Parcelable {
    public static final Parcelable.Creator<SpeechConfig> CREATOR = new Parcelable.Creator<SpeechConfig>() { // from class: com.samsung.android.sivs.ai.sdkcommon.tts.SpeechConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpeechConfig createFromParcel(Parcel parcel) {
            return new SpeechConfig(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpeechConfig[] newArray(int i11) {
            return new SpeechConfig[i11];
        }
    };
    public static final int DEFAULT_END_SILENCE = 500;
    public static final float DEFAULT_PITCH = 1.0f;
    public static final float DEFAULT_SPEECH_RATE = 1.0f;
    public static final int DEFAULT_STREAM_TYPE = 3;
    private AudioAttributes mAudioAttributes;
    private AudioReferenceConfig mAudioReferenceConfig;
    private CloudSynthesisConfig mCloudSynthesisConfig;
    private int mEndSilence;
    private Bundle mExtraParam;
    private IncrementalSynthesisConfig mIncrementalSynthesisConfig;
    private float mPitch;
    private float mSpeechRate;
    private int mStreamType;

    public static class Builder {
        private SpeechConfig mConfig = new SpeechConfig();

        public SpeechConfig build() {
            return this.mConfig;
        }

        public Builder setAudioAttributes(AudioAttributes audioAttributes) {
            this.mConfig.setAudioAttributes(audioAttributes);
            return this;
        }

        public Builder setAudioReferenceConfig(AudioReferenceConfig audioReferenceConfig) {
            this.mConfig.setAudioReferenceConfig(audioReferenceConfig);
            return this;
        }

        public Builder setCloudSynthesisConfig(CloudSynthesisConfig cloudSynthesisConfig) {
            this.mConfig.setCloudSynthesisConfig(cloudSynthesisConfig);
            return this;
        }

        public Builder setEndSilence(int i11) {
            this.mConfig.setEndSilence(i11);
            return this;
        }

        public Builder setExtraParam(Bundle bundle) {
            this.mConfig.setExtraParam(bundle);
            return this;
        }

        public Builder setIncrementalSynthesisConfig(IncrementalSynthesisConfig incrementalSynthesisConfig) {
            this.mConfig.setIncrementalSynthesisConfig(incrementalSynthesisConfig);
            return this;
        }

        public Builder setPitch(float f11) {
            this.mConfig.setPitch(f11);
            return this;
        }

        public Builder setSpeechRate(float f11) {
            this.mConfig.setSpeechRate(f11);
            return this;
        }

        public Builder setStreamType(int i11) {
            this.mConfig.setStreamType(i11);
            return this;
        }
    }

    public /* synthetic */ SpeechConfig(Parcel parcel, int i11) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AudioAttributes getAudioAttributes() {
        return this.mAudioAttributes;
    }

    public AudioReferenceConfig getAudioReferenceConfig() {
        return this.mAudioReferenceConfig;
    }

    public CloudSynthesisConfig getCloudSynthesisConfig() {
        return this.mCloudSynthesisConfig;
    }

    public int getEndSilence() {
        return this.mEndSilence;
    }

    public Bundle getExtraParam() {
        return this.mExtraParam;
    }

    public IncrementalSynthesisConfig getIncrementalSynthesisConfig() {
        return this.mIncrementalSynthesisConfig;
    }

    public float getPitch() {
        return this.mPitch;
    }

    public float getSpeechRate() {
        return this.mSpeechRate;
    }

    public int getStreamType() {
        return this.mStreamType;
    }

    public void setAudioAttributes(AudioAttributes audioAttributes) {
        this.mAudioAttributes = audioAttributes;
    }

    public void setAudioReferenceConfig(AudioReferenceConfig audioReferenceConfig) {
        this.mAudioReferenceConfig = audioReferenceConfig;
    }

    public void setCloudSynthesisConfig(CloudSynthesisConfig cloudSynthesisConfig) {
        this.mCloudSynthesisConfig = cloudSynthesisConfig;
    }

    public void setEndSilence(int i11) {
        this.mEndSilence = i11;
    }

    public void setExtraParam(Bundle bundle) {
        this.mExtraParam = bundle;
    }

    public void setIncrementalSynthesisConfig(IncrementalSynthesisConfig incrementalSynthesisConfig) {
        this.mIncrementalSynthesisConfig = incrementalSynthesisConfig;
    }

    public void setPitch(float f11) {
        this.mPitch = f11;
    }

    public void setSpeechRate(float f11) {
        this.mSpeechRate = f11;
    }

    public void setStreamType(int i11) {
        this.mStreamType = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeFloat(this.mSpeechRate);
        parcel.writeFloat(this.mPitch);
        parcel.writeInt(this.mEndSilence);
        parcel.writeInt(this.mStreamType);
        parcel.writeParcelable(this.mAudioAttributes, i11);
        parcel.writeParcelable(this.mIncrementalSynthesisConfig, i11);
        parcel.writeParcelable(this.mAudioReferenceConfig, i11);
        parcel.writeParcelable(this.mCloudSynthesisConfig, i11);
        parcel.writeBundle(this.mExtraParam);
    }

    public SpeechConfig() {
        this.mSpeechRate = 1.0f;
        this.mPitch = 1.0f;
        this.mEndSilence = 500;
        this.mStreamType = 3;
        this.mAudioAttributes = null;
        this.mIncrementalSynthesisConfig = null;
        this.mAudioReferenceConfig = null;
        this.mCloudSynthesisConfig = new CloudSynthesisConfig();
        this.mExtraParam = null;
    }

    private SpeechConfig(Parcel parcel) {
        this.mSpeechRate = 1.0f;
        this.mPitch = 1.0f;
        this.mEndSilence = 500;
        this.mStreamType = 3;
        this.mAudioAttributes = null;
        this.mIncrementalSynthesisConfig = null;
        this.mAudioReferenceConfig = null;
        this.mCloudSynthesisConfig = new CloudSynthesisConfig();
        this.mExtraParam = null;
        this.mSpeechRate = parcel.readFloat();
        this.mPitch = parcel.readFloat();
        this.mEndSilence = parcel.readInt();
        this.mStreamType = parcel.readInt();
        this.mAudioAttributes = (AudioAttributes) parcel.readParcelable(AudioAttributes.class.getClassLoader(), AudioAttributes.class);
        this.mIncrementalSynthesisConfig = (IncrementalSynthesisConfig) parcel.readParcelable(IncrementalSynthesisConfig.class.getClassLoader(), IncrementalSynthesisConfig.class);
        this.mAudioReferenceConfig = (AudioReferenceConfig) parcel.readParcelable(AudioReferenceConfig.class.getClassLoader(), AudioReferenceConfig.class);
        this.mCloudSynthesisConfig = (CloudSynthesisConfig) parcel.readParcelable(CloudSynthesisConfig.class.getClassLoader(), CloudSynthesisConfig.class);
        this.mExtraParam = parcel.readBundle(Bundle.class.getClassLoader());
    }
}
