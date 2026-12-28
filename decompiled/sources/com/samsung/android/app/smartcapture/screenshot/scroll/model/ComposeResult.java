package com.samsung.android.app.smartcapture.screenshot.scroll.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/model/ComposeResult;", "", "UNKNOWN", "SUCCESS", "NO_OVERLAPPED_AREA", "SAME_IMAGE", "BITMAP_SIZE_MISMATCH", "COMPOSING_BUFFER_FULL", "INCORRECT_BITMAP", "CAPTURE_FAILED", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ComposeResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ComposeResult[] $VALUES;
    public static final ComposeResult BITMAP_SIZE_MISMATCH;
    public static final ComposeResult CAPTURE_FAILED;
    public static final ComposeResult COMPOSING_BUFFER_FULL;
    public static final ComposeResult INCORRECT_BITMAP;
    public static final ComposeResult NO_OVERLAPPED_AREA;
    public static final ComposeResult SAME_IMAGE;
    public static final ComposeResult SUCCESS;
    public static final ComposeResult UNKNOWN;

    static {
        ComposeResult composeResult = new ComposeResult("UNKNOWN", 0);
        UNKNOWN = composeResult;
        ComposeResult composeResult2 = new ComposeResult("SUCCESS", 1);
        SUCCESS = composeResult2;
        ComposeResult composeResult3 = new ComposeResult("NO_OVERLAPPED_AREA", 2);
        NO_OVERLAPPED_AREA = composeResult3;
        ComposeResult composeResult4 = new ComposeResult("SAME_IMAGE", 3);
        SAME_IMAGE = composeResult4;
        ComposeResult composeResult5 = new ComposeResult("BITMAP_SIZE_MISMATCH", 4);
        BITMAP_SIZE_MISMATCH = composeResult5;
        ComposeResult composeResult6 = new ComposeResult("COMPOSING_BUFFER_FULL", 5);
        COMPOSING_BUFFER_FULL = composeResult6;
        ComposeResult composeResult7 = new ComposeResult("INCORRECT_BITMAP", 6);
        INCORRECT_BITMAP = composeResult7;
        ComposeResult composeResult8 = new ComposeResult("CAPTURE_FAILED", 7);
        CAPTURE_FAILED = composeResult8;
        ComposeResult[] composeResultArr = {composeResult, composeResult2, composeResult3, composeResult4, composeResult5, composeResult6, composeResult7, composeResult8};
        $VALUES = composeResultArr;
        $ENTRIES = AbstractC11664aa.m20951a(composeResultArr);
    }

    public static ComposeResult valueOf(String str) {
        return (ComposeResult) Enum.valueOf(ComposeResult.class, str);
    }

    public static ComposeResult[] values() {
        return (ComposeResult[]) $VALUES.clone();
    }
}
