package com.samsung.android.app.smartcapture.pinscreen.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/model/PinWindowResizeMode;", "", "LEFT_TOP", "RIGHT_TOP", "RIGHT_BOTTOM", "LEFT_BOTTOM", "MOVE", "TAP", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinWindowResizeMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PinWindowResizeMode[] $VALUES;
    public static final PinWindowResizeMode LEFT_BOTTOM;
    public static final PinWindowResizeMode LEFT_TOP;
    public static final PinWindowResizeMode MOVE;
    public static final PinWindowResizeMode RIGHT_BOTTOM;
    public static final PinWindowResizeMode RIGHT_TOP;
    public static final PinWindowResizeMode TAP;

    static {
        PinWindowResizeMode pinWindowResizeMode = new PinWindowResizeMode("LEFT_TOP", 0);
        LEFT_TOP = pinWindowResizeMode;
        PinWindowResizeMode pinWindowResizeMode2 = new PinWindowResizeMode("RIGHT_TOP", 1);
        RIGHT_TOP = pinWindowResizeMode2;
        PinWindowResizeMode pinWindowResizeMode3 = new PinWindowResizeMode("RIGHT_BOTTOM", 2);
        RIGHT_BOTTOM = pinWindowResizeMode3;
        PinWindowResizeMode pinWindowResizeMode4 = new PinWindowResizeMode("LEFT_BOTTOM", 3);
        LEFT_BOTTOM = pinWindowResizeMode4;
        PinWindowResizeMode pinWindowResizeMode5 = new PinWindowResizeMode("MOVE", 4);
        MOVE = pinWindowResizeMode5;
        PinWindowResizeMode pinWindowResizeMode6 = new PinWindowResizeMode("TAP", 5);
        TAP = pinWindowResizeMode6;
        PinWindowResizeMode[] pinWindowResizeModeArr = {pinWindowResizeMode, pinWindowResizeMode2, pinWindowResizeMode3, pinWindowResizeMode4, pinWindowResizeMode5, pinWindowResizeMode6};
        $VALUES = pinWindowResizeModeArr;
        $ENTRIES = AbstractC11664aa.m20951a(pinWindowResizeModeArr);
    }

    public static PinWindowResizeMode valueOf(String str) {
        return (PinWindowResizeMode) Enum.valueOf(PinWindowResizeMode.class, str);
    }

    public static PinWindowResizeMode[] values() {
        return (PinWindowResizeMode[]) $VALUES.clone();
    }
}
