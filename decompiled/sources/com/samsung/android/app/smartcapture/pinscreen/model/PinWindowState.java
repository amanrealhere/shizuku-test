package com.samsung.android.app.smartcapture.pinscreen.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/model/PinWindowState;", "", "MINIMIZED", "EXPANDED", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PinWindowState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PinWindowState[] $VALUES;
    public static final PinWindowState EXPANDED;
    public static final PinWindowState MINIMIZED;

    static {
        PinWindowState pinWindowState = new PinWindowState("MINIMIZED", 0);
        MINIMIZED = pinWindowState;
        PinWindowState pinWindowState2 = new PinWindowState("EXPANDED", 1);
        EXPANDED = pinWindowState2;
        PinWindowState[] pinWindowStateArr = {pinWindowState, pinWindowState2};
        $VALUES = pinWindowStateArr;
        $ENTRIES = AbstractC11664aa.m20951a(pinWindowStateArr);
    }

    public static PinWindowState valueOf(String str) {
        return (PinWindowState) Enum.valueOf(PinWindowState.class, str);
    }

    public static PinWindowState[] values() {
        return (PinWindowState[]) $VALUES.clone();
    }
}
