package p467u2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: u2.f */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10005f {
    private static final /* synthetic */ EnumC10005f[] $VALUES;
    public static final EnumC10005f Ltr;
    public static final EnumC10005f Rtl;

    static {
        EnumC10005f enumC10005f = new EnumC10005f("Ltr", 0);
        Ltr = enumC10005f;
        EnumC10005f enumC10005f2 = new EnumC10005f("Rtl", 1);
        Rtl = enumC10005f2;
        $VALUES = new EnumC10005f[]{enumC10005f, enumC10005f2};
    }

    public static EnumC10005f valueOf(String str) {
        return (EnumC10005f) Enum.valueOf(EnumC10005f.class, str);
    }

    public static EnumC10005f[] values() {
        return (EnumC10005f[]) $VALUES.clone();
    }
}
