package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/CapsuleType;", "", "EXTERNAL_SEARCH_BIXBY", "AI_ASSIST", "STICKER", "QR", "SCREEN_CATEGORY", "TOOLBAR", "TRANSLATE", "POPUP", "EDIT", "GIF", "WRITING_ASSIST", "SET_AS_WALLPAPER", "TABLE", "ENTITY", "INVALID", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CapsuleType[] $VALUES;
    public static final CapsuleType AI_ASSIST;
    public static final CapsuleType EDIT;
    public static final CapsuleType ENTITY;
    public static final CapsuleType EXTERNAL_SEARCH_BIXBY;
    public static final CapsuleType GIF;
    public static final CapsuleType INVALID;
    public static final CapsuleType POPUP;

    /* JADX INFO: renamed from: QR */
    public static final CapsuleType f12028QR;
    public static final CapsuleType SCREEN_CATEGORY;
    public static final CapsuleType SET_AS_WALLPAPER;
    public static final CapsuleType STICKER;
    public static final CapsuleType TABLE;
    public static final CapsuleType TOOLBAR;
    public static final CapsuleType TRANSLATE;
    public static final CapsuleType WRITING_ASSIST;

    static {
        CapsuleType capsuleType = new CapsuleType("EXTERNAL_SEARCH_BIXBY", 0);
        EXTERNAL_SEARCH_BIXBY = capsuleType;
        CapsuleType capsuleType2 = new CapsuleType("AI_ASSIST", 1);
        AI_ASSIST = capsuleType2;
        CapsuleType capsuleType3 = new CapsuleType("STICKER", 2);
        STICKER = capsuleType3;
        CapsuleType capsuleType4 = new CapsuleType("QR", 3);
        f12028QR = capsuleType4;
        CapsuleType capsuleType5 = new CapsuleType("SCREEN_CATEGORY", 4);
        SCREEN_CATEGORY = capsuleType5;
        CapsuleType capsuleType6 = new CapsuleType("TOOLBAR", 5);
        TOOLBAR = capsuleType6;
        CapsuleType capsuleType7 = new CapsuleType("TRANSLATE", 6);
        TRANSLATE = capsuleType7;
        CapsuleType capsuleType8 = new CapsuleType("POPUP", 7);
        POPUP = capsuleType8;
        CapsuleType capsuleType9 = new CapsuleType("EDIT", 8);
        EDIT = capsuleType9;
        CapsuleType capsuleType10 = new CapsuleType("GIF", 9);
        GIF = capsuleType10;
        CapsuleType capsuleType11 = new CapsuleType("WRITING_ASSIST", 10);
        WRITING_ASSIST = capsuleType11;
        CapsuleType capsuleType12 = new CapsuleType("SET_AS_WALLPAPER", 11);
        SET_AS_WALLPAPER = capsuleType12;
        CapsuleType capsuleType13 = new CapsuleType("TABLE", 12);
        TABLE = capsuleType13;
        CapsuleType capsuleType14 = new CapsuleType("ENTITY", 13);
        ENTITY = capsuleType14;
        CapsuleType capsuleType15 = new CapsuleType("INVALID", 14);
        INVALID = capsuleType15;
        CapsuleType[] capsuleTypeArr = {capsuleType, capsuleType2, capsuleType3, capsuleType4, capsuleType5, capsuleType6, capsuleType7, capsuleType8, capsuleType9, capsuleType10, capsuleType11, capsuleType12, capsuleType13, capsuleType14, capsuleType15};
        $VALUES = capsuleTypeArr;
        $ENTRIES = AbstractC11664aa.m20951a(capsuleTypeArr);
    }

    public static CapsuleType valueOf(String str) {
        return (CapsuleType) Enum.valueOf(CapsuleType.class, str);
    }

    public static CapsuleType[] values() {
        return (CapsuleType[]) $VALUES.clone();
    }
}
