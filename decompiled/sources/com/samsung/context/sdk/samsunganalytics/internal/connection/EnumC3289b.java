package com.samsung.context.sdk.samsunganalytics.internal.connection;

/* JADX INFO: renamed from: com.samsung.context.sdk.samsunganalytics.internal.connection.b */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3289b {
    DEVICE_CONTROLLER_DIR("/v3/sdk/quotas"),
    DATA_DELETE("/v3/sdk/indiv/delete"),
    DLS_DIR(""),
    DLS_DIR_BAT("");

    String directory;

    EnumC3289b(String str) {
        this.directory = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m10001a(String str) {
        this.directory = str;
    }
}
