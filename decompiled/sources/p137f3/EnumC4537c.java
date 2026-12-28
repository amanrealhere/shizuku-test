package p137f3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: f3.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4537c {
    private static final /* synthetic */ EnumC4537c[] $VALUES;
    public static final EnumC4537c BOOLEAN_TYPE;
    public static final EnumC4537c COLOR_DRAWABLE_TYPE;
    public static final EnumC4537c COLOR_TYPE;
    public static final EnumC4537c DIMENSION_TYPE;
    public static final EnumC4537c FLOAT_TYPE;
    public static final EnumC4537c INT_TYPE;
    public static final EnumC4537c REFERENCE_TYPE;
    public static final EnumC4537c STRING_TYPE;

    static {
        EnumC4537c enumC4537c = new EnumC4537c("INT_TYPE", 0);
        INT_TYPE = enumC4537c;
        EnumC4537c enumC4537c2 = new EnumC4537c("FLOAT_TYPE", 1);
        FLOAT_TYPE = enumC4537c2;
        EnumC4537c enumC4537c3 = new EnumC4537c("COLOR_TYPE", 2);
        COLOR_TYPE = enumC4537c3;
        EnumC4537c enumC4537c4 = new EnumC4537c("COLOR_DRAWABLE_TYPE", 3);
        COLOR_DRAWABLE_TYPE = enumC4537c4;
        EnumC4537c enumC4537c5 = new EnumC4537c("STRING_TYPE", 4);
        STRING_TYPE = enumC4537c5;
        EnumC4537c enumC4537c6 = new EnumC4537c("BOOLEAN_TYPE", 5);
        BOOLEAN_TYPE = enumC4537c6;
        EnumC4537c enumC4537c7 = new EnumC4537c("DIMENSION_TYPE", 6);
        DIMENSION_TYPE = enumC4537c7;
        EnumC4537c enumC4537c8 = new EnumC4537c("REFERENCE_TYPE", 7);
        REFERENCE_TYPE = enumC4537c8;
        $VALUES = new EnumC4537c[]{enumC4537c, enumC4537c2, enumC4537c3, enumC4537c4, enumC4537c5, enumC4537c6, enumC4537c7, enumC4537c8};
    }

    public static EnumC4537c valueOf(String name) {
        return (EnumC4537c) Enum.valueOf(EnumC4537c.class, name);
    }

    public static EnumC4537c[] values() {
        return (EnumC4537c[]) $VALUES.clone();
    }
}
