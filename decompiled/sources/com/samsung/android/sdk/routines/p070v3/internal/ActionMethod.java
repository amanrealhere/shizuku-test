package com.samsung.android.sdk.routines.p070v3.internal;

import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;

/* JADX INFO: loaded from: classes2.dex */
public enum ActionMethod {
    UNKNOWN(ModelDownloader.MODEL_FEATURE_UNKNOWN),
    GET_CURRENT_PARAM("getCurrentParam"),
    PERFORM_ACTION("performAction"),
    RECOVER_ACTION("recoverAction"),
    GET_LABEL_PARAM("getLabelParam"),
    GET_PARAMETER_REPRESENTATION("getParameterRepresentation"),
    GET_AVAILABLE_ENUMERATIONS("getAvailableEnumerations"),
    GET_PREVIEW_IMAGE_FILE_DESCRIPTOR("getPreviewImageFileDescriptor"),
    IS_VALID("isValid"),
    IS_SUPPORT("isSupport"),
    GET_CONFIG_TEMPLATE_CONTENTS("getConfigTemplateContents"),
    GET_CONFIG_PREFLIGHT("getConfigPreflight"),
    GET_ERROR_DIALOG_CONTENTS("getErrorDialogContents"),
    ON_MIGRATE("onMigrate");


    /* JADX INFO: renamed from: a */
    public final String f18041a;

    ActionMethod(String str) {
        this.f18041a = str;
    }

    public String getValue() {
        return this.f18041a;
    }
}
