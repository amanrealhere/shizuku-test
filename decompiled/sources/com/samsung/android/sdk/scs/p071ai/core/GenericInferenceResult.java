package com.samsung.android.sdk.scs.p071ai.core;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class GenericInferenceResult {
    public static final String RESULT_KEY_LLM_INFERENCE_RESULT = "llmInferenceResult";
    public static final String RESULT_KEY_SPEECH_LLM_INFERENCE_OUTPUT_TENSOR = "speechLlmInferenceOutputTensor";
    public static final String RESULT_KEY_SPEECH_LLM_TOKEN_COUNT = "speechLlmInferenceTokenCountResult";
    public static final String RESULT_KEY_STE_MODEL_VERSION = "model_version";
    public static final String RESULT_KEY_STE_NAME_ENTITIES = "result";
    Bundle retBundle;
    int status;

    public Bundle getBundle() {
        return this.retBundle;
    }

    public GenericInferenceFeature getFeature() {
        try {
            return new GenericInferenceFeature(getBundle());
        } catch (Exception unused) {
            return null;
        }
    }

    public int getResult() {
        return this.status;
    }

    public void setBundle(Bundle bundle) {
        this.retBundle = bundle;
    }

    public void setResult(int i11) {
        this.status = i11;
    }
}
