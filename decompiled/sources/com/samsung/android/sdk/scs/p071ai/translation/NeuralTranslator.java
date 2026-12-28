package com.samsung.android.sdk.scs.p071ai.translation;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.Configuration;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import com.samsung.android.sdk.scs.p071ai.language.Translator;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.DetectionCandidate;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.LanguageDirection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p014aj.C0265c;

/* JADX INFO: loaded from: classes2.dex */
public class NeuralTranslator {
    private static final String CLASS_NAME = "NeuralTranslator";
    private static final String TAG = "ScsApi@NeuralTranslator";
    Context context;
    Map<LanguageDirection, LanguageDirectionState> languageDirectionStateMap;
    Translator llmTranslator;
    NeuralTranslationRunnableExecutor neuralTranslationRunnableExecutor;

    public NeuralTranslator(Context context) {
        this(context, false);
    }

    private AppInfo copyAppInfoWithOnDeviceType(AppInfo appInfo) {
        return new AppInfo.Builder().setAppId(appInfo != null ? appInfo.getAppId() : "").setSigningKey(appInfo != null ? appInfo.getSigningKey() : "").setAppId(appInfo != null ? appInfo.getAppId() : "").setAccessToken(appInfo != null ? appInfo.getAccessToken() : "").setUserId(appInfo != null ? appInfo.getUserId() : "").setServerUrl(appInfo != null ? appInfo.getServerUrl() : "").setAccountType(appInfo != null ? appInfo.getAccountType() : null).setRequestType(AppInfo.RequestType.ONDEVICE).setStreamingMode(appInfo != null ? appInfo.isStreamingMode() : false).build();
    }

    private List<String> getAvailableLanguageDirectionStringList(LanguageDirectionState languageDirectionState) {
        return (List) this.languageDirectionStateMap.entrySet().stream().filter(new C3059h(1, languageDirectionState)).map(new C2824b(9)).map(new C2824b(7)).distinct().sorted().collect(Collectors.toList());
    }

    private boolean isLLMTranslationSupported(LlmTranslationRequest llmTranslationRequest, Configuration configuration) {
        Log.m9293i(TAG, "NeuralTranslator -- isLLMTranslationSupported() executed ");
        String ondeviceCapability = configuration.getOndeviceCapability();
        String languageTag = llmTranslationRequest.getFromLanguage().toLanguageTag();
        String languageTag2 = llmTranslationRequest.getToLanguage().toLanguageTag();
        try {
            JSONArray jSONArray = new JSONArray(ondeviceCapability);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                if (jSONObject.getString("language").equals(languageTag)) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("supportFunction");
                    String str = "Translation-" + languageTag + "2" + languageTag2;
                    for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                        if (jSONArray2.getString(i12).equals(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (NullPointerException e2) {
            Log.m9291e(TAG, "Looks like Configuration is empty" + ondeviceCapability);
            e2.printStackTrace();
        } catch (JSONException e11) {
            Log.m9291e(TAG, "Failed to parse Configuration");
            e11.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clear$3(Task task) {
        try {
            this.languageDirectionStateMap = (Map) task.getResult();
            Log.m9293i(TAG, "NeuralTranslator -- clear() - Available LanguageDirection list [(source, target)]: " + getAvailableLanguageDirectionStringList(LanguageDirectionState.AVAILABLE));
        } catch (RuntimeException e2) {
            Log.m9291e(TAG, "NeuralTranslator -- Exception: " + e2);
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clear$4(Task task) {
        try {
            this.languageDirectionStateMap = (Map) task.getResult();
            Log.m9293i(TAG, "NeuralTranslator -- clear() - Available LanguageDirection list [(source, target)]: " + getAvailableLanguageDirectionStringList(LanguageDirectionState.AVAILABLE));
        } catch (RuntimeException e2) {
            Log.m9291e(TAG, "NeuralTranslator -- Exception: " + e2);
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getAvailableLanguageDirectionStringList$10(LanguageDirection languageDirection) {
        return AbstractC2834b.m8494k("(", languageDirection.getSourceLanguage(), ArcCommonLog.TAG_COMMA, languageDirection.getTargetLanguage(), ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getAvailableLanguageDirectionStringList$9(LanguageDirectionState languageDirectionState, Map.Entry entry) {
        return entry.getValue() == languageDirectionState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getSourceLanguageList$6(Map.Entry entry) {
        return entry.getValue() == LanguageDirectionState.AVAILABLE || entry.getValue() == LanguageDirectionState.AVAILABLE_BY_PIVOT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getTargetLanguageList$7(Map.Entry entry) {
        return entry.getValue() == LanguageDirectionState.AVAILABLE || entry.getValue() == LanguageDirectionState.AVAILABLE_BY_PIVOT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getTargetLanguageList$8(String str, LanguageDirection languageDirection) {
        return languageDirection.getSourceLanguage().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refresh$5(Task task) {
        try {
            this.languageDirectionStateMap = (Map) task.getResult();
            Log.m9293i(TAG, "NeuralTranslator -- refresh() - Available LanguageDirection list [(source, target)]: " + getAvailableLanguageDirectionStringList(LanguageDirectionState.AVAILABLE));
            Log.m9293i(TAG, "NeuralTranslator -- refresh() - Available by pivot LanguageDirection list [(source, target)]: " + getAvailableLanguageDirectionStringList(LanguageDirectionState.AVAILABLE_BY_PIVOT));
            Log.m9293i(TAG, "NeuralTranslator -- refresh() - Available downloadable LanguageDirection list [(source, target)]: " + getAvailableLanguageDirectionStringList(LanguageDirectionState.DOWNLOADABLE));
        } catch (RuntimeException e2) {
            Log.m9291e(TAG, "NeuralTranslator -- Exception: " + e2);
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$translate$0(LlmTranslationRequest llmTranslationRequest, Task task) {
        llmTranslationRequest.getOnSuccess().accept((Result) ((List) task.getResult()).get(0));
        llmTranslationRequest.deregistercallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$translate$1(LlmTranslationRequest llmTranslationRequest, Task task) {
        llmTranslationRequest.getOnFailure().accept(task.getException());
        llmTranslationRequest.deregistercallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$translate$2(Handler handler, final LlmTranslationRequest llmTranslationRequest, NeuralTranslationRequest neuralTranslationRequest, final Task task) {
        if (task.isSuccessful()) {
            Log.m9293i(TAG, "NeuralTranslator -- llm translation success");
            final int i11 = 0;
            handler.post(new Runnable() { // from class: com.samsung.android.sdk.scs.ai.translation.i
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i11) {
                        case 0:
                            NeuralTranslator.lambda$translate$0(llmTranslationRequest, task);
                            break;
                        default:
                            NeuralTranslator.lambda$translate$1(llmTranslationRequest, task);
                            break;
                    }
                }
            });
            neuralTranslationRequest.deRegisterCallback();
            return;
        }
        Log.m9293i(TAG, "NeuralTranslator -- llm translation failed with Exception");
        final int i12 = 1;
        handler.post(new Runnable() { // from class: com.samsung.android.sdk.scs.ai.translation.i
            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        NeuralTranslator.lambda$translate$0(llmTranslationRequest, task);
                        break;
                    default:
                        NeuralTranslator.lambda$translate$1(llmTranslationRequest, task);
                        break;
                }
            }
        });
        neuralTranslationRequest.deRegisterCallback();
    }

    public Task<Map<LanguageDirection, LanguageDirectionState>> clear() {
        Log.m9293i(TAG, "NeuralTranslator -- clear() executed");
        Task<Map<LanguageDirection, LanguageDirectionState>> taskExecuteClearAndRefresh = this.neuralTranslationRunnableExecutor.executeClearAndRefresh();
        taskExecuteClearAndRefresh.addOnCompleteListener(new C3057f(this, 0));
        return taskExecuteClearAndRefresh;
    }

    public void close() {
        Log.m9293i(TAG, "NeuralTranslator -- close() executed");
        NeuralTranslationRunnableExecutor neuralTranslationRunnableExecutor = this.neuralTranslationRunnableExecutor;
        if (neuralTranslationRunnableExecutor != null) {
            neuralTranslationRunnableExecutor.deInit();
        }
        Translator translator = this.llmTranslator;
        if (translator != null) {
            translator.release();
        }
    }

    public Map<LanguageDirection, LanguageDirectionState> getLanguageDirectionStateMap() {
        Log.m9293i(TAG, "NeuralTranslator -- getLanguageDirectionStateMap() executed");
        return this.languageDirectionStateMap;
    }

    public Task<String> getResourcePackPackageName(String str, String str2) {
        Log.m9293i(TAG, "NeuralTranslator -- getResourcePackPackageName() executed");
        return this.neuralTranslationRunnableExecutor.executeGetResourcePackPackageName(str, str2);
    }

    public List<String> getSourceLanguageList() {
        Log.m9293i(TAG, "NeuralTranslator -- getSourceLanguageList() executed");
        return (List) this.languageDirectionStateMap.entrySet().stream().filter(new C0265c(2)).map(new C2824b(9)).map(new C2824b(8)).distinct().sorted().collect(Collectors.toList());
    }

    public Task<List<String>> getSpeechLlmSupportedSourceLanguage() {
        Log.m9293i(TAG, "NeuralTranslator -- getSpeechLLMSupportedSourceLanguage() executed");
        return this.neuralTranslationRunnableExecutor.executeGetSpeechLlmSupportedSourceLanguage();
    }

    public Task<List<String>> getSpeechLlmSupportedTargetLanguage(String str) {
        Log.m9293i(TAG, "NeuralTranslator -- getSpeechLLMSupportedTargetLanguage() executed");
        return this.neuralTranslationRunnableExecutor.executeGetSpeechLlmSupportedTargetLanguage(str);
    }

    public List<String> getTargetLanguageList(String str) {
        Log.m9293i(TAG, "NeuralTranslator -- getTargetLanguageList() executed");
        return (List) this.languageDirectionStateMap.entrySet().stream().filter(new C0265c(3)).map(new C2824b(9)).filter(new C3059h(0, str)).map(new C2824b(10)).distinct().sorted().collect(Collectors.toList());
    }

    public Task<String> identifyLanguage(String str) {
        Log.m9293i(TAG, "NeuralTranslator -- identifyLanguage() executed - default");
        return identifyLanguage(str, "en");
    }

    public Task<List<DetectionCandidate>> identifyLanguageAndGetCandidate(String str, Integer num, boolean z9, boolean z11) {
        Log.m9293i(TAG, "NeuralTranslator -- identifyLanguageAndGetCandidate() executed");
        return this.neuralTranslationRunnableExecutor.executeLanguageIdentificationAndGetCandidate(str, num, Boolean.valueOf(z9), Boolean.valueOf(z11));
    }

    public Task<String> identifyLanguagePackCode(String str) {
        Log.m9293i(TAG, "NeuralTranslator -- identifyLanguagePackCode() executed - default");
        return identifyLanguagePackCode(str, "en");
    }

    public Task<List<String>> identifyLanguageWithList(ArrayList<String> arrayList) {
        Log.m9293i(TAG, "NeuralTranslator -- identifyLanguageWithList() executed - default");
        return identifyLanguageWithList(arrayList, "en");
    }

    public boolean isAvailableDirection(LanguageDirection languageDirection) {
        Log.m9293i(TAG, "NeuralTranslator -- isAvailableDirection() executed");
        LanguageDirectionState languageDirectionState = this.languageDirectionStateMap.get(languageDirection);
        return languageDirectionState == LanguageDirectionState.AVAILABLE || languageDirectionState == LanguageDirectionState.AVAILABLE_BY_PIVOT;
    }

    public Task<Boolean> isTaggedTranslationSupported(String str, String str2) {
        Log.m9293i(TAG, "NeuralTranslator -- isTaggedTranslationSupported() executed");
        return this.neuralTranslationRunnableExecutor.executeIsTaggedTranslationSupported(str, str2);
    }

    public Task<Boolean> prepareSpeechLlmTranslation(SpeechLlmPrePareInfo speechLlmPrePareInfo) {
        Log.m9293i(TAG, "NeuralTranslator -- prepareSpeechLlmTranslation() executed");
        return this.neuralTranslationRunnableExecutor.executePrepareSpeechLlmTranslationRunnable(speechLlmPrePareInfo);
    }

    public Task<Map<LanguageDirection, LanguageDirectionState>> refresh() {
        Log.m9293i(TAG, "NeuralTranslator -- refresh() executed");
        Task<Map<LanguageDirection, LanguageDirectionState>> taskExecuteRefresh = this.neuralTranslationRunnableExecutor.executeRefresh();
        taskExecuteRefresh.addOnCompleteListener(new C3057f(this, 1));
        return taskExecuteRefresh;
    }

    public Task<Void> translate(NeuralTranslationRequest neuralTranslationRequest) {
        Log.m9293i(TAG, "NeuralTranslator -- translate() executed (without app info)");
        return translate(null, neuralTranslationRequest);
    }

    public Task<Void> translateByChunk(AppInfo appInfo, NeuralTranslationRequest neuralTranslationRequest) {
        Log.m9293i(TAG, "NeuralTranslator -- translateByChunk() executed");
        if (Feature.checkFeature(this.context, "FEATURE_NEURAL_TRANSLATION_BY_CHUNK") == 0) {
            return this.neuralTranslationRunnableExecutor.executeTranslationByChunkRunnable(neuralTranslationRequest, appInfo);
        }
        Log.m9293i(TAG, "NeuralTranslator -- translate chunk not supported with service app");
        return this.neuralTranslationRunnableExecutor.executeTranslationRunnable(neuralTranslationRequest, appInfo);
    }

    public NeuralTranslator(Context context, boolean z9) {
        this.languageDirectionStateMap = new HashMap();
        this.neuralTranslationRunnableExecutor = NeuralTranslationRunnableExecutor.from(new NeuralTranslationServiceExecutor(context, z9));
        this.context = context.getApplicationContext();
        this.llmTranslator = new Translator(context);
    }

    public Task<String> identifyLanguage(String str, String str2) {
        Log.m9293i(TAG, "NeuralTranslator -- identifyLanguage() executed - fallbackLanguage: " + str2);
        return this.neuralTranslationRunnableExecutor.executeLanguageIdentification(str, str2);
    }

    public Task<String> identifyLanguagePackCode(String str, String str2) {
        Log.m9293i(TAG, "NeuralTranslator -- identifyLanguagePackCode() executed - fallbackLanguage: " + str2);
        return this.neuralTranslationRunnableExecutor.executeLanguagePackCodeIdentification(str, str2);
    }

    public Task<List<String>> identifyLanguageWithList(ArrayList<String> arrayList, String str) {
        Log.m9293i(TAG, "NeuralTranslator -- identifyLanguageWithList() executed - fallbackLanguage: " + str);
        return this.neuralTranslationRunnableExecutor.executeLanguageIdentificationWithList(arrayList, str);
    }

    public void translate(AppInfo appInfo, NeuralTranslationRequest neuralTranslationRequest, LlmTranslationRequest llmTranslationRequest) {
        Log.m9293i(TAG, "NeuralTranslator -- translate() executed (with LLM request)");
        if (isLLMTranslationSupported(llmTranslationRequest, new Configuration(this.context))) {
            Log.m9293i(TAG, "NeuralTranslator -- llm translation supported, run llm translation");
            this.llmTranslator.translate(copyAppInfoWithOnDeviceType(appInfo), llmTranslationRequest.getInputTextList(), llmTranslationRequest.getFromLanguage(), llmTranslationRequest.getToLanguage()).addOnCompleteListener(new C3058g(new Handler(Looper.getMainLooper()), llmTranslationRequest, neuralTranslationRequest, 0));
        } else {
            Log.m9293i(TAG, "NeuralTranslator -- llm translation not supported, run neuralTranslation");
            llmTranslationRequest.deregistercallback();
            translate(appInfo, neuralTranslationRequest);
        }
    }

    public Task<Map<LanguageDirection, LanguageDirectionState>> clear(String str) {
        Task<Map<LanguageDirection, LanguageDirectionState>> taskExecuteClearAndRefresh;
        Log.m9293i(TAG, "NeuralTranslator -- clear() executed - SourceId : " + str);
        if (Feature.checkFeature(this.context, "FEATURE_NEURAL_TRANSLATION_CLEAR_WITH_SOURCE_ID") == 0) {
            taskExecuteClearAndRefresh = this.neuralTranslationRunnableExecutor.executeClearWithSourceId(str);
        } else {
            taskExecuteClearAndRefresh = this.neuralTranslationRunnableExecutor.executeClearAndRefresh();
        }
        taskExecuteClearAndRefresh.addOnCompleteListener(new C3057f(this, 2));
        return taskExecuteClearAndRefresh;
    }

    public Task<Void> translateByChunk(AppInfo appInfo, NeuralTranslationRequest neuralTranslationRequest, int i11) {
        Log.m9293i(TAG, "NeuralTranslator -- translateByChunk() executed - chunkBaseLen: " + i11);
        if (Feature.checkFeature(this.context, "FEATURE_NEURAL_TRANSLATION_BY_CHUNK") == 0) {
            return this.neuralTranslationRunnableExecutor.executeTranslationByChunkRunnable(neuralTranslationRequest, appInfo, i11);
        }
        Log.m9293i(TAG, "NeuralTranslator -- translate chunk not supported with service app");
        return this.neuralTranslationRunnableExecutor.executeTranslationRunnable(neuralTranslationRequest, appInfo);
    }

    public Task<Result> translate(AppInfo appInfo, String str, Locale locale, Locale locale2) {
        Log.m9293i(TAG, "NeuralTranslator -- translate() executed (server request)");
        return this.llmTranslator.interpret(appInfo, str, locale, locale2);
    }

    public Task<Result> translate(AppInfo appInfo, String str, Locale locale, Locale locale2, Map<String, String> map) {
        Log.m9293i(TAG, "NeuralTranslator -- translate() executed (server request)");
        return this.llmTranslator.interpret(appInfo, str, locale, locale2, map);
    }

    public Task<Result> translate(AppInfo appInfo, String str, String str2, String str3) {
        Log.m9293i(TAG, "NeuralTranslator -- translate() executed (server request)");
        return this.llmTranslator.interpret(appInfo, str, str2, str3);
    }

    public Task<Result> translate(AppInfo appInfo, String str, String str2, String str3, Map<String, String> map) {
        Log.m9293i(TAG, "NeuralTranslator -- translate() executed (server request)");
        return this.llmTranslator.interpret(appInfo, str, str2, str3, map);
    }

    public Task<Void> translate(AppInfo appInfo, NeuralTranslationRequest neuralTranslationRequest) {
        Log.m9293i(TAG, "NeuralTranslator -- translate() executed");
        return this.neuralTranslationRunnableExecutor.executeTranslationRunnable(neuralTranslationRequest, appInfo);
    }

    public Task<Void> translate(AppInfo appInfo, NeuralTranslationRequest neuralTranslationRequest, Bundle bundle) {
        Log.m9293i(TAG, "NeuralTranslator -- translate() executed");
        return this.neuralTranslationRunnableExecutor.executeTranslationRunnable(neuralTranslationRequest, bundle, appInfo);
    }
}
