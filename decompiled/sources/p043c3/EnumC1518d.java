package p043c3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c3.d */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1518d {
    private static final /* synthetic */ EnumC1518d[] $VALUES;
    public static final EnumC1518d BASELINE;
    public static final EnumC1518d BOTTOM;
    public static final EnumC1518d CENTER;
    public static final EnumC1518d CENTER_X;
    public static final EnumC1518d CENTER_Y;
    public static final EnumC1518d LEFT;
    public static final EnumC1518d NONE;
    public static final EnumC1518d RIGHT;
    public static final EnumC1518d TOP;

    static {
        EnumC1518d enumC1518d = new EnumC1518d("NONE", 0);
        NONE = enumC1518d;
        EnumC1518d enumC1518d2 = new EnumC1518d("LEFT", 1);
        LEFT = enumC1518d2;
        EnumC1518d enumC1518d3 = new EnumC1518d("TOP", 2);
        TOP = enumC1518d3;
        EnumC1518d enumC1518d4 = new EnumC1518d("RIGHT", 3);
        RIGHT = enumC1518d4;
        EnumC1518d enumC1518d5 = new EnumC1518d("BOTTOM", 4);
        BOTTOM = enumC1518d5;
        EnumC1518d enumC1518d6 = new EnumC1518d("BASELINE", 5);
        BASELINE = enumC1518d6;
        EnumC1518d enumC1518d7 = new EnumC1518d("CENTER", 6);
        CENTER = enumC1518d7;
        EnumC1518d enumC1518d8 = new EnumC1518d("CENTER_X", 7);
        CENTER_X = enumC1518d8;
        EnumC1518d enumC1518d9 = new EnumC1518d("CENTER_Y", 8);
        CENTER_Y = enumC1518d9;
        $VALUES = new EnumC1518d[]{enumC1518d, enumC1518d2, enumC1518d3, enumC1518d4, enumC1518d5, enumC1518d6, enumC1518d7, enumC1518d8, enumC1518d9};
    }

    public static EnumC1518d valueOf(String str) {
        return (EnumC1518d) Enum.valueOf(EnumC1518d.class, str);
    }

    public static EnumC1518d[] values() {
        return (EnumC1518d[]) $VALUES.clone();
    }
}
