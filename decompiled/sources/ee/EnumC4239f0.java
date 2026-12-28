package ee;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ee.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4239f0 {
    private static final /* synthetic */ EnumC4239f0[] $VALUES;
    public static final EnumC4239f0 DPP;
    public static final EnumC4239f0 WIFI;

    static {
        EnumC4239f0 enumC4239f0 = new EnumC4239f0("WIFI", 0);
        WIFI = enumC4239f0;
        EnumC4239f0 enumC4239f1 = new EnumC4239f0("DPP", 1);
        DPP = enumC4239f1;
        $VALUES = new EnumC4239f0[]{enumC4239f0, enumC4239f1};
    }

    public static EnumC4239f0 valueOf(String str) {
        return (EnumC4239f0) Enum.valueOf(EnumC4239f0.class, str);
    }

    public static EnumC4239f0[] values() {
        return (EnumC4239f0[]) $VALUES.clone();
    }
}
