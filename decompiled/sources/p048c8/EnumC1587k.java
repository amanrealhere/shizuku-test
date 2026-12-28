package p048c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c8.k */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1587k {
    private static final /* synthetic */ EnumC1587k[] $VALUES;
    public static final EnumC1587k ADD;
    public static final EnumC1587k EXCLUDE_INTERSECTIONS;
    public static final EnumC1587k INTERSECT;
    public static final EnumC1587k MERGE;
    public static final EnumC1587k SUBTRACT;

    static {
        EnumC1587k enumC1587k = new EnumC1587k("MERGE", 0);
        MERGE = enumC1587k;
        EnumC1587k enumC1587k2 = new EnumC1587k("ADD", 1);
        ADD = enumC1587k2;
        EnumC1587k enumC1587k3 = new EnumC1587k("SUBTRACT", 2);
        SUBTRACT = enumC1587k3;
        EnumC1587k enumC1587k4 = new EnumC1587k("INTERSECT", 3);
        INTERSECT = enumC1587k4;
        EnumC1587k enumC1587k5 = new EnumC1587k("EXCLUDE_INTERSECTIONS", 4);
        EXCLUDE_INTERSECTIONS = enumC1587k5;
        $VALUES = new EnumC1587k[]{enumC1587k, enumC1587k2, enumC1587k3, enumC1587k4, enumC1587k5};
    }

    public static EnumC1587k valueOf(String str) {
        return (EnumC1587k) Enum.valueOf(EnumC1587k.class, str);
    }

    public static EnumC1587k[] values() {
        return (EnumC1587k[]) $VALUES.clone();
    }
}
