package com.samsung.android.sdk.scs.p071ai.language;

/* JADX INFO: loaded from: classes2.dex */
public enum SmartReplyCategory {
    LONG("LONG"),
    SHORT("SHORT"),
    CONTEXTUAL("CONTEXTUAL");

    private final String name;

    SmartReplyCategory(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
