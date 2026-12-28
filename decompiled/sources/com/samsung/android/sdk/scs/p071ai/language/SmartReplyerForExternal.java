package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;

/* JADX INFO: loaded from: classes2.dex */
public class SmartReplyerForExternal extends SmartReplyer {
    public SmartReplyerForExternal(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.SmartReplyer
    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.smartReplyForExternal(context);
        this.featureName = "FEATURE_AI_GEN_SMART_REPLY_FOR_EXTERNAL";
    }
}
