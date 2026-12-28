package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.y8 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2050y8 {
    private static final /* synthetic */ EnumC2050y8[] $VALUES;
    public static final EnumC2050y8 EDITIONS;
    public static final EnumC2050y8 PROTO2;
    public static final EnumC2050y8 PROTO3;

    static {
        EnumC2050y8 enumC2050y8 = new EnumC2050y8("PROTO2", 0);
        PROTO2 = enumC2050y8;
        EnumC2050y8 enumC2050y9 = new EnumC2050y8("PROTO3", 1);
        PROTO3 = enumC2050y9;
        EnumC2050y8 enumC2050y10 = new EnumC2050y8("EDITIONS", 2);
        EDITIONS = enumC2050y10;
        $VALUES = new EnumC2050y8[]{enumC2050y8, enumC2050y9, enumC2050y10};
    }

    public static EnumC2050y8 valueOf(String name) {
        return (EnumC2050y8) Enum.valueOf(EnumC2050y8.class, name);
    }

    public static EnumC2050y8[] values() {
        return (EnumC2050y8[]) $VALUES.clone();
    }
}
