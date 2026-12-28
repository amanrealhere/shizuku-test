package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.o8 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1930o8 {
    private static final /* synthetic */ EnumC1930o8[] $VALUES;
    public static final EnumC1930o8 EXTENSION_SET;
    public static final EnumC1930o8 MESSAGE;

    static {
        EnumC1930o8 enumC1930o8 = new EnumC1930o8("MESSAGE", 0);
        MESSAGE = enumC1930o8;
        EnumC1930o8 enumC1930o9 = new EnumC1930o8("EXTENSION_SET", 1);
        EXTENSION_SET = enumC1930o9;
        $VALUES = new EnumC1930o8[]{enumC1930o8, enumC1930o9};
    }

    public static EnumC1930o8 valueOf(String name) {
        return (EnumC1930o8) Enum.valueOf(EnumC1930o8.class, name);
    }

    public static EnumC1930o8[] values() {
        return (EnumC1930o8[]) $VALUES.clone();
    }
}
