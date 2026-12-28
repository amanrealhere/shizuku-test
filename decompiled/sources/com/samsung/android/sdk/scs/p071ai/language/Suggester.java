package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.ParcelFileDescriptor;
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
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISuggestionService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Suggester {
    private static final String TAG = "Suggester";
    private final String featureName = "FEATURE_AI_GEN_SUGGESTION";
    private final LanguageServiceExecutor<ISuggestionService> mServiceExecutor;

    public Suggester(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = LanguageServiceExecutors.suggestion(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$5(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISuggestionService) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$6(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reportGeneration$3(AppInfo appInfo, String str, String str2, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISuggestionService) this.mServiceExecutor.getService()).reportGeneration(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, str2, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$suggestion$0(AppInfo appInfo, String str, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISuggestionService) this.mServiceExecutor.getService()).suggestionWithHeader(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$suggestion$1(AppInfo.RequestType requestType, AppInfo appInfo, String str, SuggestionCategory suggestionCategory, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            if (requestType == AppInfo.RequestType.CLOUD) {
                ((ISuggestionService) this.mServiceExecutor.getService()).suggestionWithCategory(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, suggestionCategory.getName(), llmServiceObserver2, map);
            } else {
                ((ISuggestionService) this.mServiceExecutor.getService()).suggestionWithHeaderOnDevice(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, suggestionCategory.getName(), llmServiceObserver2, map);
            }
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$suggestion$2(SuggestionInputParams suggestionInputParams, AppInfo appInfo, Map map, LlmServiceObserver2 llmServiceObserver2) throws Throwable {
        RemoteException remoteException;
        Throwable th2;
        ParcelFileDescriptor parcelFileDescriptorOpen = null;
        try {
            try {
                Context context = this.mServiceExecutor.context;
                if (suggestionInputParams.getData() != null) {
                    File file = new File(context.getFilesDir().getAbsolutePath(), "suggest_image");
                    if (file.exists() || file.mkdirs()) {
                        File file2 = new File(file, "suggest_image_file");
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                fileOutputStream.write(suggestionInputParams.getData());
                                parcelFileDescriptorOpen = ParcelFileDescriptor.open(file2, 268435456);
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                try {
                                    fileOutputStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (IOException e2) {
                            Log.m9291e(TAG, "datafile failure: " + e2.getMessage());
                        }
                    } else {
                        Log.m9289d(TAG, "suggest_image folder creation failed");
                    }
                }
                ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorOpen;
                try {
                    ((ISuggestionService) this.mServiceExecutor.getService()).suggestionMultiModal(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), suggestionInputParams.getInputText(), suggestionInputParams.getCategory().getName(), suggestionInputParams.getDataMimeType(), parcelFileDescriptor, llmServiceObserver2, map);
                    if (parcelFileDescriptor != null) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (IOException e11) {
                            Log.m9291e(TAG, "pfd close error: " + e11.getMessage());
                        }
                    }
                } catch (RemoteException e12) {
                    remoteException = e12;
                    throw new RuntimeException(remoteException);
                } catch (Throwable th5) {
                    th2 = th5;
                    parcelFileDescriptorOpen = parcelFileDescriptor;
                    if (parcelFileDescriptorOpen == null) {
                        throw th2;
                    }
                    try {
                        parcelFileDescriptorOpen.close();
                        throw th2;
                    } catch (IOException e13) {
                        Log.m9291e(TAG, "pfd close error: " + e13.getMessage());
                        throw th2;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
        } catch (RemoteException e14) {
            remoteException = e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$suggestion$4(AppInfo appInfo, SuggestionRequestParams suggestionRequestParams, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((ISuggestionService) this.mServiceExecutor.getService()).suggestionWithParams(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), suggestionRequestParams.getBundle(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void release() {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("release: "), TAG);
        if (Feature.checkFeature(this.mServiceExecutor.context, "FEATURE_AI_GEN_SUGGESTION_ONDEVICE") != 0) {
            this.mServiceExecutor.deInit();
            return;
        }
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_SUGGESTION", false, new C3011r(10, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(7, this));
    }

    public Task<Result> reportGeneration(AppInfo appInfo, String str, String str2, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_SUGGESTION", appInfo.isStreamingMode(), new C2995b(this, appInfo, str, str2, map, 8), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> suggestion(AppInfo appInfo, String str) {
        return suggestion(appInfo, str, new HashMap());
    }

    public Task<Result> suggestion(AppInfo appInfo, String str, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_GEN_SUGGESTION", appInfo.isStreamingMode(), new C2997d(this, appInfo, str, map, 7), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> suggestion(AppInfo appInfo, String str, SuggestionCategory suggestionCategory) {
        return suggestion(appInfo, str, suggestionCategory, new HashMap());
    }

    public Task<Result> suggestion(AppInfo appInfo, String str, SuggestionCategory suggestionCategory, Map<String, String> map) {
        AppInfo.RequestType requestType = appInfo.getRequestType();
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(requestType == AppInfo.RequestType.CLOUD ? "FEATURE_AI_GEN_SUGGESTION" : "FEATURE_AI_GEN_SUGGESTION_ONDEVICE", appInfo.isStreamingMode(), new C3032v(this, requestType, appInfo, str, suggestionCategory, map), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> suggestion(AppInfo appInfo, SuggestionInputParams suggestionInputParams) {
        return suggestion(appInfo, suggestionInputParams, new HashMap());
    }

    public Task<Result> suggestion(AppInfo appInfo, SuggestionInputParams suggestionInputParams, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(appInfo.getRequestType() == AppInfo.RequestType.CLOUD ? "FEATURE_AI_GEN_SUGGESTION" : "FEATURE_AI_GEN_SUGGESTION_ONDEVICE", appInfo.isStreamingMode(), new C2997d(this, suggestionInputParams, appInfo, map, 8), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> suggestion(AppInfo appInfo, SuggestionRequestParams suggestionRequestParams) {
        return suggestion(appInfo, suggestionRequestParams, new HashMap());
    }

    public Task<Result> suggestion(AppInfo appInfo, SuggestionRequestParams suggestionRequestParams, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(appInfo.getRequestType() == AppInfo.RequestType.CLOUD ? "FEATURE_AI_GEN_SUGGESTION" : "FEATURE_AI_GEN_SUGGESTION_ONDEVICE", appInfo.isStreamingMode(), new C2997d(this, appInfo, suggestionRequestParams, map, 6), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
