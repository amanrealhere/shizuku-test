package androidx.room;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.room.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0628b1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0628b1[] $VALUES;
    public static final EnumC0628b1 DEFERRED;
    public static final EnumC0628b1 EXCLUSIVE;
    public static final EnumC0628b1 IMMEDIATE;

    static {
        EnumC0628b1 enumC0628b1 = new EnumC0628b1("DEFERRED", 0);
        DEFERRED = enumC0628b1;
        EnumC0628b1 enumC0628b2 = new EnumC0628b1("IMMEDIATE", 1);
        IMMEDIATE = enumC0628b2;
        EnumC0628b1 enumC0628b3 = new EnumC0628b1("EXCLUSIVE", 2);
        EXCLUSIVE = enumC0628b3;
        EnumC0628b1[] enumC0628b1Arr = {enumC0628b1, enumC0628b2, enumC0628b3};
        $VALUES = enumC0628b1Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0628b1Arr);
    }

    public static EnumC0628b1 valueOf(String str) {
        return (EnumC0628b1) Enum.valueOf(EnumC0628b1.class, str);
    }

    public static EnumC0628b1[] values() {
        return (EnumC0628b1[]) $VALUES.clone();
    }
}
