package com.samsung.android.sdk.scs.p071ai.translation;

/* JADX INFO: loaded from: classes2.dex */
public enum LanguageDirectionState {
    UNKNOWN(-1),
    AVAILABLE(0),
    AVAILABLE_BY_PIVOT(1),
    DOWNLOADABLE(2),
    UNAUTHORIZED_RESOURCE(3);

    private final int value;

    LanguageDirectionState(int i11) {
        this.value = i11;
    }

    public static LanguageDirectionState from(int i11) {
        for (LanguageDirectionState languageDirectionState : values()) {
            if (languageDirectionState.value() == i11) {
                return languageDirectionState;
            }
        }
        return UNKNOWN;
    }

    public int value() {
        return this.value;
    }
}
