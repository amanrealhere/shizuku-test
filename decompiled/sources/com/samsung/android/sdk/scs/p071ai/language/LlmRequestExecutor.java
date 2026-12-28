package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class LlmRequestExecutor {
    private LlmRequestExecutor() {
    }

    public static <T> Task<T> execute(LanguageServiceExecutor<?> languageServiceExecutor, LlmRequestParams llmRequestParams, Function<ServiceRequestBundle, LlmServiceRunnable<T>> function) {
        ServiceRequestBundle serviceRequestBundleCreateServiceRequest = llmRequestParams.createServiceRequest();
        try {
            return (Task<T>) languageServiceExecutor.executeRequest(function.apply(serviceRequestBundleCreateServiceRequest));
        } catch (Throwable th2) {
            serviceRequestBundleCreateServiceRequest.close();
            throw th2;
        }
    }
}
