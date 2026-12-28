package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import com.samsung.android.sdk.scs.p071ai.language.ResultErrorException;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigurationRunnable extends TaskRunnable<String> {
    private static final String TAG = "ConfigurationRunnable";
    private ConfigType configType;
    private String dataMimeType;
    private String inputText;
    LanguageServiceExecutor<IConfigurationService> mServiceExecutor;
    private ParcelFileDescriptor pfd;
    Map<String, String> authHeader = new HashMap();
    private Map<String, String> extraInfo = new HashMap();

    /* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.service.ConfigurationRunnable$3 */
    public static /* synthetic */ class C30153 {

        /* JADX INFO: renamed from: $SwitchMap$com$samsung$android$sdk$scs$ai$language$service$ConfigurationRunnable$ConfigType */
        static final /* synthetic */ int[] f18396xc0ceff9;

        static {
            int[] iArr = new int[ConfigType.values().length];
            f18396xc0ceff9 = iArr;
            try {
                iArr[ConfigType.LLM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18396xc0ceff9[ConfigType.LPD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18396xc0ceff9[ConfigType.SAFE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18396xc0ceff9[ConfigType.CLOUD_SAFE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18396xc0ceff9[ConfigType.APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum ConfigType {
        APP,
        LPD,
        LLM,
        SAFE,
        CLOUD_SAFE
    }

    public ConfigurationRunnable(LanguageServiceExecutor<IConfigurationService> languageServiceExecutor) {
        this.mServiceExecutor = languageServiceExecutor;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Exception exc;
        StringBuilder sb2;
        try {
            LlmServiceObserver llmServiceObserver = new LlmServiceObserver() { // from class: com.samsung.android.sdk.scs.ai.language.service.ConfigurationRunnable.1
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onComplete() {
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onError(Bundle bundle) {
                    if (bundle == null) {
                        Log.m9291e(ConfigurationRunnable.TAG, "onError= error is null");
                        AbstractC2834b.m8505v(5, "error is null", ((TaskRunnable) ConfigurationRunnable.this).mSource);
                        return;
                    }
                    Log.m9291e(ConfigurationRunnable.TAG, "onError= " + bundle.getInt("error_code") + bundle.getString("error_message"));
                    ((TaskRunnable) ConfigurationRunnable.this).mSource.setException(new ResultErrorException(500, bundle.getInt("error_code"), bundle.getString("error_message")));
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onNext(String str) {
                    ((TaskRunnable) ConfigurationRunnable.this).mSource.setResult(str);
                }
            };
            LlmServiceObserver2 llmServiceObserver2 = new LlmServiceObserver2() { // from class: com.samsung.android.sdk.scs.ai.language.service.ConfigurationRunnable.2
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onComplete() {
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onError(Bundle bundle) {
                    if (bundle == null) {
                        Log.m9291e(ConfigurationRunnable.TAG, "onError= error is null");
                        AbstractC2834b.m8505v(5, "error is null", ((TaskRunnable) ConfigurationRunnable.this).mSource);
                        return;
                    }
                    Log.m9291e(ConfigurationRunnable.TAG, "onError= " + bundle.getInt("error_code") + bundle.getString("error_message"));
                    ((TaskRunnable) ConfigurationRunnable.this).mSource.setException(new ResultErrorException(500, bundle.getInt("error_code"), bundle.getString("error_message")));
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver2
                public void onNext(List<Bundle> list) {
                    ((TaskRunnable) ConfigurationRunnable.this).mSource.setResult(new Result(list.get(0)).getSafetyAttribute());
                }
            };
            int i11 = C30153.f18396xc0ceff9[this.configType.ordinal()];
            if (i11 == 1) {
                ((IConfigurationService) this.mServiceExecutor.getService()).getLlmSupportLanguage(this.authHeader, llmServiceObserver);
            } else if (i11 == 2) {
                ((IConfigurationService) this.mServiceExecutor.getService()).getTranslateSupportLanguage(this.authHeader, llmServiceObserver);
            } else if (i11 == 3) {
                ((IConfigurationService) this.mServiceExecutor.getService()).getOndeviceSafetyCheck(this.authHeader, this.inputText, llmServiceObserver2);
            } else if (i11 != 4) {
                ((IConfigurationService) this.mServiceExecutor.getService()).getConfig(this.authHeader, llmServiceObserver);
            } else {
                ((IConfigurationService) this.mServiceExecutor.getService()).getCloudSafetyCheck(this.authHeader, this.inputText, this.dataMimeType, this.pfd, llmServiceObserver2, this.extraInfo);
            }
            if (this.pfd != null) {
                try {
                } catch (Exception e2) {
                    exc = e2;
                    sb2 = new StringBuilder("pfd close error: ");
                    sb2.append(exc.getMessage());
                    String string = sb2.toString();
                }
            }
        } catch (RemoteException e11) {
            e11.printStackTrace();
            this.mSource.setException(e11);
            if (this.pfd != null) {
                try {
                } catch (Exception e12) {
                    exc = e12;
                    sb2 = new StringBuilder("pfd close error: ");
                    sb2.append(exc.getMessage());
                    String string2 = sb2.toString();
                }
            }
        } finally {
            ParcelFileDescriptor parcelFileDescriptor = this.pfd;
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (Exception e13) {
                    Log.m9291e(TAG, "pfd close error: " + e13.getMessage());
                }
            }
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_SIVS_CONFIGURATION";
    }

    public void setAppInfo(AppInfo appInfo) {
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context);
    }

    public void setDataMimeType(String str) {
        this.dataMimeType = str;
    }

    public void setExtraInfo(Map<String, String> map) {
        this.extraInfo = map;
    }

    public void setInputText(String str) {
        this.inputText = str;
    }

    public void setPfd(ParcelFileDescriptor parcelFileDescriptor) {
        this.pfd = parcelFileDescriptor;
    }

    public void setType(ConfigType configType) {
        this.configType = configType;
    }
}
