package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;

/* JADX INFO: loaded from: classes2.dex */
public class WritingComposerForExternal extends WritingComposer {
    public WritingComposerForExternal(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.language.WritingComposer
    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.writingComposerForExternal(context);
        this.isExternalServiceExecutor = true;
    }
}
