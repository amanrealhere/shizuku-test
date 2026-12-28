package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sdk.scs.p071ai.language.service.ConfigurationRunnable;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Configuration {
    private static final String TAG = "Configuration";
    public static final String TASK_STRUCTURED_DATA_EXTRACTION = "structured_data_extraction";
    private final Context mContext;
    private final LanguageServiceExecutor<IConfigurationService> mServiceExecutor;
    private final String PACKAGE_LANGUAGE_PACK = "com.samsung.android.offline.languagemodel";
    private final String METADATA_FUNCTION_INFO = "com.samsung.android.offline.languagemodel.FUNCTION_INFO";

    public @interface OnDeviceLlmTaskName {
    }

    public Configuration(Context context) {
        Log.m9289d(TAG, TAG);
        this.mContext = context;
        this.mServiceExecutor = LanguageServiceExecutors.configuration(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getModelInfo$0(AppInfo appInfo, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IConfigurationService) this.mServiceExecutor.getService()).getModelInfo(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prewarmLlm$1(AppInfo appInfo, String str, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IConfigurationService) this.mServiceExecutor.getService()).prewarmLlm(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Task<String> getCloudSafetyCheck(AppInfo appInfo, String str, Map<String, String> map) {
        return getCloudSafetyCheck(appInfo, new SafetyCheckInputParams(str), map);
    }

    public Task<String> getConfig(AppInfo appInfo) {
        ConfigurationRunnable configurationRunnable = new ConfigurationRunnable(this.mServiceExecutor);
        configurationRunnable.setAppInfo(appInfo);
        configurationRunnable.setType(ConfigurationRunnable.ConfigType.APP);
        this.mServiceExecutor.execute(configurationRunnable);
        return configurationRunnable.getTask();
    }

    public Task<String> getLlmSupportLanguage(AppInfo appInfo) {
        ConfigurationRunnable configurationRunnable = new ConfigurationRunnable(this.mServiceExecutor);
        configurationRunnable.setAppInfo(appInfo);
        configurationRunnable.setType(ConfigurationRunnable.ConfigType.LLM);
        this.mServiceExecutor.execute(configurationRunnable);
        return configurationRunnable.getTask();
    }

    public Task<Result> getModelInfo(AppInfo appInfo) {
        return getModelInfo(appInfo, new HashMap());
    }

    public String getOndeviceCapability() {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = this.mContext.getPackageManager().getApplicationInfo("com.samsung.android.offline.languagemodel", 128);
            return (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? "" : bundle.getString("com.samsung.android.offline.languagemodel.FUNCTION_INFO");
        } catch (PackageManager.NameNotFoundException unused) {
            Log.m9291e(TAG, "language pack is not installed");
            return "";
        }
    }

    public Task<String> getOndeviceSafetyCheck(String str) {
        ConfigurationRunnable configurationRunnable = new ConfigurationRunnable(this.mServiceExecutor);
        configurationRunnable.setAppInfo(new AppInfo.Builder().setRequestType(AppInfo.RequestType.ONDEVICE).build());
        configurationRunnable.setType(ConfigurationRunnable.ConfigType.SAFE);
        configurationRunnable.setInputText(str);
        this.mServiceExecutor.execute(configurationRunnable);
        return configurationRunnable.getTask();
    }

    public Task<String> getTranslateSupportLanguage() {
        ConfigurationRunnable configurationRunnable = new ConfigurationRunnable(this.mServiceExecutor);
        configurationRunnable.setType(ConfigurationRunnable.ConfigType.LPD);
        this.mServiceExecutor.execute(configurationRunnable);
        return configurationRunnable.getTask();
    }

    public Task<Result> prewarmLlm(AppInfo appInfo, @OnDeviceLlmTaskName String str) {
        return prewarmLlm(appInfo, str, new HashMap());
    }

    public void release() {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("release: "), TAG);
        this.mServiceExecutor.deInit();
    }

    public Task<String> getCloudSafetyCheck(AppInfo appInfo, SafetyCheckInputParams safetyCheckInputParams, Map<String, String> map) {
        ConfigurationRunnable configurationRunnable = new ConfigurationRunnable(this.mServiceExecutor);
        configurationRunnable.setAppInfo(appInfo);
        configurationRunnable.setType(ConfigurationRunnable.ConfigType.CLOUD_SAFE);
        configurationRunnable.setInputText(safetyCheckInputParams.getInputText());
        configurationRunnable.setExtraInfo(map);
        byte[] data = safetyCheckInputParams.getData();
        if (data != null) {
            ParcelFileDescriptor parcelFileDescriptorOpen = null;
            try {
                File file = new File(this.mServiceExecutor.context.getFilesDir().getAbsolutePath(), "safety_check");
                if (!file.exists() && !file.mkdirs()) {
                    Log.m9289d(TAG, "safety_check folder creation failed");
                }
                File file2 = new File(file, "safety_check_image");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(data);
                        parcelFileDescriptorOpen = ParcelFileDescriptor.open(file2, 268435456);
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e2) {
                    Log.m9291e(TAG, "datafile failure: " + e2.getMessage());
                }
            } catch (Exception e11) {
                Log.m9291e(TAG, "create pfd failure: " + e11.getMessage());
            }
            configurationRunnable.setPfd(parcelFileDescriptorOpen);
            configurationRunnable.setDataMimeType(safetyCheckInputParams.getDataMimeType());
        }
        this.mServiceExecutor.execute(configurationRunnable);
        return configurationRunnable.getTask();
    }

    public Task<Result> getModelInfo(AppInfo appInfo, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_ONDEVICE_LLM_PREWARM", false, new C3003j(this, appInfo, map, 1), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> prewarmLlm(AppInfo appInfo, @OnDeviceLlmTaskName String str, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_AI_ONDEVICE_LLM_PREWARM", false, new C2997d(this, appInfo, str, map, 2), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}
