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
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartReplyService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SmartReplyer {
    private static final String TAG = "SmartReplyer";
    protected String featureName = "FEATURE_AI_GEN_SMART_REPLY";
    protected LanguageServiceExecutor<ISmartReplyService> mServiceExecutor;

    public SmartReplyer(Context context) {
        Log.m9289d(TAG, TAG);
        createExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$identifyLanguage$2(AppInfo appInfo, String str, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISmartReplyService) this.mServiceExecutor.getService()).identifyLanguage(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, llmServiceObserver2);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$3(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISmartReplyService) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$4(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$smartReply$0(AppInfo appInfo, String str, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISmartReplyService) this.mServiceExecutor.getService()).replyWithHeader3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$smartReply$1(AppInfo appInfo, String str, SmartReplyCategory smartReplyCategory, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISmartReplyService) this.mServiceExecutor.getService()).replyWithCategory(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, smartReplyCategory.getName(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.smartReply(context);
    }

    public Task<Result> identifyLanguage(AppInfo appInfo, String str) {
        Log.m9293i(TAG, "identifyLanguage: " + str);
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C3003j(this, appInfo, str, 2), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public void release() {
        Log.m9293i(TAG, "release: " + this.mServiceExecutor.isConnected());
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, false, new C3011r(9, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(6, this));
    }

    public Task<List<Result>> smartReply(AppInfo appInfo, String str) {
        return smartReply(appInfo, str, new HashMap());
    }

    public Task<List<Result>> smartReply(AppInfo appInfo, String str, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C2997d(this, appInfo, str, map, 5), new C2994a(1));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<List<Result>> smartReply(AppInfo appInfo, String str, SmartReplyCategory smartReplyCategory) {
        return smartReply(appInfo, str, smartReplyCategory, new HashMap());
    }

    public Task<List<Result>> smartReply(AppInfo appInfo, String str, SmartReplyCategory smartReplyCategory, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C2995b(this, appInfo, str, smartReplyCategory, map, 7), new C2994a(1));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
