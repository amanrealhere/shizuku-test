package p082d3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: d3.f */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3831f {
    private static final /* synthetic */ EnumC3831f[] $VALUES;
    public static final EnumC3831f BASELINE;
    public static final EnumC3831f BOTTOM;
    public static final EnumC3831f HORIZONTAL_DIMENSION;
    public static final EnumC3831f LEFT;
    public static final EnumC3831f RIGHT;
    public static final EnumC3831f TOP;
    public static final EnumC3831f UNKNOWN;
    public static final EnumC3831f VERTICAL_DIMENSION;

    static {
        EnumC3831f enumC3831f = new EnumC3831f("UNKNOWN", 0);
        UNKNOWN = enumC3831f;
        EnumC3831f enumC3831f2 = new EnumC3831f("HORIZONTAL_DIMENSION", 1);
        HORIZONTAL_DIMENSION = enumC3831f2;
        EnumC3831f enumC3831f3 = new EnumC3831f("VERTICAL_DIMENSION", 2);
        VERTICAL_DIMENSION = enumC3831f3;
        EnumC3831f enumC3831f4 = new EnumC3831f("LEFT", 3);
        LEFT = enumC3831f4;
        EnumC3831f enumC3831f5 = new EnumC3831f("RIGHT", 4);
        RIGHT = enumC3831f5;
        EnumC3831f enumC3831f6 = new EnumC3831f("TOP", 5);
        TOP = enumC3831f6;
        EnumC3831f enumC3831f7 = new EnumC3831f("BOTTOM", 6);
        BOTTOM = enumC3831f7;
        EnumC3831f enumC3831f8 = new EnumC3831f("BASELINE", 7);
        BASELINE = enumC3831f8;
        $VALUES = new EnumC3831f[]{enumC3831f, enumC3831f2, enumC3831f3, enumC3831f4, enumC3831f5, enumC3831f6, enumC3831f7, enumC3831f8};
    }

    public static EnumC3831f valueOf(String str) {
        return (EnumC3831f) Enum.valueOf(EnumC3831f.class, str);
    }

    public static EnumC3831f[] values() {
        return (EnumC3831f[]) $VALUES.clone();
    }
}
