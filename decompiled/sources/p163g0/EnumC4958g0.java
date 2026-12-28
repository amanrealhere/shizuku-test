package p163g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: g0.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4958g0 {
    private static final /* synthetic */ EnumC4958g0[] $VALUES;
    public static final EnumC4958g0 Max;
    public static final EnumC4958g0 Min;

    static {
        EnumC4958g0 enumC4958g0 = new EnumC4958g0("Min", 0);
        Min = enumC4958g0;
        EnumC4958g0 enumC4958g1 = new EnumC4958g0("Max", 1);
        Max = enumC4958g1;
        $VALUES = new EnumC4958g0[]{enumC4958g0, enumC4958g1};
    }

    public static EnumC4958g0 valueOf(String str) {
        return (EnumC4958g0) Enum.valueOf(EnumC4958g0.class, str);
    }

    public static EnumC4958g0[] values() {
        return (EnumC4958g0[]) $VALUES.clone();
    }
}
