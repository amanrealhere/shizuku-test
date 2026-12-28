package com.samsung.android.sdk.scs.p071ai.language;

import com.google.gson.JsonElement;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import p578y9.AbstractC12634sf;
import p610zc.C13113q;
import p610zc.C13115s;

/* JADX INFO: loaded from: classes2.dex */
final class SpacContract {
    static final int CANCEL_ACCEPTED = 0;
    static final int CANCEL_ALREADY_TERMINAL = 2;
    static final int CANCEL_INVALID_ARGUMENT = 3;
    static final int CANCEL_NOT_FOUND = 1;
    static final String EVENT_CHUNK = "chunk";
    static final String EVENT_COMPLETE = "complete";
    static final String EVENT_RESULT = "result";
    static final String KEY_ATTACHMENTS = "spac.attachments";
    static final String KEY_ATTACHMENT_ID = "spac.attachment_id";
    static final String KEY_ATTACHMENT_LENGTH = "spac.attachment_length";
    static final String KEY_ATTACHMENT_PFD = "spac.attachment_pfd";
    static final String KEY_ERROR_CODE = "spac.error_code";
    static final String KEY_ERROR_MESSAGE = "spac.error_message";
    static final String KEY_ERROR_PHASE = "spac.error_phase";
    static final String KEY_ERROR_RETRYABLE = "spac.error_retryable";
    static final String KEY_EVENT_TYPE = "spac.event_type";
    static final String KEY_PROVIDER_ERROR_CODE = "spac.provider_error_code";
    static final String KEY_PROVIDER_ERROR_TYPE = "spac.provider_error_type";
    static final String KEY_REQUEST_ID = "spac.request_id";
    static final String KEY_REQUEST_JSON = "spac.request_json";
    static final String KEY_RESPONSE_JSON = "spac.response_json";
    static final String KEY_SCHEMA_VERSION = "spac.schema_version";
    static final String KEY_TASK_NAME = "spac.task_name";
    static final int MAX_JSON_BYTES = 262144;
    private static final Set<String> OPERATIONS = Set.of("chat.text", "chat.image", "chat.video", "chat.audio", "image.edit", "image.remaster");
    static final int SCHEMA_VERSION = 1;

    public static final class Operation {
        private final boolean hasTools;
        private final boolean streaming;
        private final String value;

        public /* synthetic */ Operation(int i11, String str, boolean z9, boolean z11) {
            this(str, z9, z11);
        }

        public boolean hasTools() {
            return this.hasTools;
        }

        public boolean streaming() {
            return this.streaming;
        }

        public boolean supportsStreaming() {
            return "chat.text".equals(this.value) || "chat.image".equals(this.value);
        }

        public String value() {
            return this.value;
        }

        private Operation(String str, boolean z9, boolean z11) {
            this.value = str;
            this.streaming = z9;
            this.hasTools = z11;
        }
    }

    private SpacContract() {
    }

    public static boolean isValidAttachmentId(String str) {
        return (str == null || str.isBlank()) ? false : true;
    }

    public static boolean isValidRequestId(String str) {
        return (str == null || str.isBlank()) ? false : true;
    }

    public static Operation validateRequest(AppInfo appInfo, String str) {
        if (appInfo == null) {
            throw new IllegalArgumentException("appInfo is required");
        }
        if (appInfo.getRequestType() != AppInfo.RequestType.CLOUD) {
            throw new IllegalArgumentException("SPAC only supports CLOUD request type");
        }
        Operation operationValidateRequestJson = validateRequestJson(str);
        if (appInfo.isStreamingMode() && !operationValidateRequestJson.supportsStreaming()) {
            throw new IllegalArgumentException("streaming is unsupported for this SPAC operation");
        }
        return new Operation(0, operationValidateRequestJson.value(), appInfo.isStreamingMode(), operationValidateRequestJson.hasTools());
    }

    public static Operation validateRequestJson(String str) {
        if (str == null) {
            throw new IllegalArgumentException("requestJson is required");
        }
        int length = str.getBytes(StandardCharsets.UTF_8).length;
        if (length == 0 || length > 262144) {
            throw new IllegalArgumentException("requestJson size is invalid");
        }
        try {
            JsonElement jsonElementM22163c = AbstractC12634sf.m22163c(str);
            if (!(jsonElementM22163c instanceof C13113q)) {
                throw new IllegalArgumentException("requestJson root must be an object");
            }
            C13113q c13113qM3825q = jsonElementM22163c.m3825q();
            JsonElement jsonElementM22587A = c13113qM3825q.m22587A("operation");
            if (jsonElementM22587A == null || !(jsonElementM22587A instanceof C13115s) || !(jsonElementM22587A.m3826r().f48319a instanceof String) || !OPERATIONS.contains(jsonElementM22587A.mo3828t())) {
                throw new IllegalArgumentException("operation is invalid");
            }
            String strMo3828t = jsonElementM22587A.mo3828t();
            return new Operation(0, strMo3828t, "chat.text".equals(strMo3828t) || "chat.image".equals(strMo3828t), c13113qM3825q.f48318a.containsKey("tools"));
        } catch (RuntimeException e2) {
            throw new IllegalArgumentException("requestJson is malformed", e2);
        }
    }

    public static void validateTaskName(String str) {
    }
}
