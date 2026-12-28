package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.util.Log;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.language.data.LlmCloudUsage;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmCloudUsageRequestRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IUsageService;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/language/LlmCloudUsageRequest;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "serviceExecutor", "Lcom/samsung/android/sdk/scs/ai/language/service/LanguageServiceExecutor;", "Lcom/samsung/android/sivs/ai/sdkcommon/language/IUsageService;", "requestUsage", "Lcom/samsung/android/sdk/scs/base/tasks/Task;", "Lcom/samsung/android/sdk/scs/ai/language/data/LlmCloudUsage;", "appInfo", "Lcom/samsung/android/sdk/scs/ai/language/AppInfo;", "domain", "", ScpmApiContract.Key.PACKAGE_NAME, "yyyymmddStart", "", "yyyymmddEnd", "Companion", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LlmCloudUsageRequest {
    public static final String TAG = "Usage";
    private final Context context;
    private LanguageServiceExecutor<IUsageService> serviceExecutor;

    public LlmCloudUsageRequest(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        LanguageServiceExecutor<IUsageService> languageServiceExecutorUsage = LanguageServiceExecutors.usage(context);
        AbstractC6405j.m14277e(languageServiceExecutorUsage, "usage(...)");
        this.serviceExecutor = languageServiceExecutorUsage;
        Log.d(TAG, TAG);
    }

    public final Context getContext() {
        return this.context;
    }

    public final Task<LlmCloudUsage> requestUsage(AppInfo appInfo, String domain, String packageName, int yyyymmddStart, int yyyymmddEnd) {
        AbstractC6405j.m14278f(appInfo, "appInfo");
        AbstractC6405j.m14278f(domain, "domain");
        AbstractC6405j.m14278f(packageName, "packageName");
        LlmCloudUsageRequestRunnable llmCloudUsageRequestRunnable = new LlmCloudUsageRequestRunnable(this.serviceExecutor);
        llmCloudUsageRequestRunnable.setAppInfo(appInfo);
        llmCloudUsageRequestRunnable.setDomain(domain);
        llmCloudUsageRequestRunnable.setPackageName(packageName);
        llmCloudUsageRequestRunnable.setYyyymmddStart(yyyymmddStart);
        llmCloudUsageRequestRunnable.setYyyymmddEnd(yyyymmddEnd);
        this.serviceExecutor.execute(llmCloudUsageRequestRunnable);
        Task<LlmCloudUsage> task = llmCloudUsageRequestRunnable.getTask();
        AbstractC6405j.m14277e(task, "getTask(...)");
        return task;
    }
}
