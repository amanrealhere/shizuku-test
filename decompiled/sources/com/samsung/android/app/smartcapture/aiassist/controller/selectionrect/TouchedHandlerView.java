package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/TouchedHandlerView;", "", "NONE", "LINE", "HANDLER", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TouchedHandlerView {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TouchedHandlerView[] $VALUES;
    public static final TouchedHandlerView HANDLER;
    public static final TouchedHandlerView LINE;
    public static final TouchedHandlerView NONE;

    static {
        TouchedHandlerView touchedHandlerView = new TouchedHandlerView("NONE", 0);
        NONE = touchedHandlerView;
        TouchedHandlerView touchedHandlerView2 = new TouchedHandlerView("LINE", 1);
        LINE = touchedHandlerView2;
        TouchedHandlerView touchedHandlerView3 = new TouchedHandlerView("HANDLER", 2);
        HANDLER = touchedHandlerView3;
        TouchedHandlerView[] touchedHandlerViewArr = {touchedHandlerView, touchedHandlerView2, touchedHandlerView3};
        $VALUES = touchedHandlerViewArr;
        $ENTRIES = AbstractC11664aa.m20951a(touchedHandlerViewArr);
    }

    public static TouchedHandlerView valueOf(String str) {
        return (TouchedHandlerView) Enum.valueOf(TouchedHandlerView.class, str);
    }

    public static TouchedHandlerView[] values() {
        return (TouchedHandlerView[]) $VALUES.clone();
    }
}
