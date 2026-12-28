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
import com.samsung.android.sivs.p073ai.sdkcommon.language.IEmojiAugmentationService;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IOnDeviceService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class EmojiAugmentor {
    private static final String TAG = "EmojiAugmentor";
    private final String featureName = "FEATURE_AI_GEN_EMOJI_AUGMENTATION";
    private final LanguageServiceExecutor<IEmojiAugmentationService> mServiceExecutor;
    private final LanguageServiceExecutor<IOnDeviceService> onDeviceServiceExecutor;

    public EmojiAugmentor(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = LanguageServiceExecutors.emojiAugmentation(context);
        this.onDeviceServiceExecutor = LanguageServiceExecutors.onDevice(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$emojiAugment$0(AppInfo appInfo, String str, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IEmojiAugmentationService) this.mServiceExecutor.getService()).augmentWithHeader3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$1(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IEmojiAugmentationService) this.mServiceExecutor.getService()).unLoadModel();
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

    public Task<Result> emojiAugment(AppInfo appInfo, String str) {
        return emojiAugment(appInfo, str, new HashMap());
    }

    public void release() {
        Log.m9293i(TAG, "release: " + this.mServiceExecutor.isConnected());
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_EMOJI_AUGMENTATION", false, new C3011r(5, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(2, this));
    }

    @Deprecated
    public void unLoadOndeviceModel(AppInfo appInfo) {
        this.onDeviceServiceExecutor.execute(new OnDeviceRunnable(this.onDeviceServiceExecutor));
    }

    public Task<Result> emojiAugment(AppInfo appInfo, String str, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_EMOJI_AUGMENTATION", appInfo.isStreamingMode(), new C2997d(this, appInfo, str, map, 3), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
