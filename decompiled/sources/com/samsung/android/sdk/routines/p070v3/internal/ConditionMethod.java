package com.samsung.android.sdk.routines.p070v3.internal;

import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;

/* JADX INFO: loaded from: classes2.dex */
public enum ConditionMethod {
    UNKNOWN(ModelDownloader.MODEL_FEATURE_UNKNOWN),
    IS_SATISFIED("isSatisfied"),
    ON_ENABLED("onEnabled"),
    ON_DISABLED("onDisabled"),
    GET_LABEL_PARAM("getLabelParam"),
    GET_AVAILABLE_ENUMERATIONS("getAvailableEnumerations"),
    IS_VALID("isValid"),
    IS_SUPPORT("isSupport"),
    GET_CONFIG_TEMPLATE_CONTENTS("getConfigTemplateContents"),
    GET_CONFIG_PREFLIGHT("getConfigPreflight"),
    GET_ERROR_DIALOG_CONTENTS("getErrorDialogContents"),
    ON_MIGRATE("onMigrate");


    /* JADX INFO: renamed from: a */
    public final String f18059a;

    ConditionMethod(String str) {
        this.f18059a = str;
    }

    public String getValue() {
        return this.f18059a;
    }
}
