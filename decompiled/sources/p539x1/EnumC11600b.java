package p539x1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x1.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC11600b {
    private static final /* synthetic */ EnumC11600b[] $VALUES;
    public static final EnumC11600b Impulse;
    public static final EnumC11600b Lsq2;

    static {
        EnumC11600b enumC11600b = new EnumC11600b("Lsq2", 0);
        Lsq2 = enumC11600b;
        EnumC11600b enumC11600b2 = new EnumC11600b("Impulse", 1);
        Impulse = enumC11600b2;
        $VALUES = new EnumC11600b[]{enumC11600b, enumC11600b2};
    }

    public static EnumC11600b valueOf(String str) {
        return (EnumC11600b) Enum.valueOf(EnumC11600b.class, str);
    }

    public static EnumC11600b[] values() {
        return (EnumC11600b[]) $VALUES.clone();
    }
}
