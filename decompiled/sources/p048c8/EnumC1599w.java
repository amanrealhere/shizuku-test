package p048c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c8.w */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1599w {
    private static final /* synthetic */ EnumC1599w[] $VALUES;
    public static final EnumC1599w BEVEL;
    public static final EnumC1599w MITER;
    public static final EnumC1599w ROUND;

    static {
        EnumC1599w enumC1599w = new EnumC1599w("MITER", 0);
        MITER = enumC1599w;
        EnumC1599w enumC1599w2 = new EnumC1599w("ROUND", 1);
        ROUND = enumC1599w2;
        EnumC1599w enumC1599w3 = new EnumC1599w("BEVEL", 2);
        BEVEL = enumC1599w3;
        $VALUES = new EnumC1599w[]{enumC1599w, enumC1599w2, enumC1599w3};
    }

    public static EnumC1599w valueOf(String str) {
        return (EnumC1599w) Enum.valueOf(EnumC1599w.class, str);
    }

    public static EnumC1599w[] values() {
        return (EnumC1599w[]) $VALUES.clone();
    }
}
