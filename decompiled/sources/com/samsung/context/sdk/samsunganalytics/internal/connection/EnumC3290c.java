package com.samsung.context.sdk.samsunganalytics.internal.connection;

/* JADX INFO: renamed from: com.samsung.context.sdk.samsunganalytics.internal.connection.c */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3290c {
    REGISTRATION("https://regi.di.atlas.samsung.com"),
    POLICY("https://dc.di.atlas.samsung.com"),
    DLS("");

    String domain;

    EnumC3290c(String str) {
        this.domain = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m10002a(String str) {
        this.domain = str;
    }
}
