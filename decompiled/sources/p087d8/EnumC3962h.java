package p087d8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: d8.h */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3962h {
    private static final /* synthetic */ EnumC3962h[] $VALUES;
    public static final EnumC3962h ADD;
    public static final EnumC3962h INVERT;
    public static final EnumC3962h LUMA;
    public static final EnumC3962h LUMA_INVERTED;
    public static final EnumC3962h NONE;
    public static final EnumC3962h UNKNOWN;

    static {
        EnumC3962h enumC3962h = new EnumC3962h("NONE", 0);
        NONE = enumC3962h;
        EnumC3962h enumC3962h2 = new EnumC3962h("ADD", 1);
        ADD = enumC3962h2;
        EnumC3962h enumC3962h3 = new EnumC3962h("INVERT", 2);
        INVERT = enumC3962h3;
        EnumC3962h enumC3962h4 = new EnumC3962h("LUMA", 3);
        LUMA = enumC3962h4;
        EnumC3962h enumC3962h5 = new EnumC3962h("LUMA_INVERTED", 4);
        LUMA_INVERTED = enumC3962h5;
        EnumC3962h enumC3962h6 = new EnumC3962h("UNKNOWN", 5);
        UNKNOWN = enumC3962h6;
        $VALUES = new EnumC3962h[]{enumC3962h, enumC3962h2, enumC3962h3, enumC3962h4, enumC3962h5, enumC3962h6};
    }

    public static EnumC3962h valueOf(String str) {
        return (EnumC3962h) Enum.valueOf(EnumC3962h.class, str);
    }

    public static EnumC3962h[] values() {
        return (EnumC3962h[]) $VALUES.clone();
    }
}
