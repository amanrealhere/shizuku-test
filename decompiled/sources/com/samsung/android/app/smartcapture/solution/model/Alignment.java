package com.samsung.android.app.smartcapture.solution.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Alignment;", "", "LEFT", "CENTER", "RIGHT", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class Alignment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Alignment[] $VALUES;
    public static final Alignment CENTER;
    public static final Alignment LEFT;
    public static final Alignment RIGHT;

    static {
        Alignment alignment = new Alignment("LEFT", 0);
        LEFT = alignment;
        Alignment alignment2 = new Alignment("CENTER", 1);
        CENTER = alignment2;
        Alignment alignment3 = new Alignment("RIGHT", 2);
        RIGHT = alignment3;
        Alignment[] alignmentArr = {alignment, alignment2, alignment3};
        $VALUES = alignmentArr;
        $ENTRIES = AbstractC11664aa.m20951a(alignmentArr);
    }

    public static Alignment valueOf(String str) {
        return (Alignment) Enum.valueOf(Alignment.class, str);
    }

    public static Alignment[] values() {
        return (Alignment[]) $VALUES.clone();
    }
}
