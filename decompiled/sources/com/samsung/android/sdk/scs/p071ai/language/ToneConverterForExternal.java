package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;

/* JADX INFO: loaded from: classes2.dex */
public class ToneConverterForExternal extends ToneConverter {
    public ToneConverterForExternal(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.ToneConverter
    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.toneConvertForExternal(context);
        this.featureName = "FEATURE_AI_GEN_TONE_FOR_EXTERNAL";
    }
}
