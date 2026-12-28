package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.c4 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1782c4 {
    private static final /* synthetic */ EnumC1782c4[] $VALUES;
    public static final EnumC1782c4 AGGREGATES_ONLY;
    public static final EnumC1782c4 ALL_SYMBOLS;
    public static final EnumC1782c4 TYPES_ONLY;

    static {
        EnumC1782c4 enumC1782c4 = new EnumC1782c4("TYPES_ONLY", 0);
        TYPES_ONLY = enumC1782c4;
        EnumC1782c4 enumC1782c5 = new EnumC1782c4("AGGREGATES_ONLY", 1);
        AGGREGATES_ONLY = enumC1782c5;
        EnumC1782c4 enumC1782c6 = new EnumC1782c4("ALL_SYMBOLS", 2);
        ALL_SYMBOLS = enumC1782c6;
        $VALUES = new EnumC1782c4[]{enumC1782c4, enumC1782c5, enumC1782c6};
    }

    public static EnumC1782c4 valueOf(String name) {
        return (EnumC1782c4) Enum.valueOf(EnumC1782c4.class, name);
    }

    public static EnumC1782c4[] values() {
        return (EnumC1782c4[]) $VALUES.clone();
    }
}
