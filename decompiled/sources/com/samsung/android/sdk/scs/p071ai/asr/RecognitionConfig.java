package com.samsung.android.sdk.scs.p071ai.asr;

import android.os.Bundle;
import android.util.ArraySet;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerFeature;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.SpeechRecognitionConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public class RecognitionConfig {
    private static final String TAG = "RecognitionConfig";
    private AudioInfo audioInfo;
    private boolean enableDetailedSegment;
    private boolean enableOverlappedSpeakerDiarisation;
    private boolean enabledAudioCompression;
    private boolean enabledPartial;
    private boolean isCensored;
    private Locale locale;
    private Bundle mExtraBundle;
    private Locale mTargetLocale;
    private int sdNotifyIntervalTime;
    private SDRecordingType sdRecordingType;
    private ServerInfo serverInfo;

    @SpeechRecognitionConst.ServerType
    private int serverType;
    private boolean speakerDiarisation;
    private ConnectionType type;
    private Set<DictationType> dictationType = new ArraySet();
    private int viewType = 0;
    private boolean enabledProgress = false;
    private long mVoiceFilterId = -1;

    public static class Builder {
        private Locale locale;
        private Locale targetLocale;
        private boolean enabledPartial = false;
        private boolean enabledAudioCompression = false;
        private boolean isCensored = false;
        private ConnectionType type = ConnectionType.NETWORK;

        @SpeechRecognitionConst.ServerType
        private int serverType = 0;
        private final Set<DictationType> dictationType = new ArraySet();
        private ServerInfo serverInfo = null;
        private int viewType = 0;
        private boolean speakerDiarisation = false;
        private int sdNotifyIntervalTime = 0;
        private SDRecordingType sdRecordingType = SDRecordingType.TYPE_NORMAL;
        private Bundle bundle = null;
        private boolean enabledProgress = false;
        private boolean lid = false;
        private Locale[] locs = null;
        private long voiceFilterId = -1;
        private boolean enableDetailedSegment = false;
        private boolean enableOverlappedSpeakerDiarisation = false;
        private AudioInfo audioInfo = new AudioInfo();

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Set lambda$addDictationType$0(Stream stream) {
            return (Set) stream.collect(Collectors.toSet());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ServerInfo lambda$build$2() {
            return Environment.getCurrentServerInfo(ServerFeature.DICTATION_ASR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Set lambda$removeDictationType$1(Stream stream) {
            return (Set) stream.collect(Collectors.toSet());
        }

        public Builder addDictationType(DictationType... dictationTypeArr) {
            this.dictationType.addAll((Collection) Optional.ofNullable(dictationTypeArr).map(new C2944g(0)).map(new C2944g(1)).orElseGet(new C2945h(5)));
            return this;
        }

        public RecognitionConfig build() {
            RecognitionConfig recognitionConfig = new RecognitionConfig();
            if (this.lid) {
                recognitionConfig.setLocale(Locale.ROOT);
                if (this.bundle == null) {
                    this.bundle = new Bundle();
                }
                this.bundle.putSerializable(SpeechRecognitionConst.Key.PRIMARY_LOCALE, this.locale);
            } else {
                recognitionConfig.setLocale(this.locale);
            }
            recognitionConfig.setConnectionType(this.type);
            recognitionConfig.enablePartialResult(this.enabledPartial);
            recognitionConfig.enableAudioCompression(this.enabledAudioCompression);
            recognitionConfig.enableCensor(this.isCensored);
            recognitionConfig.enableProgress(this.enabledProgress);
            recognitionConfig.setServerType(this.serverType);
            recognitionConfig.setViewType(this.viewType);
            recognitionConfig.setDictationTypes(this.dictationType);
            recognitionConfig.setServerInfo((ServerInfo) Optional.ofNullable(this.serverInfo).orElseGet(new C2945h(6)));
            recognitionConfig.setSpeakerDiarisation(this.speakerDiarisation);
            recognitionConfig.setTargetLocale(this.targetLocale);
            recognitionConfig.setExtras(this.bundle);
            int i11 = this.sdNotifyIntervalTime;
            if (i11 > 0) {
                recognitionConfig.setSDNotifyIntervalTime(i11);
            }
            recognitionConfig.setSdRecordingType(this.sdRecordingType);
            recognitionConfig.ignoreDictationByView();
            recognitionConfig.setVoiceFilterId(this.voiceFilterId);
            recognitionConfig.enableDetailedSegment(this.enableDetailedSegment);
            recognitionConfig.setEnableOverlappedSpeakerDiarisation(this.enableOverlappedSpeakerDiarisation);
            recognitionConfig.setAudioInfo(this.audioInfo);
            return recognitionConfig;
        }

        public Builder enableAudioCompression(boolean z9) {
            this.enabledAudioCompression = z9;
            return this;
        }

        public Builder enableCensor(boolean z9) {
            this.isCensored = z9;
            return this;
        }

        public Builder enableDetailedSegment(boolean z9) {
            this.enableDetailedSegment = z9;
            return this;
        }

        public Builder enableLocaleRecognition(boolean z9) {
            this.lid = z9;
            return this;
        }

        public Builder enableOverlappedSpeakerDiarisation(boolean z9) {
            this.enableOverlappedSpeakerDiarisation = z9;
            return this;
        }

        public Builder enablePartialResult(boolean z9) {
            this.enabledPartial = z9;
            return this;
        }

        public Builder enableProgress(boolean z9) {
            this.enabledProgress = z9;
            return this;
        }

        public Builder enableSpeakerDiarisation(boolean z9) {
            this.speakerDiarisation = z9;
            return this;
        }

        public Builder generateVoiceFilterId() {
            this.voiceFilterId = 0L;
            return this;
        }

        public Builder putExtras(Bundle bundle) {
            if (bundle != null && !bundle.isEmpty()) {
                if (this.bundle == null) {
                    this.bundle = new Bundle();
                }
                this.bundle.putAll(bundle);
            }
            return this;
        }

        public Builder removeDictationType(DictationType... dictationTypeArr) {
            this.dictationType.removeAll((Collection) Optional.ofNullable(dictationTypeArr).map(new C2944g(0)).map(new C2944g(2)).orElseGet(new C2945h(5)));
            return this;
        }

        public Builder setAlternativeLocales(Locale... localeArr) {
            this.locs = localeArr;
            Bundle bundle = new Bundle();
            ArrayList<String> arrayList = new ArrayList<>();
            Stream.of((Object[]) this.locs).map(new C2944g(3)).forEach(new C2948k(1, arrayList));
            bundle.putStringArrayList(SpeechRecognitionConst.Key.ALTERNATIVE_LOCALE, arrayList);
            putExtras(bundle);
            return this;
        }

        public Builder setAudioInfo(AudioInfo audioInfo) {
            Objects.requireNonNull(audioInfo, "audioInfo must not be null");
            this.audioInfo = audioInfo;
            return this;
        }

        public Builder setLocale(Locale locale) {
            this.locale = locale;
            if (this.targetLocale == null) {
                this.targetLocale = locale;
            }
            return this;
        }

        public Builder setSDNotifyIntervalTime(int i11) {
            this.sdNotifyIntervalTime = i11;
            return this;
        }

        public Builder setSdRecordingType(SDRecordingType sDRecordingType) {
            this.sdRecordingType = sDRecordingType;
            return this;
        }

        public Builder setServerInfo(ServerInfo serverInfo) {
            this.serverInfo = serverInfo;
            return this;
        }

        public Builder setServerType(@SpeechRecognitionConst.ServerType int i11) {
            this.serverType = i11;
            return this;
        }

        public Builder setTargetLocale(Locale locale) {
            this.targetLocale = locale;
            return this;
        }

        public Builder setType(ConnectionType connectionType) {
            this.type = connectionType;
            return this;
        }

        public Builder setViewType(int i11) {
            this.viewType = i11;
            return this;
        }

        public Builder setVoiceFilterId(long j11) {
            if (j11 > 0) {
                this.voiceFilterId = j11;
            }
            return this;
        }
    }

    private void disableSpakerDiarisation() {
        if (this.type != ConnectionType.LOCAL) {
            this.speakerDiarisation = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableDetailedSegment(boolean z9) {
        this.enableDetailedSegment = z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudioInfo(AudioInfo audioInfo) {
        this.audioInfo = audioInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnableOverlappedSpeakerDiarisation(boolean z9) {
        this.enableOverlappedSpeakerDiarisation = z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetLocale(Locale locale) {
        this.mTargetLocale = locale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVoiceFilterId(long j11) {
        this.mVoiceFilterId = j11;
    }

    public void enableAudioCompression(boolean z9) {
        this.enabledAudioCompression = z9;
    }

    public void enableCensor(boolean z9) {
        this.isCensored = z9;
    }

    public void enablePartialResult(boolean z9) {
        this.enabledPartial = z9;
    }

    public void enableProgress(boolean z9) {
        this.enabledProgress = z9;
    }

    public boolean enabledPartialResult() {
        return this.enabledPartial;
    }

    public AudioInfo getAudioInfo() {
        return this.audioInfo;
    }

    public ConnectionType getConnectionType() {
        return this.type;
    }

    public Set<DictationType> getDictationTypes() {
        return (Set) Optional.ofNullable(this.dictationType).orElseGet(new C2945h(5));
    }

    public boolean getEnableOverlappedSpeakerDiarisation() {
        return this.enableOverlappedSpeakerDiarisation;
    }

    public Bundle getExtras() {
        return this.mExtraBundle;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public int getSdNotifyIntervalTime() {
        return this.sdNotifyIntervalTime;
    }

    public SDRecordingType getSdRecordingType() {
        return this.sdRecordingType;
    }

    public ServerInfo getServerInfo() {
        return this.serverInfo;
    }

    @SpeechRecognitionConst.ServerType
    public int getServerType() {
        return this.serverType;
    }

    public Locale getTargetLocale() {
        return this.mTargetLocale;
    }

    public long getVoiceFilterId() {
        return this.mVoiceFilterId;
    }

    public boolean hasExtras() {
        Bundle bundle = this.mExtraBundle;
        return (bundle == null || bundle.isEmpty()) ? false : true;
    }

    public void ignoreDictationByView() {
        if (this.viewType != 3) {
            return;
        }
        Set<DictationType> set = this.dictationType;
        DictationType dictationType = DictationType.TYPING;
        if (set.contains(dictationType)) {
            Log.m9289d(TAG, "ignored Dictation by View due to view type");
            this.dictationType.remove(dictationType);
        }
    }

    public boolean isCensored() {
        return this.isCensored;
    }

    public boolean isEnabledAudioCompression() {
        return this.enabledAudioCompression;
    }

    public boolean isEnabledDetailedSegment() {
        return this.enableDetailedSegment;
    }

    public boolean isSpeakerDiarisation() {
        return this.speakerDiarisation;
    }

    public boolean needProgress() {
        return this.enabledProgress;
    }

    public void setConnectionType(ConnectionType connectionType) {
        this.type = connectionType;
    }

    public void setDictationTypes(Set<DictationType> set) {
        this.dictationType = set;
    }

    public void setExtras(Bundle bundle) {
        this.mExtraBundle = bundle;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    public void setSDNotifyIntervalTime(int i11) {
        this.sdNotifyIntervalTime = i11;
    }

    public void setSdRecordingType(SDRecordingType sDRecordingType) {
        this.sdRecordingType = sDRecordingType;
    }

    public void setServerInfo(ServerInfo serverInfo) {
        this.serverInfo = serverInfo;
    }

    public void setServerType(@SpeechRecognitionConst.ServerType int i11) {
        this.serverType = i11;
    }

    public void setSpeakerDiarisation(boolean z9) {
        this.speakerDiarisation = z9;
    }

    public void setViewType(int i11) {
        this.viewType = i11;
    }
}
