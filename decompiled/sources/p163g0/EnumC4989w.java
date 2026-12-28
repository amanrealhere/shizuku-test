package p163g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: g0.w */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4989w {
    private static final /* synthetic */ EnumC4989w[] $VALUES;
    public static final EnumC4989w Both;
    public static final EnumC4989w Horizontal;
    public static final EnumC4989w Vertical;

    static {
        EnumC4989w enumC4989w = new EnumC4989w("Vertical", 0);
        Vertical = enumC4989w;
        EnumC4989w enumC4989w2 = new EnumC4989w("Horizontal", 1);
        Horizontal = enumC4989w2;
        EnumC4989w enumC4989w3 = new EnumC4989w("Both", 2);
        Both = enumC4989w3;
        $VALUES = new EnumC4989w[]{enumC4989w, enumC4989w2, enumC4989w3};
    }

    public static EnumC4989w valueOf(String str) {
        return (EnumC4989w) Enum.valueOf(EnumC4989w.class, str);
    }

    public static EnumC4989w[] values() {
        return (EnumC4989w[]) $VALUES.clone();
    }
}
