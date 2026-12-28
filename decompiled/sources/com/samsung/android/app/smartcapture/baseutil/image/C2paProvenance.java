package com.samsung.android.app.smartcapture.baseutil.image;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/image/C2paProvenance;", "", "SCREENSHOT", "SCROLL_CAPTURE", "SMART_SELECT", "PIN", "SCREEN_WRITE", "AI_SELECT", "OBJECT_CAPTURE", "AI_TRANSLATED", "AI_DRAWING", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class C2paProvenance {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ C2paProvenance[] $VALUES;
    public static final C2paProvenance AI_DRAWING;
    public static final C2paProvenance AI_SELECT;
    public static final C2paProvenance AI_TRANSLATED;
    public static final C2paProvenance OBJECT_CAPTURE;
    public static final C2paProvenance PIN;
    public static final C2paProvenance SCREENSHOT;
    public static final C2paProvenance SCREEN_WRITE;
    public static final C2paProvenance SCROLL_CAPTURE;
    public static final C2paProvenance SMART_SELECT;

    static {
        C2paProvenance c2paProvenance = new C2paProvenance("SCREENSHOT", 0);
        SCREENSHOT = c2paProvenance;
        C2paProvenance c2paProvenance2 = new C2paProvenance("SCROLL_CAPTURE", 1);
        SCROLL_CAPTURE = c2paProvenance2;
        C2paProvenance c2paProvenance3 = new C2paProvenance("SMART_SELECT", 2);
        SMART_SELECT = c2paProvenance3;
        C2paProvenance c2paProvenance4 = new C2paProvenance("PIN", 3);
        PIN = c2paProvenance4;
        C2paProvenance c2paProvenance5 = new C2paProvenance("SCREEN_WRITE", 4);
        SCREEN_WRITE = c2paProvenance5;
        C2paProvenance c2paProvenance6 = new C2paProvenance("AI_SELECT", 5);
        AI_SELECT = c2paProvenance6;
        C2paProvenance c2paProvenance7 = new C2paProvenance("OBJECT_CAPTURE", 6);
        OBJECT_CAPTURE = c2paProvenance7;
        C2paProvenance c2paProvenance8 = new C2paProvenance("AI_TRANSLATED", 7);
        AI_TRANSLATED = c2paProvenance8;
        C2paProvenance c2paProvenance9 = new C2paProvenance("AI_DRAWING", 8);
        AI_DRAWING = c2paProvenance9;
        C2paProvenance[] c2paProvenanceArr = {c2paProvenance, c2paProvenance2, c2paProvenance3, c2paProvenance4, c2paProvenance5, c2paProvenance6, c2paProvenance7, c2paProvenance8, c2paProvenance9};
        $VALUES = c2paProvenanceArr;
        $ENTRIES = AbstractC11664aa.m20951a(c2paProvenanceArr);
    }

    public static C2paProvenance valueOf(String str) {
        return (C2paProvenance) Enum.valueOf(C2paProvenance.class, str);
    }

    public static C2paProvenance[] values() {
        return (C2paProvenance[]) $VALUES.clone();
    }
}
