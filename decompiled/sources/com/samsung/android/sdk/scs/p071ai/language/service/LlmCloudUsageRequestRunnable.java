package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.ResultErrorException;
import com.samsung.android.sdk.scs.p071ai.language.data.LlmCloudUsage;
import com.samsung.android.sdk.scs.p071ai.language.data.LlmCloudUsageItem;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IUsageService;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u00020\fH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\fH\u0002J.\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010 \u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\"\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/language/service/LlmCloudUsageRequestRunnable;", "Lcom/samsung/android/sdk/scs/base/tasks/TaskRunnable;", "Lcom/samsung/android/sdk/scs/ai/language/data/LlmCloudUsage;", "serviceExecutor", "Lcom/samsung/android/sdk/scs/ai/language/service/LanguageServiceExecutor;", "Lcom/samsung/android/sivs/ai/sdkcommon/language/IUsageService;", "<init>", "(Lcom/samsung/android/sdk/scs/ai/language/service/LanguageServiceExecutor;)V", "getServiceExecutor", "()Lcom/samsung/android/sdk/scs/ai/language/service/LanguageServiceExecutor;", "authHeader", "", "", "getAuthHeader", "()Ljava/util/Map;", "setAuthHeader", "(Ljava/util/Map;)V", "domain", ScpmApiContract.Key.PACKAGE_NAME, "yyyymmddStart", "", "yyyymmddEnd", "getFeatureName", "execute", "", "parseUsageData", "result", "setParams", "appInfo", "Lcom/samsung/android/sdk/scs/ai/language/AppInfo;", "setAppInfo", "setDomain", "setPackageName", "setYyyymmddStart", "setYyyymmddEnd", "Companion", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class LlmCloudUsageRequestRunnable extends TaskRunnable<LlmCloudUsage> {
    public static final String TAG = "UsageRunnable";
    private Map<String, String> authHeader;
    private String domain;
    private String packageName;
    private final LanguageServiceExecutor<IUsageService> serviceExecutor;
    private int yyyymmddEnd;
    private int yyyymmddStart;

    public LlmCloudUsageRequestRunnable(LanguageServiceExecutor<IUsageService> serviceExecutor) {
        AbstractC6405j.m14278f(serviceExecutor, "serviceExecutor");
        this.serviceExecutor = serviceExecutor;
        this.authHeader = C7340w.f30922a;
        this.domain = "";
        this.packageName = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LlmCloudUsage parseUsageData(String result) throws JSONException {
        JSONObject jSONObject = new JSONObject(result);
        long j11 = jSONObject.getLong("remainingUsage");
        JSONArray jSONArray = jSONObject.getJSONArray("usage");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            String string = jSONArray.getJSONObject(i11).getString(ScpmApiContract.Key.PACKAGE_NAME);
            AbstractC6405j.m14277e(string, "getString(...)");
            String string2 = jSONArray.getJSONObject(i11).getString("domain");
            AbstractC6405j.m14277e(string2, "getString(...)");
            arrayList.add(new LlmCloudUsageItem(string, string2, jSONArray.getJSONObject(i11).getLong("usedUsage")));
        }
        return new LlmCloudUsage(j11, arrayList);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            LlmServiceObserver llmServiceObserver = new LlmServiceObserver() { // from class: com.samsung.android.sdk.scs.ai.language.service.LlmCloudUsageRequestRunnable$execute$observer$1
                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onComplete() {
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onError(Bundle error) {
                    if (error == null) {
                        Log.e(LlmCloudUsageRequestRunnable.TAG, "onError= error is null");
                        AbstractC2834b.m8505v(5, "error is null", ((TaskRunnable) this.this$0).mSource);
                        return;
                    }
                    Log.e(LlmCloudUsageRequestRunnable.TAG, "onError= " + error.getInt("error_code") + error.getString("error_message"));
                    ((TaskRunnable) this.this$0).mSource.setException(new ResultErrorException(500, error.getInt("error_code"), error.getString("error_message")));
                }

                @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmServiceObserver
                public void onNext(String result) throws JSONException {
                    if (result != null) {
                        LlmCloudUsageRequestRunnable llmCloudUsageRequestRunnable = this.this$0;
                        ((TaskRunnable) llmCloudUsageRequestRunnable).mSource.setResult(llmCloudUsageRequestRunnable.parseUsageData(result));
                    }
                }
            };
            IUsageService iUsageService = (IUsageService) this.serviceExecutor.getService();
            if (iUsageService != null) {
                iUsageService.usageWithHeader(this.authHeader, this.domain, this.packageName, this.yyyymmddStart, this.yyyymmddEnd, llmServiceObserver);
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
            this.mSource.setException(e2);
        }
    }

    public final Map<String, String> getAuthHeader() {
        return this.authHeader;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_AI_GEN_USAGE";
    }

    public final LanguageServiceExecutor<IUsageService> getServiceExecutor() {
        return this.serviceExecutor;
    }

    public final void setAppInfo(AppInfo appInfo) {
        AbstractC6405j.m14278f(appInfo, "appInfo");
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.serviceExecutor.context);
    }

    public final void setAuthHeader(Map<String, String> map) {
        AbstractC6405j.m14278f(map, "<set-?>");
        this.authHeader = map;
    }

    public final void setDomain(String domain) {
        AbstractC6405j.m14278f(domain, "domain");
        this.domain = domain;
    }

    public final void setPackageName(String packageName) {
        AbstractC6405j.m14278f(packageName, "packageName");
        this.packageName = packageName;
    }

    public final void setParams(AppInfo appInfo, String domain, String packageName, int yyyymmddStart, int yyyymmddEnd) {
        AbstractC6405j.m14278f(appInfo, "appInfo");
        AbstractC6405j.m14278f(domain, "domain");
        AbstractC6405j.m14278f(packageName, "packageName");
        this.authHeader = new AuthHeader(appInfo).generateHeaderMap(this.serviceExecutor.context);
        this.domain = domain;
        this.packageName = packageName;
        this.yyyymmddStart = yyyymmddStart;
        this.yyyymmddEnd = yyyymmddEnd;
    }

    public final void setYyyymmddEnd(int yyyymmddEnd) {
        this.yyyymmddEnd = yyyymmddEnd;
    }

    public final void setYyyymmddStart(int yyyymmddStart) {
        this.yyyymmddStart = yyyymmddStart;
    }
}
