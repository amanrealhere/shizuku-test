package com.samsung.android.sdk.scs.p071ai.asr;

import android.os.Bundle;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public interface SpeechRecognitionListener {
    void onError(int i11, String str, Bundle bundle);

    default void onLocaleChanged(Locale locale, Bundle bundle) {
        System.out.println("onLocaleUpdate : " + locale);
    }

    void onPartialResults(String str, Bundle bundle);

    default void onProgressUpdate(int i11, Bundle bundle) {
        System.out.println("onProgressUpdate : " + i11);
    }

    void onResults(String str, Bundle bundle);
}
