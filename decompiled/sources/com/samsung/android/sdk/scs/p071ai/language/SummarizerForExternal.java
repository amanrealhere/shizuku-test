package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;

/* JADX INFO: loaded from: classes2.dex */
public class SummarizerForExternal extends Summarizer {
    public SummarizerForExternal(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.Summarizer
    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.summarizationForExternal(context);
        this.featureName = "FEATURE_AI_GEN_SUMMARY_FOR_EXTERNAL";
    }
}
