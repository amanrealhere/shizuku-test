package com.samsung.android.sdk.scs.p071ai.texttospeech;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class TextToSpeechForExternal extends TextToSpeech {
    public TextToSpeechForExternal(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.texttospeech.TextToSpeech
    public void createExecutor(Context context) {
        this.mTTSServiceExecutor = new TextToSpeechServiceExecutorForExternal(context);
    }
}
