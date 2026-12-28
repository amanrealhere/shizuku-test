package p082d3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: d3.s */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3844s {
    private static final /* synthetic */ EnumC3844s[] $VALUES;
    public static final EnumC3844s CENTER;
    public static final EnumC3844s END;
    public static final EnumC3844s NONE;
    public static final EnumC3844s START;

    static {
        EnumC3844s enumC3844s = new EnumC3844s("NONE", 0);
        NONE = enumC3844s;
        EnumC3844s enumC3844s2 = new EnumC3844s("START", 1);
        START = enumC3844s2;
        EnumC3844s enumC3844s3 = new EnumC3844s("END", 2);
        END = enumC3844s3;
        EnumC3844s enumC3844s4 = new EnumC3844s("CENTER", 3);
        CENTER = enumC3844s4;
        $VALUES = new EnumC3844s[]{enumC3844s, enumC3844s2, enumC3844s3, enumC3844s4};
    }

    public static EnumC3844s valueOf(String str) {
        return (EnumC3844s) Enum.valueOf(EnumC3844s.class, str);
    }

    public static EnumC3844s[] values() {
        return (EnumC3844s[]) $VALUES.clone();
    }
}
