package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.e9 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1811e9 {
    private static final /* synthetic */ EnumC1811e9[] $VALUES;
    public static final EnumC1811e9 GOOGLE_INTERNAL;
    public static final EnumC1811e9 PUBLIC;

    static {
        EnumC1811e9 enumC1811e9 = new EnumC1811e9("GOOGLE_INTERNAL", 0);
        GOOGLE_INTERNAL = enumC1811e9;
        EnumC1811e9 enumC1811e10 = new EnumC1811e9("PUBLIC", 1);
        PUBLIC = enumC1811e10;
        $VALUES = new EnumC1811e9[]{enumC1811e9, enumC1811e10};
    }

    public static EnumC1811e9 valueOf(String name) {
        return (EnumC1811e9) Enum.valueOf(EnumC1811e9.class, name);
    }

    public static EnumC1811e9[] values() {
        return (EnumC1811e9[]) $VALUES.clone();
    }
}
