package p610zc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: zc.z */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13122z {
    private static final /* synthetic */ EnumC13122z[] $VALUES;
    public static final EnumC13122z LEGACY_STRICT;
    public static final EnumC13122z LENIENT;
    public static final EnumC13122z STRICT;

    static {
        EnumC13122z enumC13122z = new EnumC13122z("LENIENT", 0);
        LENIENT = enumC13122z;
        EnumC13122z enumC13122z2 = new EnumC13122z("LEGACY_STRICT", 1);
        LEGACY_STRICT = enumC13122z2;
        EnumC13122z enumC13122z3 = new EnumC13122z("STRICT", 2);
        STRICT = enumC13122z3;
        $VALUES = new EnumC13122z[]{enumC13122z, enumC13122z2, enumC13122z3};
    }

    public static EnumC13122z valueOf(String str) {
        return (EnumC13122z) Enum.valueOf(EnumC13122z.class, str);
    }

    public static EnumC13122z[] values() {
        return (EnumC13122z[]) $VALUES.clone();
    }
}
