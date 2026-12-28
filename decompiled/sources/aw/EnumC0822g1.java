package aw;

import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aw.g1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0822g1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0822g1[] $VALUES;
    public static final EnumC0822g1 API_VERSION;
    public static final EnumC0822g1 COMPILER_VERSION;
    public static final EnumC0822g1 LANGUAGE_VERSION;
    public static final EnumC0822g1 UNKNOWN;

    static {
        EnumC0822g1 enumC0822g1 = new EnumC0822g1("LANGUAGE_VERSION", 0);
        LANGUAGE_VERSION = enumC0822g1;
        EnumC0822g1 enumC0822g2 = new EnumC0822g1("COMPILER_VERSION", 1);
        COMPILER_VERSION = enumC0822g2;
        EnumC0822g1 enumC0822g3 = new EnumC0822g1("API_VERSION", 2);
        API_VERSION = enumC0822g3;
        EnumC0822g1 enumC0822g4 = new EnumC0822g1("UNKNOWN", 3);
        UNKNOWN = enumC0822g4;
        EnumC0822g1[] enumC0822g1Arr = {enumC0822g1, enumC0822g2, enumC0822g3, enumC0822g4};
        $VALUES = enumC0822g1Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0822g1Arr);
    }

    public static EnumC0822g1 valueOf(String str) {
        return (EnumC0822g1) Enum.valueOf(EnumC0822g1.class, str);
    }

    public static EnumC0822g1[] values() {
        return (EnumC0822g1[]) $VALUES.clone();
    }
}
