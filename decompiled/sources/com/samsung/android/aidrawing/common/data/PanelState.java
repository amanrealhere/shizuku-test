package com.samsung.android.aidrawing.common.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/data/PanelState;", "", "MAXIMIZED", "CREATED", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PanelState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PanelState[] $VALUES;
    public static final PanelState CREATED;
    public static final PanelState MAXIMIZED;

    static {
        PanelState panelState = new PanelState("MAXIMIZED", 0);
        MAXIMIZED = panelState;
        PanelState panelState2 = new PanelState("CREATED", 1);
        CREATED = panelState2;
        PanelState[] panelStateArr = {panelState, panelState2};
        $VALUES = panelStateArr;
        $ENTRIES = AbstractC11664aa.m20951a(panelStateArr);
    }

    public static PanelState valueOf(String str) {
        return (PanelState) Enum.valueOf(PanelState.class, str);
    }

    public static PanelState[] values() {
        return (PanelState[]) $VALUES.clone();
    }
}
