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
import com.samsung.android.sivs.p073ai.sdkcommon.language.IToneConvertService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ToneConverter {
    private static final String TAG = "ToneConverter";
    protected String featureName = "FEATURE_AI_GEN_TONE";
    protected LanguageServiceExecutor<IToneConvertService> mServiceExecutor;
    private final LanguageServiceExecutor<IOnDeviceService> onDeviceServiceExecutor;

    public ToneConverter(Context context) {
        Log.m9289d(TAG, TAG);
        this.onDeviceServiceExecutor = LanguageServiceExecutors.onDevice(context);
        createExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IToneConvertService) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$3(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
        this.onDeviceServiceExecutor.deInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toneConvert$0(AppInfo appInfo, String str, ToneType toneType, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IToneConvertService) this.mServiceExecutor.getService()).toneConverterWithHeader3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, toneType.name(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toneConvert$1(AppInfo appInfo, String str, String str2, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IToneConvertService) this.mServiceExecutor.getService()).toneConvertDynamicStyle(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, str2, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void createExecutor(Context context) {
        this.mServiceExecutor = LanguageServiceExecutors.toneConvert(context);
    }

    public void release() {
        Log.m9293i(TAG, "release: " + this.mServiceExecutor.isConnected());
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, false, new C3011r(13, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(10, this));
    }

    public Task<Result> toneConvert(AppInfo appInfo, String str, ToneType toneType) {
        return toneConvert(appInfo, str, toneType, new HashMap());
    }

    @Deprecated
    public void unLoadOndeviceModel(AppInfo appInfo) {
        OnDeviceRunnable onDeviceRunnable = new OnDeviceRunnable(this.onDeviceServiceExecutor);
        onDeviceRunnable.setAppInfo(appInfo);
        this.onDeviceServiceExecutor.execute(onDeviceRunnable);
    }

    public Task<Result> toneConvert(AppInfo appInfo, String str, ToneType toneType, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C2995b(this, appInfo, str, toneType, map, 10), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> toneConvert(AppInfo appInfo, String str, String str2) {
        return toneConvert(appInfo, str, str2, new HashMap());
    }

    public Task<Result> toneConvert(AppInfo appInfo, String str, String str2, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(this.featureName, appInfo.isStreamingMode(), new C2995b(this, appInfo, str, str2, map, 11), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
