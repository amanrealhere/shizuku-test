package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.w4 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2022w4 {
    private static final /* synthetic */ EnumC2022w4[] $VALUES;
    public static final EnumC2022w4 IMMUTABLE;
    public static final EnumC2022w4 MUTABLE;
    public static final EnumC2022w4 PROTO1;

    static {
        EnumC2022w4 enumC2022w4 = new EnumC2022w4("IMMUTABLE", 0);
        IMMUTABLE = enumC2022w4;
        EnumC2022w4 enumC2022w5 = new EnumC2022w4("MUTABLE", 1);
        MUTABLE = enumC2022w5;
        EnumC2022w4 enumC2022w6 = new EnumC2022w4("PROTO1", 2);
        PROTO1 = enumC2022w6;
        $VALUES = new EnumC2022w4[]{enumC2022w4, enumC2022w5, enumC2022w6};
    }

    public static EnumC2022w4 valueOf(String name) {
        return (EnumC2022w4) Enum.valueOf(EnumC2022w4.class, name);
    }

    public static EnumC2022w4[] values() {
        return (EnumC2022w4[]) $VALUES.clone();
    }
}
