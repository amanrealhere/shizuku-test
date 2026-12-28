package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.ab */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1764ab {
    private static final /* synthetic */ EnumC1764ab[] $VALUES;
    public static final EnumC1764ab ASCENDING;
    public static final EnumC1764ab DESCENDING;

    static {
        EnumC1764ab enumC1764ab = new EnumC1764ab("ASCENDING", 0);
        ASCENDING = enumC1764ab;
        EnumC1764ab enumC1764ab2 = new EnumC1764ab("DESCENDING", 1);
        DESCENDING = enumC1764ab2;
        $VALUES = new EnumC1764ab[]{enumC1764ab, enumC1764ab2};
    }

    public static EnumC1764ab valueOf(String name) {
        return (EnumC1764ab) Enum.valueOf(EnumC1764ab.class, name);
    }

    public static EnumC1764ab[] values() {
        return (EnumC1764ab[]) $VALUES.clone();
    }
}
