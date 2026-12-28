package androidx.room;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.room.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0642g0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0642g0[] $VALUES;
    public static final EnumC0642g0 AUTOMATIC;
    public static final EnumC0642g0 TRUNCATE;
    public static final EnumC0642g0 WRITE_AHEAD_LOGGING;

    static {
        EnumC0642g0 enumC0642g0 = new EnumC0642g0("AUTOMATIC", 0);
        AUTOMATIC = enumC0642g0;
        EnumC0642g0 enumC0642g1 = new EnumC0642g0("TRUNCATE", 1);
        TRUNCATE = enumC0642g1;
        EnumC0642g0 enumC0642g2 = new EnumC0642g0("WRITE_AHEAD_LOGGING", 2);
        WRITE_AHEAD_LOGGING = enumC0642g2;
        EnumC0642g0[] enumC0642g0Arr = {enumC0642g0, enumC0642g1, enumC0642g2};
        $VALUES = enumC0642g0Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0642g0Arr);
    }

    public static EnumC0642g0 valueOf(String str) {
        return (EnumC0642g0) Enum.valueOf(EnumC0642g0.class, str);
    }

    public static EnumC0642g0[] values() {
        return (EnumC0642g0[]) $VALUES.clone();
    }
}
