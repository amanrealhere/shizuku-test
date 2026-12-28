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
import com.samsung.android.sivs.p073ai.sdkcommon.language.IClassificationService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Classifier {
    private static final String TAG = "Classifier";
    private final LanguageServiceExecutor<IClassificationService> mServiceExecutor;

    public Classifier(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = LanguageServiceExecutors.classification(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$classify$0(AppInfo appInfo, String str, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IClassificationService) this.mServiceExecutor.getService()).classify3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Task<Result> classify(AppInfo appInfo, String str) {
        return classify(appInfo, str, new HashMap());
    }

    public void release() {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("release: "), TAG);
        this.mServiceExecutor.deInit();
    }

    public Task<Result> classify(AppInfo appInfo, String str, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_SIVS_CLASSIFICATION", appInfo.isStreamingMode(), new C2997d(this, appInfo, str, map, 1), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
