package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.z7 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2061z7 {
    private static final /* synthetic */ EnumC2061z7[] $VALUES;
    public static final EnumC2061z7 BOTH;
    public static final EnumC2061z7 LIST;
    public static final EnumC2061z7 MAP;

    static {
        EnumC2061z7 enumC2061z7 = new EnumC2061z7("MAP", 0);
        MAP = enumC2061z7;
        EnumC2061z7 enumC2061z8 = new EnumC2061z7("LIST", 1);
        LIST = enumC2061z8;
        EnumC2061z7 enumC2061z9 = new EnumC2061z7("BOTH", 2);
        BOTH = enumC2061z9;
        $VALUES = new EnumC2061z7[]{enumC2061z7, enumC2061z8, enumC2061z9};
    }

    public static EnumC2061z7 valueOf(String name) {
        return (EnumC2061z7) Enum.valueOf(EnumC2061z7.class, name);
    }

    public static EnumC2061z7[] values() {
        return (EnumC2061z7[]) $VALUES.clone();
    }
}
