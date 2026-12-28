package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;

/* JADX INFO: loaded from: classes2.dex */
public class CorrectorForExternal extends Corrector {
    public CorrectorForExternal(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.Corrector
    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.correctionForExternal(context);
        this.featureName = "FEATURE_AI_GEN_CORRECTION_FOR_EXTERNAL";
    }
}
