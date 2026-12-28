package p003a2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a2.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0041l0 {
    private static final /* synthetic */ EnumC0041l0[] $VALUES;
    public static final EnumC0041l0 Max;
    public static final EnumC0041l0 Min;

    static {
        EnumC0041l0 enumC0041l0 = new EnumC0041l0("Min", 0);
        Min = enumC0041l0;
        EnumC0041l0 enumC0041l1 = new EnumC0041l0("Max", 1);
        Max = enumC0041l1;
        $VALUES = new EnumC0041l0[]{enumC0041l0, enumC0041l1};
    }

    public static EnumC0041l0 valueOf(String str) {
        return (EnumC0041l0) Enum.valueOf(EnumC0041l0.class, str);
    }

    public static EnumC0041l0[] values() {
        return (EnumC0041l0[]) $VALUES.clone();
    }
}
