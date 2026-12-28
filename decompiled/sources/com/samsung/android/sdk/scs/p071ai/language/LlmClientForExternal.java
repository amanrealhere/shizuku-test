package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmClientService;

/* JADX INFO: loaded from: classes2.dex */
public class LlmClientForExternal extends LlmClient {
    public LlmClientForExternal(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.LlmClient
    public LanguageServiceExecutor<ILlmClientService> createExecutor(Context context) {
        return LanguageServiceExecutors.llmClientForExternal(context);
    }
}
