package com.samsung.android.sdk.scs.p071ai.language;

/* JADX INFO: loaded from: classes2.dex */
public enum SummaryOnDeviceType {
    NOTE("Note"),
    ST_ENERGY("StEnergy"),
    VOICE_RECORDER_KEYWORDS("Keywords"),
    TITLE("Title"),
    ST_SOUND("StSound"),
    ACTION_POINT("ActionPoint");

    private final String name;

    SummaryOnDeviceType(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
