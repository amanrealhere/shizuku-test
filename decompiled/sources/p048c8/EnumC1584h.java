package p048c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c8.h */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1584h {
    private static final /* synthetic */ EnumC1584h[] $VALUES;
    public static final EnumC1584h ADD;
    public static final EnumC1584h COLOR;
    public static final EnumC1584h COLOR_BURN;
    public static final EnumC1584h COLOR_DODGE;
    public static final EnumC1584h DARKEN;
    public static final EnumC1584h DIFFERENCE;
    public static final EnumC1584h EXCLUSION;
    public static final EnumC1584h HARD_LIGHT;
    public static final EnumC1584h HARD_MIX;
    public static final EnumC1584h HUE;
    public static final EnumC1584h LIGHTEN;
    public static final EnumC1584h LUMINOSITY;
    public static final EnumC1584h MULTIPLY;
    public static final EnumC1584h NORMAL;
    public static final EnumC1584h OVERLAY;
    public static final EnumC1584h SATURATION;
    public static final EnumC1584h SCREEN;
    public static final EnumC1584h SOFT_LIGHT;

    static {
        EnumC1584h enumC1584h = new EnumC1584h("NORMAL", 0);
        NORMAL = enumC1584h;
        EnumC1584h enumC1584h2 = new EnumC1584h("MULTIPLY", 1);
        MULTIPLY = enumC1584h2;
        EnumC1584h enumC1584h3 = new EnumC1584h("SCREEN", 2);
        SCREEN = enumC1584h3;
        EnumC1584h enumC1584h4 = new EnumC1584h("OVERLAY", 3);
        OVERLAY = enumC1584h4;
        EnumC1584h enumC1584h5 = new EnumC1584h("DARKEN", 4);
        DARKEN = enumC1584h5;
        EnumC1584h enumC1584h6 = new EnumC1584h("LIGHTEN", 5);
        LIGHTEN = enumC1584h6;
        EnumC1584h enumC1584h7 = new EnumC1584h("COLOR_DODGE", 6);
        COLOR_DODGE = enumC1584h7;
        EnumC1584h enumC1584h8 = new EnumC1584h("COLOR_BURN", 7);
        COLOR_BURN = enumC1584h8;
        EnumC1584h enumC1584h9 = new EnumC1584h("HARD_LIGHT", 8);
        HARD_LIGHT = enumC1584h9;
        EnumC1584h enumC1584h10 = new EnumC1584h("SOFT_LIGHT", 9);
        SOFT_LIGHT = enumC1584h10;
        EnumC1584h enumC1584h11 = new EnumC1584h("DIFFERENCE", 10);
        DIFFERENCE = enumC1584h11;
        EnumC1584h enumC1584h12 = new EnumC1584h("EXCLUSION", 11);
        EXCLUSION = enumC1584h12;
        EnumC1584h enumC1584h13 = new EnumC1584h("HUE", 12);
        HUE = enumC1584h13;
        EnumC1584h enumC1584h14 = new EnumC1584h("SATURATION", 13);
        SATURATION = enumC1584h14;
        EnumC1584h enumC1584h15 = new EnumC1584h("COLOR", 14);
        COLOR = enumC1584h15;
        EnumC1584h enumC1584h16 = new EnumC1584h("LUMINOSITY", 15);
        LUMINOSITY = enumC1584h16;
        EnumC1584h enumC1584h17 = new EnumC1584h("ADD", 16);
        ADD = enumC1584h17;
        EnumC1584h enumC1584h18 = new EnumC1584h("HARD_MIX", 17);
        HARD_MIX = enumC1584h18;
        $VALUES = new EnumC1584h[]{enumC1584h, enumC1584h2, enumC1584h3, enumC1584h4, enumC1584h5, enumC1584h6, enumC1584h7, enumC1584h8, enumC1584h9, enumC1584h10, enumC1584h11, enumC1584h12, enumC1584h13, enumC1584h14, enumC1584h15, enumC1584h16, enumC1584h17, enumC1584h18};
    }

    public static EnumC1584h valueOf(String str) {
        return (EnumC1584h) Enum.valueOf(EnumC1584h.class, str);
    }

    public static EnumC1584h[] values() {
        return (EnumC1584h[]) $VALUES.clone();
    }
}
