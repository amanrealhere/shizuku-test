package p009a8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a8.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0167b {
    private static final /* synthetic */ EnumC0167b[] $VALUES;
    public static final EnumC0167b CENTER;
    public static final EnumC0167b LEFT_ALIGN;
    public static final EnumC0167b RIGHT_ALIGN;

    static {
        EnumC0167b enumC0167b = new EnumC0167b("LEFT_ALIGN", 0);
        LEFT_ALIGN = enumC0167b;
        EnumC0167b enumC0167b2 = new EnumC0167b("RIGHT_ALIGN", 1);
        RIGHT_ALIGN = enumC0167b2;
        EnumC0167b enumC0167b3 = new EnumC0167b("CENTER", 2);
        CENTER = enumC0167b3;
        $VALUES = new EnumC0167b[]{enumC0167b, enumC0167b2, enumC0167b3};
    }

    public static EnumC0167b valueOf(String str) {
        return (EnumC0167b) Enum.valueOf(EnumC0167b.class, str);
    }

    public static EnumC0167b[] values() {
        return (EnumC0167b[]) $VALUES.clone();
    }
}
