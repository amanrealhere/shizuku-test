package p356ot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ot.k */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8014k {
    private static final /* synthetic */ EnumC8014k[] $VALUES;
    public static final EnumC8014k BODY;
    public static final EnumC8014k HEADER0;
    public static final EnumC8014k LENGTH;
    public static final EnumC8014k MASK_KEY;

    static {
        EnumC8014k enumC8014k = new EnumC8014k("HEADER0", 0);
        HEADER0 = enumC8014k;
        EnumC8014k enumC8014k2 = new EnumC8014k("LENGTH", 1);
        LENGTH = enumC8014k2;
        EnumC8014k enumC8014k3 = new EnumC8014k("MASK_KEY", 2);
        MASK_KEY = enumC8014k3;
        EnumC8014k enumC8014k4 = new EnumC8014k("BODY", 3);
        BODY = enumC8014k4;
        $VALUES = new EnumC8014k[]{enumC8014k, enumC8014k2, enumC8014k3, enumC8014k4};
    }

    public static EnumC8014k valueOf(String str) {
        return (EnumC8014k) Enum.valueOf(EnumC8014k.class, str);
    }

    public static EnumC8014k[] values() {
        return (EnumC8014k[]) $VALUES.clone();
    }
}
