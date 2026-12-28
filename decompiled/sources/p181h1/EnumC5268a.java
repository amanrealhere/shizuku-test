package p181h1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: h1.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5268a {
    private static final /* synthetic */ EnumC5268a[] $VALUES;
    public static final EnumC5268a SHOW_ORIGINAL;
    public static final EnumC5268a SHOW_TRANSLATED;

    static {
        EnumC5268a enumC5268a = new EnumC5268a("SHOW_ORIGINAL", 0);
        SHOW_ORIGINAL = enumC5268a;
        EnumC5268a enumC5268a2 = new EnumC5268a("SHOW_TRANSLATED", 1);
        SHOW_TRANSLATED = enumC5268a2;
        $VALUES = new EnumC5268a[]{enumC5268a, enumC5268a2};
    }

    public static EnumC5268a valueOf(String str) {
        return (EnumC5268a) Enum.valueOf(EnumC5268a.class, str);
    }

    public static EnumC5268a[] values() {
        return (EnumC5268a[]) $VALUES.clone();
    }
}
