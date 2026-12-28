package androidx.room;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.room.v */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0680v {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0680v[] $VALUES;
    public static final EnumC0680v ADD;
    public static final EnumC0680v NO_OP;
    public static final EnumC0680v REMOVE;

    static {
        EnumC0680v enumC0680v = new EnumC0680v("NO_OP", 0);
        NO_OP = enumC0680v;
        EnumC0680v enumC0680v2 = new EnumC0680v("ADD", 1);
        ADD = enumC0680v2;
        EnumC0680v enumC0680v3 = new EnumC0680v("REMOVE", 2);
        REMOVE = enumC0680v3;
        EnumC0680v[] enumC0680vArr = {enumC0680v, enumC0680v2, enumC0680v3};
        $VALUES = enumC0680vArr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0680vArr);
    }

    public static EnumC0680v valueOf(String str) {
        return (EnumC0680v) Enum.valueOf(EnumC0680v.class, str);
    }

    public static EnumC0680v[] values() {
        return (EnumC0680v[]) $VALUES.clone();
    }
}
