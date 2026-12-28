package com.samsung.android.aidrawing.view.spen.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/spen/data/PenInputMode;", "", "NONE", "MODE_WRITE", "MODE_ERASER", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PenInputMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PenInputMode[] $VALUES;
    public static final PenInputMode MODE_ERASER;
    public static final PenInputMode MODE_WRITE;
    public static final PenInputMode NONE;

    static {
        PenInputMode penInputMode = new PenInputMode("NONE", 0);
        NONE = penInputMode;
        PenInputMode penInputMode2 = new PenInputMode("MODE_WRITE", 1);
        MODE_WRITE = penInputMode2;
        PenInputMode penInputMode3 = new PenInputMode("MODE_ERASER", 2);
        MODE_ERASER = penInputMode3;
        PenInputMode[] penInputModeArr = {penInputMode, penInputMode2, penInputMode3};
        $VALUES = penInputModeArr;
        $ENTRIES = AbstractC11664aa.m20951a(penInputModeArr);
    }

    public static PenInputMode valueOf(String str) {
        return (PenInputMode) Enum.valueOf(PenInputMode.class, str);
    }

    public static PenInputMode[] values() {
        return (PenInputMode[]) $VALUES.clone();
    }
}
