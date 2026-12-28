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
import com.samsung.android.sivs.p073ai.sdkcommon.language.IOnDeviceService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCoverService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SmartCoverer {
    private static final String TAG = "SmartCoverer";
    private final String featureName = "FEATURE_AI_GEN_SMART_COVER";
    private final LanguageServiceExecutor<ISmartCoverService> mServiceExecutor;
    private final LanguageServiceExecutor<IOnDeviceService> onDeviceServiceExecutor;

    public SmartCoverer(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = LanguageServiceExecutors.smartCover(context);
        this.onDeviceServiceExecutor = LanguageServiceExecutors.onDevice(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$1(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISmartCoverService) this.mServiceExecutor.getService()).unLoadModel();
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$smartCover$0(AppInfo appInfo, String str, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISmartCoverService) this.mServiceExecutor.getService()).coverWithHeader3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void release() {
        Log.m9293i(TAG, "release: " + this.mServiceExecutor.isConnected());
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_SMART_COVER", false, new C3011r(8, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(5, this));
    }

    public Task<Result> smartCover(AppInfo appInfo, String str) {
        return smartCover(appInfo, str, new HashMap());
    }

    @Deprecated
    public void unLoadOndeviceModel(AppInfo appInfo) {
        OnDeviceRunnable onDeviceRunnable = new OnDeviceRunnable(this.onDeviceServiceExecutor);
        onDeviceRunnable.setAppInfo(appInfo);
        this.onDeviceServiceExecutor.execute(onDeviceRunnable);
    }

    public Task<Result> smartCover(AppInfo appInfo, String str, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_SMART_COVER", appInfo.isStreamingMode(), new C2997d(this, appInfo, str, map, 4), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
