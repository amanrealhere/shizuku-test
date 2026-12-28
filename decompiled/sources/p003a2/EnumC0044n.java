package p003a2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a2.n */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0044n {
    private static final /* synthetic */ EnumC0044n[] $VALUES;
    public static final EnumC0044n Max;
    public static final EnumC0044n Min;

    static {
        EnumC0044n enumC0044n = new EnumC0044n("Min", 0);
        Min = enumC0044n;
        EnumC0044n enumC0044n2 = new EnumC0044n("Max", 1);
        Max = enumC0044n2;
        $VALUES = new EnumC0044n[]{enumC0044n, enumC0044n2};
    }

    public static EnumC0044n valueOf(String str) {
        return (EnumC0044n) Enum.valueOf(EnumC0044n.class, str);
    }

    public static EnumC0044n[] values() {
        return (EnumC0044n[]) $VALUES.clone();
    }
}
