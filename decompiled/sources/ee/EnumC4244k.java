package ee;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ee.k */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4244k {
    private static final /* synthetic */ EnumC4244k[] $VALUES;
    public static final EnumC4244k ANNIVERSARY;
    public static final EnumC4244k CUSTOM;
    public static final EnumC4244k OTHER;

    static {
        EnumC4244k enumC4244k = new EnumC4244k("CUSTOM", 0);
        CUSTOM = enumC4244k;
        EnumC4244k enumC4244k2 = new EnumC4244k("ANNIVERSARY", 1);
        ANNIVERSARY = enumC4244k2;
        EnumC4244k enumC4244k3 = new EnumC4244k("OTHER", 2);
        OTHER = enumC4244k3;
        $VALUES = new EnumC4244k[]{enumC4244k, enumC4244k2, enumC4244k3};
    }

    public static EnumC4244k valueOf(String str) {
        return (EnumC4244k) Enum.valueOf(EnumC4244k.class, str);
    }

    public static EnumC4244k[] values() {
        return (EnumC4244k[]) $VALUES.clone();
    }
}
