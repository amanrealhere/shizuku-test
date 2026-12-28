package com.sec.spac.shaded.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.l */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3470l {
    private static final /* synthetic */ EnumC3470l[] $VALUES;
    public static final EnumC3470l CONTROL;
    public static final EnumC3470l NEW_ALL_CASES;
    public static final EnumC3470l NEW_TAGS_LENGTHS_UNSIGNED_ONLY;

    static {
        EnumC3470l enumC3470l = new EnumC3470l("CONTROL", 0);
        CONTROL = enumC3470l;
        EnumC3470l enumC3470l2 = new EnumC3470l("NEW_ALL_CASES", 1);
        NEW_ALL_CASES = enumC3470l2;
        EnumC3470l enumC3470l3 = new EnumC3470l("NEW_TAGS_LENGTHS_UNSIGNED_ONLY", 2);
        NEW_TAGS_LENGTHS_UNSIGNED_ONLY = enumC3470l3;
        $VALUES = new EnumC3470l[]{enumC3470l, enumC3470l2, enumC3470l3};
    }

    public static EnumC3470l valueOf(String name) {
        return (EnumC3470l) Enum.valueOf(EnumC3470l.class, name);
    }

    public static EnumC3470l[] values() {
        return (EnumC3470l[]) $VALUES.clone();
    }
}
