package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import com.samsung.android.sdk.scs.p071ai.language.service.OnDeviceRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IOnDeviceService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISummarizationService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Summarizer {
    private static final String TAG = "Summarizer";
    protected String featureName = "FEATURE_AI_GEN_SUMMARY";
    protected LanguageServiceExecutor<ISummarizationService> mServiceExecutor;
    private final LanguageServiceExecutor<IOnDeviceService> onDeviceServiceExecutor;

    public Summarizer(Context context) {
        Log.m9289d(TAG, TAG);
        this.onDeviceServiceExecutor = LanguageServiceExecutors.onDevice(context);
        createExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTokenCount$2(AppInfo appInfo, String str, SummarizeLevel summarizeLevel, SummarizeSubTask summarizeSubTask, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISummarizationService) this.mServiceExecutor.getService()).getTokenCount(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, summarizeLevel.name(), summarizeSubTask.name(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$3(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISummarizationService) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$4(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
        this.onDeviceServiceExecutor.deInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$summarize$0(AppInfo appInfo, String str, SummarizeLevel summarizeLevel, SummarizeSubTask summarizeSubTask, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISummarizationService) this.mServiceExecutor.getService()).summarizeWithHeader3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, "", "", summarizeLevel.name(), summarizeSubTask.name(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$summarizeOnDevice$1(AppInfo appInfo, String str, SummaryOnDeviceType summaryOnDeviceType, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            if (Feature.checkFeature(this.mServiceExecutor.context, "FEATURE_AI_ONDEVICE_SUMMARY_EXTRA_PROMPT") == 0) {
                ((ISummarizationService) this.mServiceExecutor.getService()).summarizeOnDeviceWithExtraPrompt(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, summaryOnDeviceType.getName(), llmServiceObserver2, map);
            } else {
                ((ISummarizationService) this.mServiceExecutor.getService()).summarizeOnDevice(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, summaryOnDeviceType.getName(), llmServiceObserver2);
            }
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.summarization(context);
    }

    public Task<Result> getTokenCount(AppInfo appInfo, String str, SummarizeLevel summarizeLevel, SummarizeSubTask summarizeSubTask) {
        return getTokenCount(appInfo, str, summarizeLevel, summarizeSubTask, new HashMap());
    }

    public void release() {
        Log.m9293i(TAG, "release: " + this.mServiceExecutor.isConnected());
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, false, new C3011r(12, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(9, this));
    }

    public Task<Result> summarize(AppInfo appInfo, String str, SummarizeLevel summarizeLevel, SummarizeSubTask summarizeSubTask) {
        return summarize(appInfo, str, summarizeLevel, summarizeSubTask, new HashMap());
    }

    public Task<Result> summarizeOnDevice(AppInfo appInfo, String str, SummaryOnDeviceType summaryOnDeviceType, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C2995b(this, appInfo, str, summaryOnDeviceType, map, 9), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    @Deprecated
    public void unLoadOndeviceModel(AppInfo appInfo) {
        OnDeviceRunnable onDeviceRunnable = new OnDeviceRunnable(this.onDeviceServiceExecutor);
        onDeviceRunnable.setAppInfo(appInfo);
        this.onDeviceServiceExecutor.execute(onDeviceRunnable);
    }

    public Task<Result> getTokenCount(AppInfo appInfo, String str, SummarizeLevel summarizeLevel, SummarizeSubTask summarizeSubTask, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C3033w(this, appInfo, str, summarizeLevel, summarizeSubTask, map, 0), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> summarize(AppInfo appInfo, String str, SummarizeLevel summarizeLevel, SummarizeSubTask summarizeSubTask, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C3033w(this, appInfo, str, summarizeLevel, summarizeSubTask, map, 1), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> summarizeOnDevice(AppInfo appInfo, String str, SummaryOnDeviceType summaryOnDeviceType) {
        return summarizeOnDevice(appInfo, str, summaryOnDeviceType, new HashMap());
    }
}
