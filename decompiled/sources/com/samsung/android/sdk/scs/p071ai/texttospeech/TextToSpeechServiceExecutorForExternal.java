package com.samsung.android.sdk.scs.p071ai.texttospeech;

import android.content.Context;
import android.content.Intent;
import com.samsung.android.sdk.scs.base.utils.ConnectionHelper;

/* JADX INFO: loaded from: classes2.dex */
public class TextToSpeechServiceExecutorForExternal extends TextToSpeechServiceExecutor {
    public TextToSpeechServiceExecutorForExternal(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.texttospeech.TextToSpeechServiceExecutor, com.samsung.android.sdk.scs.base.connection.ServiceExecutor
    public Intent getServiceIntent() {
        return ConnectionHelper.getTextToSpeechServiceIntentForExternal();
    }
}
