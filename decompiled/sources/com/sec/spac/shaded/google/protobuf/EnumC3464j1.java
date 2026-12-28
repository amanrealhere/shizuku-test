package com.sec.spac.shaded.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.j1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3464j1 {
    private static final /* synthetic */ EnumC3464j1[] $VALUES;
    public static final EnumC3464j1 EDITIONS;
    public static final EnumC3464j1 PROTO2;
    public static final EnumC3464j1 PROTO3;

    static {
        EnumC3464j1 enumC3464j1 = new EnumC3464j1("PROTO2", 0);
        PROTO2 = enumC3464j1;
        EnumC3464j1 enumC3464j2 = new EnumC3464j1("PROTO3", 1);
        PROTO3 = enumC3464j2;
        EnumC3464j1 enumC3464j3 = new EnumC3464j1("EDITIONS", 2);
        EDITIONS = enumC3464j3;
        $VALUES = new EnumC3464j1[]{enumC3464j1, enumC3464j2, enumC3464j3};
    }

    public static EnumC3464j1 valueOf(String name) {
        return (EnumC3464j1) Enum.valueOf(EnumC3464j1.class, name);
    }

    public static EnumC3464j1[] values() {
        return (EnumC3464j1[]) $VALUES.clone();
    }
}
