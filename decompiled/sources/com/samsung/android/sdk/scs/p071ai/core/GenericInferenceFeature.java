package com.samsung.android.sdk.scs.p071ai.core;

import android.os.Bundle;
import android.util.Log;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public final class GenericInferenceFeature {
    public static final int FEATURE_STATUS_AVAILABLE = 3;
    public static final int FEATURE_STATUS_DOWNLOADABLE = 1;
    public static final int FEATURE_STATUS_DOWNLOADING = 2;
    public static final int FEATURE_STATUS_SERVICE_UNAVAILABLE = 4;
    public static final int FEATURE_STATUS_UNAVAILABLE = 0;

    @Status
    private final int mFeatureStatus;
    private final String mName;

    public @interface Status {
    }

    public static final class featureName {
        public static final String FEATURE_LLM_PREWARM_MODEL = "FEATURE_LLM_PREWARM_MODEL";
        public static final String FEATURE_LLM_SMARTREPLY_INFERENCE = "FEATURE_LLM_SMARTREPLY_INFERENCE";
        public static final String FEATURE_NUDGE_ACTION_PARAM_EXTRACTION = "FEATURE_ACTION_PARAM_EXTRACTION";
        public static final String FEATURE_NUDGE_INTENT_QUERY = "FEATURE_INTENT_QUERY";
        public static final String FEATURE_RECALL_ACTION = "FEATURE_RECALL_ACTION";
        public static final String FEATURE_RECALL_MEMORY = "FEATURE_RECALL_MEMORY";
        public static final String FEATURE_RECALL_REWRITE_QUERY = "FEATURE_RECALL_REWRITE_QUERY";
        public static final String FEATURE_SCS_BASIC_ENTITY_EXTRACTOR = "FEATURE_SCS_BASIC_ENTITY_EXTRACTOR";
        public static final String FEATURE_SCS_LANGUAGE_DETECTOR = "FEATURE_SCS_LANGUAGE_DETECTOR";
        public static final String FEATURE_SCS_TRANSLATOR = "FEATURE_SCS_TRANSLATOR";
        public static final String FEATURE_SPEECH_LLM_INFERENCE = "FEATURE_SPEECHLLM_INFERENCE";
        public static final String FEATURE_SPEECH_LLM_PREWARM_MODEL = "FEATURE_SPEECHLLM_PREWARM_MODEL";
        public static final String FEATURE_SPEECH_LLM_TOKEN_COUNT = "FEATURE_SPEECHLLM_TOKEN_COUNT";
        public static final String FEATURE_STE_GET_EVENT_CATEGORY = "FEATURE_STE_GET_EVENT_CATEGORY";
        public static final String FEATURE_STE_GET_NAME_ENTITIES = "FEATURE_STE_GET_NAME_ENTITIES";
        public static final String FEATURE_STE_GET_NER = "FEATURE_STE_GET_NER";
        public static final String FEATURE_STE_GET_QUERY_CLASSIFIER = "FEATURE_STE_GET_QUERY_CLASSIFIER";
        public static final String FEATURE_STE_GET_TASK_MODEL_VERSION = "FEATURE_STE_GET_TASK_MODEL_VERSION";
        public static final String FEATURE_STE_PDE_INTEREST_CLASSIFICATION = "FEATURE_STE_PDE_INTEREST_CLASSIFICATION";
        public static final String FEATURE_STE_PDE_NOTIFICATION_CLASSIFICATION = "FEATURE_STE_PDE_NOTIFICATION_CLASSIFICATION";
    }

    public GenericInferenceFeature(String str, @Status int i11) {
        this.mName = str;
        this.mFeatureStatus = i11;
    }

    @Status
    public int getFeatureStatus() {
        return this.mFeatureStatus;
    }

    public String getName() {
        return this.mName;
    }

    public void toBundle(Bundle bundle) {
        bundle.putString(ExtensionConst.KEY_PARAM_FEATURE_NAME, this.mName);
        bundle.putInt(ExtensionConst.KEY_PARAM_FEATURE_STATUS, this.mFeatureStatus);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Feature { name = ");
        sb2.append(this.mName);
        sb2.append(", status = ");
        return AbstractC6317a.m14169m(sb2, this.mFeatureStatus, ",  }");
    }

    public GenericInferenceFeature(Bundle bundle) {
        Log.d("GenericInference", "GenericInferenceFeature from bundle : " + bundle.toString());
        this.mName = bundle.getString(ExtensionConst.KEY_PARAM_FEATURE_NAME, "");
        this.mFeatureStatus = bundle.getInt(ExtensionConst.KEY_PARAM_FEATURE_STATUS, 0);
    }
}
