package com.samsung.android.app.smartcapture.pinscreen.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/util/ToastReason;", "", "MAX_PIN_WINDOW_REACHED", "DROP_NOT_POSSIBLE", "GIF_SAVED", "IMAGE_SAVED", "PIN_CLOSED", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToastReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ToastReason[] $VALUES;
    public static final ToastReason DROP_NOT_POSSIBLE;
    public static final ToastReason GIF_SAVED;
    public static final ToastReason IMAGE_SAVED;
    public static final ToastReason MAX_PIN_WINDOW_REACHED;
    public static final ToastReason PIN_CLOSED;

    static {
        ToastReason toastReason = new ToastReason("MAX_PIN_WINDOW_REACHED", 0);
        MAX_PIN_WINDOW_REACHED = toastReason;
        ToastReason toastReason2 = new ToastReason("DROP_NOT_POSSIBLE", 1);
        DROP_NOT_POSSIBLE = toastReason2;
        ToastReason toastReason3 = new ToastReason("GIF_SAVED", 2);
        GIF_SAVED = toastReason3;
        ToastReason toastReason4 = new ToastReason("IMAGE_SAVED", 3);
        IMAGE_SAVED = toastReason4;
        ToastReason toastReason5 = new ToastReason("PIN_CLOSED", 4);
        PIN_CLOSED = toastReason5;
        ToastReason[] toastReasonArr = {toastReason, toastReason2, toastReason3, toastReason4, toastReason5};
        $VALUES = toastReasonArr;
        $ENTRIES = AbstractC11664aa.m20951a(toastReasonArr);
    }

    public static ToastReason valueOf(String str) {
        return (ToastReason) Enum.valueOf(ToastReason.class, str);
    }

    public static ToastReason[] values() {
        return (ToastReason[]) $VALUES.clone();
    }
}
