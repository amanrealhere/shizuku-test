package p048c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c8.v */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1598v {
    private static final /* synthetic */ EnumC1598v[] $VALUES;
    public static final EnumC1598v BUTT;
    public static final EnumC1598v ROUND;
    public static final EnumC1598v UNKNOWN;

    static {
        EnumC1598v enumC1598v = new EnumC1598v("BUTT", 0);
        BUTT = enumC1598v;
        EnumC1598v enumC1598v2 = new EnumC1598v("ROUND", 1);
        ROUND = enumC1598v2;
        EnumC1598v enumC1598v3 = new EnumC1598v("UNKNOWN", 2);
        UNKNOWN = enumC1598v3;
        $VALUES = new EnumC1598v[]{enumC1598v, enumC1598v2, enumC1598v3};
    }

    public static EnumC1598v valueOf(String str) {
        return (EnumC1598v) Enum.valueOf(EnumC1598v.class, str);
    }

    public static EnumC1598v[] values() {
        return (EnumC1598v[]) $VALUES.clone();
    }
}
