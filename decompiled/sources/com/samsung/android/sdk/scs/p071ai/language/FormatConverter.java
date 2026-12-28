package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IFormatConversionService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FormatConverter {
    private static final String TAG = "FormatConverter";
    private final String featureName = "FEATURE_AI_GEN_SUGGESTION";
    private final LanguageServiceExecutor<IFormatConversionService> mServiceExecutor;

    public FormatConverter(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = LanguageServiceExecutors.formatConversion(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$convert$0(AppInfo appInfo, String str, FormatConversionType formatConversionType, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IFormatConversionService) this.mServiceExecutor.getService()).convert(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, formatConversionType.name(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Task<Result> convert(AppInfo appInfo, String str, FormatConversionType formatConversionType) {
        return convert(appInfo, str, formatConversionType, new HashMap());
    }

    public void release() {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("release: "), TAG);
        this.mServiceExecutor.deInit();
    }

    public Task<Result> convert(AppInfo appInfo, String str, FormatConversionType formatConversionType, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_SUGGESTION", appInfo.isStreamingMode(), new C2995b(this, appInfo, str, formatConversionType, map, 4), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
