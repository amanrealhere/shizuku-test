package p042c2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c2.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1446l1 {
    private static final /* synthetic */ EnumC1446l1[] $VALUES;
    public static final EnumC1446l1 Max;
    public static final EnumC1446l1 Min;

    static {
        EnumC1446l1 enumC1446l1 = new EnumC1446l1("Min", 0);
        Min = enumC1446l1;
        EnumC1446l1 enumC1446l2 = new EnumC1446l1("Max", 1);
        Max = enumC1446l2;
        $VALUES = new EnumC1446l1[]{enumC1446l1, enumC1446l2};
    }

    public static EnumC1446l1 valueOf(String str) {
        return (EnumC1446l1) Enum.valueOf(EnumC1446l1.class, str);
    }

    public static EnumC1446l1[] values() {
        return (EnumC1446l1[]) $VALUES.clone();
    }
}
