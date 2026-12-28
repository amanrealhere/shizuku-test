package p494v2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v2.j */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10649j {
    private static final /* synthetic */ EnumC10649j[] $VALUES;
    public static final EnumC10649j Ltr;
    public static final EnumC10649j Rtl;

    static {
        EnumC10649j enumC10649j = new EnumC10649j("Ltr", 0);
        Ltr = enumC10649j;
        EnumC10649j enumC10649j2 = new EnumC10649j("Rtl", 1);
        Rtl = enumC10649j2;
        $VALUES = new EnumC10649j[]{enumC10649j, enumC10649j2};
    }

    public static EnumC10649j valueOf(String str) {
        return (EnumC10649j) Enum.valueOf(EnumC10649j.class, str);
    }

    public static EnumC10649j[] values() {
        return (EnumC10649j[]) $VALUES.clone();
    }
}
