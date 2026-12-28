package p498v7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v7.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10687a {
    private static final /* synthetic */ EnumC10687a[] $VALUES;
    public static final EnumC10687a AUTOMATIC;
    public static final EnumC10687a DISABLED;
    public static final EnumC10687a ENABLED;

    static {
        EnumC10687a enumC10687a = new EnumC10687a("AUTOMATIC", 0);
        AUTOMATIC = enumC10687a;
        EnumC10687a enumC10687a2 = new EnumC10687a("ENABLED", 1);
        ENABLED = enumC10687a2;
        EnumC10687a enumC10687a3 = new EnumC10687a("DISABLED", 2);
        DISABLED = enumC10687a3;
        $VALUES = new EnumC10687a[]{enumC10687a, enumC10687a2, enumC10687a3};
    }

    public static EnumC10687a valueOf(String str) {
        return (EnumC10687a) Enum.valueOf(EnumC10687a.class, str);
    }

    public static EnumC10687a[] values() {
        return (EnumC10687a[]) $VALUES.clone();
    }
}
