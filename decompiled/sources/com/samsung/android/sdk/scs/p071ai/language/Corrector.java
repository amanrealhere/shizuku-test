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
import com.samsung.android.sdk.scs.p071ai.language.service.OnDeviceRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IOnDeviceService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Corrector {
    private static final String TAG = "Corrector";
    protected String featureName = "FEATURE_AI_GEN_CORRECTION";
    protected LanguageServiceExecutor<ICorrectionService> mServiceExecutor;
    private final LanguageServiceExecutor<IOnDeviceService> onDeviceServiceExecutor;

    public Corrector(Context context) {
        Log.m9289d(TAG, TAG);
        this.onDeviceServiceExecutor = LanguageServiceExecutors.onDevice(context);
        createExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$correct$0(AppInfo appInfo, String str, CorrectionSubTask correctionSubTask, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ICorrectionService) this.mServiceExecutor.getService()).correctWithHeader3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, correctionSubTask.name(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$1(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ICorrectionService) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
        this.onDeviceServiceExecutor.deInit();
    }

    public Task<Result> correct(AppInfo appInfo, String str, CorrectionSubTask correctionSubTask) {
        return correct(appInfo, str, correctionSubTask, new HashMap());
    }

    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.correction(context);
    }

    public void release() {
        Log.m9293i(TAG, "release: " + this.mServiceExecutor.isConnected());
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, false, new C3011r(4, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(1, this));
    }

    @Deprecated
    public void unLoadOndeviceModel(AppInfo appInfo) {
        OnDeviceRunnable onDeviceRunnable = new OnDeviceRunnable(this.onDeviceServiceExecutor);
        onDeviceRunnable.setAppInfo(appInfo);
        this.onDeviceServiceExecutor.execute(onDeviceRunnable);
    }

    public Task<Result> correct(AppInfo appInfo, String str, CorrectionSubTask correctionSubTask, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C2995b(this, appInfo, str, correctionSubTask, map, 0), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
