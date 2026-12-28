package p048c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c8.i */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1585i {
    private static final /* synthetic */ EnumC1585i[] $VALUES;
    public static final EnumC1585i MASK_MODE_ADD;
    public static final EnumC1585i MASK_MODE_INTERSECT;
    public static final EnumC1585i MASK_MODE_NONE;
    public static final EnumC1585i MASK_MODE_SUBTRACT;

    static {
        EnumC1585i enumC1585i = new EnumC1585i("MASK_MODE_ADD", 0);
        MASK_MODE_ADD = enumC1585i;
        EnumC1585i enumC1585i2 = new EnumC1585i("MASK_MODE_SUBTRACT", 1);
        MASK_MODE_SUBTRACT = enumC1585i2;
        EnumC1585i enumC1585i3 = new EnumC1585i("MASK_MODE_INTERSECT", 2);
        MASK_MODE_INTERSECT = enumC1585i3;
        EnumC1585i enumC1585i4 = new EnumC1585i("MASK_MODE_NONE", 3);
        MASK_MODE_NONE = enumC1585i4;
        $VALUES = new EnumC1585i[]{enumC1585i, enumC1585i2, enumC1585i3, enumC1585i4};
    }

    public static EnumC1585i valueOf(String str) {
        return (EnumC1585i) Enum.valueOf(EnumC1585i.class, str);
    }

    public static EnumC1585i[] values() {
        return (EnumC1585i[]) $VALUES.clone();
    }
}
