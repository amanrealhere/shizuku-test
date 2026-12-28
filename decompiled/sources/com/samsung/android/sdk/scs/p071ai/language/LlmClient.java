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
import com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmClientService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class LlmClient {
    private static final String TAG = "LlmClient";
    private final String featureName = "FEATURE_SIS_LLM_CLIENT";
    private final LanguageServiceExecutor<ILlmClientService> mServiceExecutor;

    public LlmClient(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = createExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ILlmClientService) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$3(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$request$0(AppInfo appInfo, ServiceRequestBundle serviceRequestBundle, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ILlmClientService) this.mServiceExecutor.getService()).requestWithParams(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), serviceRequestBundle.getBundle(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LlmServiceRunnable lambda$request$1(AppInfo appInfo, Map map, ServiceRequestBundle serviceRequestBundle) {
        boolean zIsStreamingMode = appInfo.isStreamingMode();
        C2997d c2997d = new C2997d(this, appInfo, serviceRequestBundle, map, 0);
        int i11 = 0;
        C2994a c2994a = new C2994a(i11);
        Objects.requireNonNull(serviceRequestBundle);
        return new LlmServiceRunnable("FEATURE_SIS_LLM_CLIENT", zIsStreamingMode, c2997d, c2994a, new RunnableC2998e(i11, serviceRequestBundle));
    }

    public LanguageServiceExecutor<ILlmClientService> createExecutor(Context context) {
        return LanguageServiceExecutors.llmClient(context);
    }

    public void release() {
        Log.m9293i(TAG, "release: " + this.mServiceExecutor.isConnected());
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_SIS_LLM_CLIENT", false, new C3011r(7, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(4, this));
    }

    public Task<Result> request(AppInfo appInfo, LlmRequestParams llmRequestParams) {
        return request(appInfo, llmRequestParams, new HashMap());
    }

    public Task<Result> request(final AppInfo appInfo, LlmRequestParams llmRequestParams, final Map<String, String> map) {
        return LlmRequestExecutor.execute(this.mServiceExecutor, llmRequestParams, new Function() { // from class: com.samsung.android.sdk.scs.ai.language.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f18355a.lambda$request$1(appInfo, map, (ServiceRequestBundle) obj);
            }
        });
    }
}
