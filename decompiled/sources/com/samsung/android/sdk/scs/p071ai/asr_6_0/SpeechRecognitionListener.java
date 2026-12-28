package com.samsung.android.sdk.scs.p071ai.asr_6_0;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public interface SpeechRecognitionListener {
    void onError(int i11, String str, Bundle bundle);

    void onPartialResults(String str, Bundle bundle);

    void onResults(String str, Bundle bundle);
}
