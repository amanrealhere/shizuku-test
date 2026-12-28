package com.samsung.android.sdk.scs.p071ai.core;

import android.os.Bundle;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GenericInferenceParam {

    public static class LlmBuilder extends Builder {
        public LlmBuilder(Builder builder) {
            super(builder.params);
        }

        public LlmBuilder setExtraParams(Map<String, String> map) {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            this.params.putBundle(ExtensionConst.KEY_PARAM_LLM_EXTRA_PARAMS, bundle);
            return this;
        }

        public LlmBuilder setText(String str) {
            this.params.putString("text", str);
            return this;
        }

        public LlmBuilder setTimeout(int i11) {
            this.params.putInt("timeout", i11);
            return this;
        }
    }

    public static class NudgeBuilder extends Builder {
        public NudgeBuilder(Builder builder) {
            super(builder.params);
        }

        public NudgeBuilder setQuery(String str) {
            this.params.putString("query", str);
            return this;
        }
    }

    public static class RecallBuilder extends Builder {
        public RecallBuilder(Builder builder) {
            super(builder.params);
        }

        public RecallBuilder setApiVersion(int i11) {
            this.params.putInt(ExtensionConst.KEY_PARAM_RECALL_API_VERSION, i11);
            return this;
        }

        public RecallBuilder setRequestJson(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_RECALL_REQUEST_JSON, str);
            return this;
        }
    }

    public static class ScsDelegateBuilder extends Builder {
        public ScsDelegateBuilder(Builder builder) {
            super(builder.params);
        }

        public ScsDelegateBuilder setBaseTimeMillis(long j11) {
            this.params.putLong(ExtensionConst.KEY_PARAM_SCS_BASE_TIME_MILLIS, j11);
            return this;
        }

        public ScsDelegateBuilder setCountryCode(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_COUNTRY_CODE, str);
            return this;
        }

        public ScsDelegateBuilder setEntityTypes(ArrayList<String> arrayList) {
            this.params.putStringArrayList(ExtensionConst.KEY_PARAM_SCS_ENTITY_TYPES, arrayList);
            return this;
        }

        public ScsDelegateBuilder setFallbackLanguage(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_FALLBACK_LANGUAGE, str);
            return this;
        }

        public ScsDelegateBuilder setHemisphere(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_HEMISPHERE, str);
            return this;
        }

        public ScsDelegateBuilder setLanguageCode(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_LANGUAGE_CODE, str);
            return this;
        }

        public ScsDelegateBuilder setOp(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_OP, str);
            return this;
        }

        public ScsDelegateBuilder setRequestType(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_REQUEST_TYPE, str);
            return this;
        }

        public ScsDelegateBuilder setSourceId(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_SOURCE_ID, str);
            return this;
        }

        public ScsDelegateBuilder setSourceLanguage(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_SOURCE_LANGUAGE, str);
            return this;
        }

        public ScsDelegateBuilder setStartOfWeek(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_START_OF_WEEK, str);
            return this;
        }

        public ScsDelegateBuilder setTargetLanguage(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_TARGET_LANGUAGE, str);
            return this;
        }

        public ScsDelegateBuilder setText(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_SCS_TEXT, str);
            return this;
        }
    }

    public static class SpeechLLMBuilder extends Builder {
        public SpeechLLMBuilder(Builder builder) {
            super(builder.params);
        }

        public SpeechLLMBuilder setTimeout(int i11) {
            this.params.putInt("timeout", i11);
            return this;
        }
    }

    public static class SteBuilder extends Builder {
        public SteBuilder(Builder builder) {
            super(builder.params);
        }

        public SteBuilder setLoraName(String str) {
            this.params.putString(ExtensionConst.KEY_PARAM_LORA_NAME, str);
            return this;
        }

        public SteBuilder setText(String str) {
            this.params.putString("text", str);
            return this;
        }

        public SteBuilder setTextList(List<String> list) {
            this.params.putStringArrayList(ExtensionConst.KEY_PARAM_TEXT_LIST, new ArrayList<>(list));
            return this;
        }
    }

    public static class Builder {
        protected Bundle params;

        public Builder() {
            this.params = new Bundle();
        }

        public LlmBuilder asLlm() {
            return new LlmBuilder(this);
        }

        public NudgeBuilder asNudge() {
            return new NudgeBuilder(this);
        }

        public RecallBuilder asRecall() {
            return new RecallBuilder(this);
        }

        public ScsDelegateBuilder asScsDelegate() {
            return new ScsDelegateBuilder(this);
        }

        public SpeechLLMBuilder asSpeechLLM() {
            return new SpeechLLMBuilder(this);
        }

        public SteBuilder asSte() {
            return new SteBuilder(this);
        }

        public Bundle build() {
            return this.params;
        }

        public Builder setFeature(GenericInferenceFeature genericInferenceFeature) {
            ExtensionParamUtils.setBundleFeature(this.params, genericInferenceFeature.getName());
            genericInferenceFeature.toBundle(this.params);
            return this;
        }

        public Builder setFeatureName(String str) {
            ExtensionParamUtils.setBundleFeature(this.params, str);
            return this;
        }

        public Builder(Bundle bundle) {
            new Bundle();
            this.params = bundle;
        }
    }
}
