package com.samsung.android.sdk.scs.p071ai.texttospeech;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.SpeechConfig;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.TextToSpeechConst;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.Voice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class TextToSpeech {
    protected static final boolean DEBUG = false;
    protected static final String LOCALE_DELIMITER = "-";
    protected static final String TAG = "ScsApi@TTS";
    protected Context mContext;
    protected TextToSpeechServiceExecutor mTTSServiceExecutor = null;
    protected Voice mVoice = null;
    protected final Bundle mParams = new Bundle();
    protected SpeechConfig mSpeechConfig = null;

    public interface OnConntectListener {
        void onConnected(int i11);

        void onDisconnected();

        void onVoiceUpdated(List<Voice> list);
    }

    public TextToSpeech(Context context) {
        this.mContext = null;
        this.mContext = context;
        createExecutor(context);
    }

    public static Locale convertLocaleCodeToLocale(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, LOCALE_DELIMITER);
        String strNextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "";
        String strNextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "";
        if (strNextToken.equals("") || strNextToken2.equals("")) {
            return null;
        }
        return new Locale(strNextToken, strNextToken2);
    }

    private static String convertLocaleToLocaleCode(Locale locale) {
        if (locale == null) {
            return "";
        }
        return locale.getISO3Language() + LOCALE_DELIMITER + locale.getISO3Country();
    }

    private Bundle getParams(Bundle bundle) {
        if (bundle == null || bundle.isEmpty()) {
            return this.mParams;
        }
        Bundle bundle2 = new Bundle(this.mParams);
        bundle2.putAll(bundle);
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$bindCloudSynthesizer$1(OnConntectListener onConntectListener, Task task) {
        if (task.isSuccessful() || onConntectListener == null) {
            return;
        }
        onConntectListener.onConnected(-2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$bindPrivateCloudSynthesizer$3(OnConntectListener onConntectListener, Task task) {
        if (task.isSuccessful() || onConntectListener == null) {
            return;
        }
        onConntectListener.onConnected(-2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$bindSynthesizer$0(OnConntectListener onConntectListener, Task task) {
        if (task.isSuccessful() || onConntectListener == null) {
            return;
        }
        onConntectListener.onConnected(-2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$bindSystemSynthesizer$2(OnConntectListener onConntectListener, Task task) {
        if (task.isSuccessful() || onConntectListener == null) {
            return;
        }
        onConntectListener.onConnected(-2);
    }

    public int bindCloudSynthesizer(final OnConntectListener onConntectListener) {
        CreateCloudSynthesizerRunnable createCloudSynthesizerRunnable = new CreateCloudSynthesizerRunnable(this.mTTSServiceExecutor, new ISynthesizerInitCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.2
            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onConnected(int i11) throws RemoteException {
                Log.i(TextToSpeech.TAG, "onConnected : " + i11);
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onConnected(i11);
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onDisconnected() throws RemoteException {
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onDisconnected();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onVoiceUpdated(List<Voice> list) throws RemoteException {
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onVoiceUpdated(list);
                }
            }
        });
        this.mTTSServiceExecutor.execute(createCloudSynthesizerRunnable);
        createCloudSynthesizerRunnable.getTask().addOnCompleteListener(new C3048a(onConntectListener, 3));
        return 0;
    }

    public int bindPrivateCloudSynthesizer(final OnConntectListener onConntectListener) {
        CreatePrivateCloudSynthesizerRunnable createPrivateCloudSynthesizerRunnable = new CreatePrivateCloudSynthesizerRunnable(this.mTTSServiceExecutor, new ISynthesizerInitCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.4
            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onConnected(int i11) throws RemoteException {
                Log.i(TextToSpeech.TAG, "onConnected : " + i11);
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onConnected(i11);
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onDisconnected() throws RemoteException {
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onDisconnected();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onVoiceUpdated(List<Voice> list) throws RemoteException {
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onVoiceUpdated(list);
                }
            }
        });
        this.mTTSServiceExecutor.execute(createPrivateCloudSynthesizerRunnable);
        createPrivateCloudSynthesizerRunnable.getTask().addOnCompleteListener(new C3048a(onConntectListener, 2));
        return 0;
    }

    public int bindSynthesizer(final OnConntectListener onConntectListener) {
        CreateSynthesizerRunnable createSynthesizerRunnable = new CreateSynthesizerRunnable(this.mTTSServiceExecutor, new ISynthesizerInitCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.1
            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onConnected(int i11) throws RemoteException {
                Log.i(TextToSpeech.TAG, "onConnected : " + i11);
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onConnected(i11);
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onDisconnected() throws RemoteException {
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onDisconnected();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onVoiceUpdated(List<Voice> list) throws RemoteException {
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onVoiceUpdated(list);
                }
            }
        });
        this.mTTSServiceExecutor.execute(createSynthesizerRunnable);
        createSynthesizerRunnable.getTask().addOnCompleteListener(new C3048a(onConntectListener, 1));
        return 0;
    }

    public int bindSystemSynthesizer(final OnConntectListener onConntectListener) {
        CreateSystemSynthesizerRunnable createSystemSynthesizerRunnable = new CreateSystemSynthesizerRunnable(this.mTTSServiceExecutor, new ISynthesizerInitCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.3
            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onConnected(int i11) throws RemoteException {
                Log.i(TextToSpeech.TAG, "onConnected : " + i11);
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onConnected(i11);
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onDisconnected() throws RemoteException {
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onDisconnected();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesizerInitCallback
            public void onVoiceUpdated(List<Voice> list) throws RemoteException {
                OnConntectListener onConntectListener2 = onConntectListener;
                if (onConntectListener2 != null) {
                    onConntectListener2.onVoiceUpdated(list);
                }
            }
        });
        this.mTTSServiceExecutor.execute(createSystemSynthesizerRunnable);
        createSystemSynthesizerRunnable.getTask().addOnCompleteListener(new C3048a(onConntectListener, 4));
        return 0;
    }

    public int changePlaybackSpeed(float f11) {
        if (!checkConnection()) {
            return -1;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().changePlaybackSpeed(this.mTTSServiceExecutor.callerName(), iCallerId, f11);
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public boolean checkConnection() {
        if (this.mTTSServiceExecutor.getTTService() != null) {
            return true;
        }
        Log.e(TAG, "error : not connected to synthesizer.");
        return false;
    }

    public void createExecutor(Context context) {
        this.mTTSServiceExecutor = new TextToSpeechServiceExecutor(context);
    }

    public List<String> getAvailableLanguages() {
        if (!checkConnection()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            List<String> availableLocales = this.mTTSServiceExecutor.getTTService().getAvailableLocales(this.mTTSServiceExecutor.callerName(), iCallerId);
            if (availableLocales == null || availableLocales.size() <= 0) {
                return arrayList;
            }
            arrayList.addAll(availableLocales);
            return arrayList;
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return arrayList;
        }
    }

    public List<Locale> getAvailableLocales() {
        if (!checkConnection()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            List<String> availableLocales = this.mTTSServiceExecutor.getTTService().getAvailableLocales(this.mTTSServiceExecutor.callerName(), iCallerId);
            if (availableLocales != null && availableLocales.size() > 0) {
                Iterator<String> it = availableLocales.iterator();
                while (it.hasNext()) {
                    arrayList.add(convertLocaleCodeToLocale(it.next()));
                }
            }
            return arrayList;
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return arrayList;
        }
    }

    public int getAvailableSynthesizerCount() {
        if (!checkConnection()) {
            return -1;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().getAvailableSynthesizerCount(this.mTTSServiceExecutor.callerName(), iCallerId);
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return 0;
        }
    }

    public int getMaxInputLength() {
        return TextToSpeechConst.MAX_SPEECH_INPUT;
    }

    public List<String> getSupportLanguages() {
        if (!checkConnection()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            List<String> supportLocales = this.mTTSServiceExecutor.getTTService().getSupportLocales(this.mTTSServiceExecutor.callerName(), iCallerId);
            if (supportLocales == null || supportLocales.size() <= 0) {
                return arrayList;
            }
            arrayList.addAll(supportLocales);
            return arrayList;
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return arrayList;
        }
    }

    public List<Locale> getSupportLocales() {
        if (!checkConnection()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            List<String> supportLocales = this.mTTSServiceExecutor.getTTService().getSupportLocales(this.mTTSServiceExecutor.callerName(), iCallerId);
            if (supportLocales != null && supportLocales.size() > 0) {
                Iterator<String> it = supportLocales.iterator();
                while (it.hasNext()) {
                    arrayList.add(convertLocaleCodeToLocale(it.next()));
                }
            }
            return arrayList;
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return arrayList;
        }
    }

    public Voice getVoice(String str, String str2, String str3) {
        if (!checkConnection()) {
            return null;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        String strCallerName = this.mTTSServiceExecutor.callerName();
        if (str != null && str2 != null && str3 != null) {
            try {
                return this.mTTSServiceExecutor.getTTService().getVoice(strCallerName, iCallerId, str, str2, str3);
            } catch (RemoteException e2) {
                Log.e(TAG, e2.getMessage());
            }
        }
        return null;
    }

    public Set<Voice> getVoices() {
        if (!checkConnection()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            List<Voice> voices = this.mTTSServiceExecutor.getTTService().getVoices(this.mTTSServiceExecutor.callerName(), iCallerId);
            if (voices == null || voices.size() <= 0) {
                return hashSet;
            }
            hashSet.addAll(voices);
            return hashSet;
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return hashSet;
        }
    }

    public int isLanguageAvailable(String str, String str2, String str3) {
        if (!checkConnection()) {
            return -4;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        String strCallerName = this.mTTSServiceExecutor.callerName();
        if (str == null || str2 == null || str3 == null) {
            return -1;
        }
        try {
            return this.mTTSServiceExecutor.getTTService().isLanguageAvailable(strCallerName, iCallerId, str, str2, str3);
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int setAudioAttributes(AudioAttributes audioAttributes) {
        this.mParams.putParcelable(TextToSpeechConst.PARAM_KEY_AUDIO_ATTRIBUTES, audioAttributes);
        return 0;
    }

    public int setEndSilence(int i11) {
        this.mParams.putInt(TextToSpeechConst.PARAM_KEY_END_SILENCE, i11);
        return 0;
    }

    public int setPitch(float f11) {
        this.mParams.putFloat(TextToSpeechConst.PARAM_KEY_PITCH, f11);
        return 0;
    }

    public int setSpeechConfig(SpeechConfig speechConfig) {
        this.mSpeechConfig = speechConfig;
        return 0;
    }

    public int setSpeechRate(float f11) {
        this.mParams.putFloat(TextToSpeechConst.PARAM_KEY_SPEECH_RATE, f11);
        return 0;
    }

    public int setStreamType(int i11) {
        this.mParams.putInt(TextToSpeechConst.PARAM_KEY_STREAM_TYPE, i11);
        return 0;
    }

    public int setVoice(Voice voice) {
        if (!checkConnection()) {
            return -4;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        String strCallerName = this.mTTSServiceExecutor.callerName();
        int voice2 = -1;
        if (voice != null) {
            try {
                voice2 = this.mTTSServiceExecutor.getTTService().setVoice(strCallerName, iCallerId, voice);
                if (voice2 != 0) {
                    return voice2;
                }
                this.mVoice = voice;
                return voice2;
            } catch (RemoteException e2) {
                Log.e(TAG, e2.getMessage());
            }
        }
        return voice2;
    }

    public int shutdown() {
        if (!checkConnection()) {
            return -4;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().releaseSynthesizer(this.mTTSServiceExecutor.callerName(), iCallerId);
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int speak(CharSequence charSequence, Voice voice, int i11, Bundle bundle, String str, final SynthesizeProgressListener synthesizeProgressListener) {
        if (!checkConnection()) {
            return -4;
        }
        if (charSequence == null || charSequence.equals("")) {
            Log.i(TAG, "speak : empty input.");
            return -31;
        }
        if (charSequence.length() > 4000) {
            Log.e(TAG, "speak error : ERROR_INVALID_REQUEST_EXCEED_MAX_INPUT_LENGTH");
            return -32;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().speak(this.mTTSServiceExecutor.callerName(), iCallerId, voice, charSequence, i11, getParams(bundle), str, new ISynthesisCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.5
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onDone(String str2) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onDone(str2);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onError(String str2, int i12) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onError(str2, i12);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onProgress(String str2, byte[] bArr, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onProgress(str2, bArr, i12, i13);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onRangeStart(String str2, int i12, int i13, int i14) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onRangeStart(str2, i12, i13, i14);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onStart(String str2, int i12, int i13, int i14) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onStart(str2, i12, i13, i14);
                    }
                }
            });
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int stop() {
        if (!checkConnection()) {
            return -4;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().stop(this.mTTSServiceExecutor.callerName(), iCallerId);
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int synthesize(CharSequence charSequence, Voice voice, Bundle bundle, String str, final SynthesizeProgressListener synthesizeProgressListener) {
        if (!checkConnection()) {
            return -4;
        }
        if (charSequence == null || charSequence.equals("")) {
            Log.i(TAG, "synthesize : empty input.");
            return -31;
        }
        if (charSequence.length() > 4000) {
            Log.e(TAG, "synthesize error : ERROR_INVALID_REQUEST_EXCEED_MAX_INPUT_LENGTH");
            return -32;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().synthesize(this.mTTSServiceExecutor.callerName(), iCallerId, voice, charSequence, getParams(bundle), str, new ISynthesisCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.7
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onDone(String str2) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onDone(str2);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onError(String str2, int i11) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onError(str2, i11);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onProgress(String str2, byte[] bArr, int i11, int i12) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onProgress(str2, bArr, i11, i12);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onRangeStart(String str2, int i11, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onRangeStart(str2, i11, i12, i13);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onStart(String str2, int i11, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onStart(str2, i11, i12, i13);
                    }
                }
            });
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int synthesizeToFile(CharSequence charSequence, Voice voice, ParcelFileDescriptor parcelFileDescriptor, Bundle bundle, String str, final SynthesizeProgressListener synthesizeProgressListener) {
        if (!checkConnection()) {
            return -4;
        }
        if (charSequence == null || charSequence.equals("")) {
            Log.i(TAG, "synthesizeToFile : empty input.");
            return -31;
        }
        if (charSequence.length() > 4000) {
            Log.e(TAG, "synthesizeToFile error : ERROR_INVALID_REQUEST_EXCEED_MAX_INPUT_LENGTH");
            return -32;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().synthesizeToFile(this.mTTSServiceExecutor.callerName(), iCallerId, voice, charSequence, parcelFileDescriptor, getParams(bundle), str, new ISynthesisCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.9
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onDone(String str2) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onDone(str2);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onError(String str2, int i11) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onError(str2, i11);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onProgress(String str2, byte[] bArr, int i11, int i12) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onProgress(str2, bArr, i11, i12);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onRangeStart(String str2, int i11, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onRangeStart(str2, i11, i12, i13);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onStart(String str2, int i11, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onStart(str2, i11, i12, i13);
                    }
                }
            });
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public Voice getVoice(Locale locale) {
        if (!checkConnection()) {
            return null;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        String strCallerName = this.mTTSServiceExecutor.callerName();
        if (locale != null) {
            try {
                return this.mTTSServiceExecutor.getTTService().getVoice(strCallerName, iCallerId, locale.getLanguage(), locale.getCountry(), locale.getVariant());
            } catch (RemoteException e2) {
                Log.e(TAG, e2.getMessage());
            }
        }
        return null;
    }

    public int isLanguageAvailable(Locale locale) {
        if (!checkConnection()) {
            return -4;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        String strCallerName = this.mTTSServiceExecutor.callerName();
        if (locale == null) {
            return -1;
        }
        try {
            return this.mTTSServiceExecutor.getTTService().isLanguageAvailable(strCallerName, iCallerId, locale.getLanguage(), locale.getCountry(), locale.getVariant());
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int setVoice(Locale locale) {
        if (!checkConnection()) {
            return -4;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        String strCallerName = this.mTTSServiceExecutor.callerName();
        int voice = -1;
        if (locale != null) {
            try {
                Voice voice2 = this.mTTSServiceExecutor.getTTService().getVoice(strCallerName, iCallerId, locale.getLanguage(), locale.getCountry(), locale.getVariant());
                if (voice2 != null) {
                    voice = this.mTTSServiceExecutor.getTTService().setVoice(strCallerName, iCallerId, voice2);
                    if (voice != 0) {
                        return voice;
                    }
                    this.mVoice = voice2;
                    return voice;
                }
            } catch (RemoteException e2) {
                Log.e(TAG, e2.getMessage());
            }
        }
        return voice;
    }

    public Set<Voice> getVoices(String str) {
        if (!checkConnection()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            List<Voice> voicesWithLocale = this.mTTSServiceExecutor.getTTService().getVoicesWithLocale(this.mTTSServiceExecutor.callerName(), iCallerId, str);
            if (voicesWithLocale == null || voicesWithLocale.size() <= 0) {
                return hashSet;
            }
            hashSet.addAll(voicesWithLocale);
            return hashSet;
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return hashSet;
        }
    }

    public int speak(CharSequence charSequence, int i11, Bundle bundle, String str, SynthesizeProgressListener synthesizeProgressListener) {
        Voice voice = this.mVoice;
        if (voice == null) {
            return -33;
        }
        return speak(charSequence, voice, i11, bundle, str, synthesizeProgressListener);
    }

    public int synthesize(CharSequence charSequence, Bundle bundle, String str, SynthesizeProgressListener synthesizeProgressListener) {
        Voice voice = this.mVoice;
        if (voice == null) {
            return -33;
        }
        return synthesize(charSequence, voice, bundle, str, synthesizeProgressListener);
    }

    public int synthesizeToFile(CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, Bundle bundle, String str, SynthesizeProgressListener synthesizeProgressListener) {
        Voice voice = this.mVoice;
        if (voice == null) {
            return -33;
        }
        return synthesizeToFile(charSequence, voice, parcelFileDescriptor, bundle, str, synthesizeProgressListener);
    }

    public int speak(CharSequence charSequence, Bundle bundle, String str, SynthesizeProgressListener synthesizeProgressListener) {
        return speak(charSequence, 0, bundle, str, synthesizeProgressListener);
    }

    public int synthesize(CharSequence charSequence, Voice voice, SpeechConfig speechConfig, String str, final SynthesizeProgressListener synthesizeProgressListener) {
        if (!checkConnection()) {
            return -4;
        }
        if (charSequence == null || charSequence.equals("")) {
            Log.i(TAG, "synthesize : empty input.");
            return -31;
        }
        if (charSequence.length() > 4000) {
            Log.e(TAG, "synthesize error : ERROR_INVALID_REQUEST_EXCEED_MAX_INPUT_LENGTH");
            return -32;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().synthesizeWithSpeechConfig(this.mTTSServiceExecutor.callerName(), iCallerId, voice, charSequence, speechConfig, str, new ISynthesisCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.8
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onDone(String str2) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onDone(str2);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onError(String str2, int i11) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onError(str2, i11);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onProgress(String str2, byte[] bArr, int i11, int i12) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onProgress(str2, bArr, i11, i12);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onRangeStart(String str2, int i11, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onRangeStart(str2, i11, i12, i13);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onStart(String str2, int i11, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onStart(str2, i11, i12, i13);
                    }
                }
            });
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int synthesizeToFile(CharSequence charSequence, Voice voice, ParcelFileDescriptor parcelFileDescriptor, SpeechConfig speechConfig, String str, final SynthesizeProgressListener synthesizeProgressListener) {
        if (!checkConnection()) {
            return -4;
        }
        if (charSequence == null || charSequence.equals("")) {
            Log.i(TAG, "synthesizeToFile : empty input.");
            return -31;
        }
        if (charSequence.length() > 4000) {
            Log.e(TAG, "synthesizeToFile error : ERROR_INVALID_REQUEST_EXCEED_MAX_INPUT_LENGTH");
            return -32;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().synthesizeToFileWithSpeechConfig(this.mTTSServiceExecutor.callerName(), iCallerId, voice, charSequence, parcelFileDescriptor, speechConfig, str, new ISynthesisCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.10
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onDone(String str2) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onDone(str2);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onError(String str2, int i11) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onError(str2, i11);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onProgress(String str2, byte[] bArr, int i11, int i12) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onProgress(str2, bArr, i11, i12);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onRangeStart(String str2, int i11, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onRangeStart(str2, i11, i12, i13);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onStart(String str2, int i11, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onStart(str2, i11, i12, i13);
                    }
                }
            });
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int speak(CharSequence charSequence, Voice voice, int i11, SpeechConfig speechConfig, String str, final SynthesizeProgressListener synthesizeProgressListener) {
        if (!checkConnection()) {
            return -4;
        }
        if (charSequence == null || charSequence.equals("")) {
            Log.i(TAG, "speak : empty input.");
            return -31;
        }
        if (charSequence.length() > 4000) {
            Log.e(TAG, "speak error : ERROR_INVALID_REQUEST_EXCEED_MAX_INPUT_LENGTH");
            return -32;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        try {
            return this.mTTSServiceExecutor.getTTService().speakWithSpeechConfig(this.mTTSServiceExecutor.callerName(), iCallerId, voice, charSequence, i11, speechConfig, str, new ISynthesisCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.texttospeech.TextToSpeech.6
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onDone(String str2) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onDone(str2);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onError(String str2, int i12) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onError(str2, i12);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onProgress(String str2, byte[] bArr, int i12, int i13) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onProgress(str2, bArr, i12, i13);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onRangeStart(String str2, int i12, int i13, int i14) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onRangeStart(str2, i12, i13, i14);
                    }
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
                public void onStart(String str2, int i12, int i13, int i14) throws RemoteException {
                    SynthesizeProgressListener synthesizeProgressListener2 = synthesizeProgressListener;
                    if (synthesizeProgressListener2 != null) {
                        synthesizeProgressListener2.onStart(str2, i12, i13, i14);
                    }
                }
            });
        } catch (RemoteException e2) {
            Log.e(TAG, e2.getMessage());
            return -1;
        }
    }

    public int setVoice(String str, String str2, String str3) {
        if (!checkConnection()) {
            return -4;
        }
        int iCallerId = this.mTTSServiceExecutor.callerId();
        String strCallerName = this.mTTSServiceExecutor.callerName();
        int voice = -1;
        if (str != null && str2 != null && str3 != null) {
            try {
                Voice voice2 = this.mTTSServiceExecutor.getTTService().getVoice(strCallerName, iCallerId, str, str2, str3);
                if (voice2 != null) {
                    voice = this.mTTSServiceExecutor.getTTService().setVoice(strCallerName, iCallerId, voice2);
                    if (voice != 0) {
                        return voice;
                    }
                    this.mVoice = voice2;
                    return voice;
                }
            } catch (RemoteException e2) {
                Log.e(TAG, e2.getMessage());
            }
        }
        return voice;
    }

    public Set<Voice> getVoices(Locale locale) {
        return getVoices(convertLocaleToLocaleCode(locale));
    }

    public int synthesize(CharSequence charSequence, SpeechConfig speechConfig, String str, SynthesizeProgressListener synthesizeProgressListener) {
        Voice voice = this.mVoice;
        if (voice == null) {
            return -33;
        }
        return synthesize(charSequence, voice, speechConfig, str, synthesizeProgressListener);
    }

    public int synthesizeToFile(CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, SpeechConfig speechConfig, String str, SynthesizeProgressListener synthesizeProgressListener) {
        Voice voice = this.mVoice;
        if (voice == null) {
            return -33;
        }
        return synthesizeToFile(charSequence, voice, parcelFileDescriptor, speechConfig, str, synthesizeProgressListener);
    }

    public int speak(CharSequence charSequence, int i11, SpeechConfig speechConfig, String str, SynthesizeProgressListener synthesizeProgressListener) {
        Voice voice = this.mVoice;
        if (voice == null) {
            return -33;
        }
        return speak(charSequence, voice, i11, speechConfig, str, synthesizeProgressListener);
    }

    public int synthesize(CharSequence charSequence, String str, SynthesizeProgressListener synthesizeProgressListener) {
        SpeechConfig speechConfig = this.mSpeechConfig;
        return speechConfig != null ? synthesize(charSequence, speechConfig, str, synthesizeProgressListener) : synthesize(charSequence, this.mParams, str, synthesizeProgressListener);
    }

    public int synthesizeToFile(CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, String str, SynthesizeProgressListener synthesizeProgressListener) {
        SpeechConfig speechConfig = this.mSpeechConfig;
        return speechConfig != null ? synthesizeToFile(charSequence, parcelFileDescriptor, speechConfig, str, synthesizeProgressListener) : synthesizeToFile(charSequence, parcelFileDescriptor, this.mParams, str, synthesizeProgressListener);
    }

    public int speak(CharSequence charSequence, int i11, String str, SynthesizeProgressListener synthesizeProgressListener) {
        SpeechConfig speechConfig = this.mSpeechConfig;
        return speechConfig != null ? speak(charSequence, i11, speechConfig, str, synthesizeProgressListener) : speak(charSequence, i11, this.mParams, str, synthesizeProgressListener);
    }

    public int synthesize(CharSequence charSequence, Voice voice, String str, SynthesizeProgressListener synthesizeProgressListener) {
        SpeechConfig speechConfig = this.mSpeechConfig;
        return speechConfig != null ? synthesize(charSequence, voice, speechConfig, str, synthesizeProgressListener) : synthesize(charSequence, voice, this.mParams, str, synthesizeProgressListener);
    }

    public int synthesizeToFile(CharSequence charSequence, Voice voice, ParcelFileDescriptor parcelFileDescriptor, String str, SynthesizeProgressListener synthesizeProgressListener) {
        SpeechConfig speechConfig = this.mSpeechConfig;
        return speechConfig != null ? synthesizeToFile(charSequence, voice, parcelFileDescriptor, speechConfig, str, synthesizeProgressListener) : synthesizeToFile(charSequence, voice, parcelFileDescriptor, this.mParams, str, synthesizeProgressListener);
    }

    public int speak(CharSequence charSequence, Voice voice, int i11, String str, SynthesizeProgressListener synthesizeProgressListener) {
        SpeechConfig speechConfig = this.mSpeechConfig;
        return speechConfig != null ? speak(charSequence, voice, i11, speechConfig, str, synthesizeProgressListener) : speak(charSequence, voice, i11, this.mParams, str, synthesizeProgressListener);
    }

    public int speak(CharSequence charSequence, String str, SynthesizeProgressListener synthesizeProgressListener) {
        Voice voice = this.mVoice;
        if (voice == null) {
            return -33;
        }
        SpeechConfig speechConfig = this.mSpeechConfig;
        return speechConfig != null ? speak(charSequence, voice, 0, speechConfig, str, synthesizeProgressListener) : speak(charSequence, voice, 0, this.mParams, str, synthesizeProgressListener);
    }

    public int speak(CharSequence charSequence, SpeechConfig speechConfig, String str, SynthesizeProgressListener synthesizeProgressListener) {
        return speak(charSequence, 0, speechConfig, str, synthesizeProgressListener);
    }

    public int speak(CharSequence charSequence, Voice voice, String str, SynthesizeProgressListener synthesizeProgressListener) {
        SpeechConfig speechConfig = this.mSpeechConfig;
        return speechConfig != null ? speak(charSequence, voice, 0, speechConfig, str, synthesizeProgressListener) : speak(charSequence, voice, 0, this.mParams, str, synthesizeProgressListener);
    }
}
