package com.samsung.android.app.smartcapture.solution.model;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/BoundaryType;", "", "ICON", ParameterTypeConst.TYPE_IMAGE, "TEXT", "TABLE", "ROW", "COLUMN", "UNKNOWN", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BoundaryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BoundaryType[] $VALUES;
    public static final BoundaryType COLUMN;
    public static final BoundaryType ICON;
    public static final BoundaryType IMAGE;
    public static final BoundaryType ROW;
    public static final BoundaryType TABLE;
    public static final BoundaryType TEXT;
    public static final BoundaryType UNKNOWN;

    static {
        BoundaryType boundaryType = new BoundaryType("ICON", 0);
        ICON = boundaryType;
        BoundaryType boundaryType2 = new BoundaryType(ParameterTypeConst.TYPE_IMAGE, 1);
        IMAGE = boundaryType2;
        BoundaryType boundaryType3 = new BoundaryType("TEXT", 2);
        TEXT = boundaryType3;
        BoundaryType boundaryType4 = new BoundaryType("TABLE", 3);
        TABLE = boundaryType4;
        BoundaryType boundaryType5 = new BoundaryType("ROW", 4);
        ROW = boundaryType5;
        BoundaryType boundaryType6 = new BoundaryType("COLUMN", 5);
        COLUMN = boundaryType6;
        BoundaryType boundaryType7 = new BoundaryType("UNKNOWN", 6);
        UNKNOWN = boundaryType7;
        BoundaryType[] boundaryTypeArr = {boundaryType, boundaryType2, boundaryType3, boundaryType4, boundaryType5, boundaryType6, boundaryType7};
        $VALUES = boundaryTypeArr;
        $ENTRIES = AbstractC11664aa.m20951a(boundaryTypeArr);
    }

    public static BoundaryType valueOf(String str) {
        return (BoundaryType) Enum.valueOf(BoundaryType.class, str);
    }

    public static BoundaryType[] values() {
        return (BoundaryType[]) $VALUES.clone();
    }
}
