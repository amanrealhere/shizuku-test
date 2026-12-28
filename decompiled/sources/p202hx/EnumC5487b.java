package p202hx;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hx.b */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5487b {
    private static final /* synthetic */ EnumC5487b[] $VALUES;
    public static final EnumC5487b FUNCTION;
    public static final EnumC5487b PROPERTY;
    public static final EnumC5487b PROPERTY_GETTER;
    public static final EnumC5487b PROPERTY_SETTER;

    static {
        EnumC5487b enumC5487b = new EnumC5487b("FUNCTION", 0);
        FUNCTION = enumC5487b;
        EnumC5487b enumC5487b2 = new EnumC5487b("PROPERTY", 1);
        PROPERTY = enumC5487b2;
        EnumC5487b enumC5487b3 = new EnumC5487b("PROPERTY_GETTER", 2);
        PROPERTY_GETTER = enumC5487b3;
        EnumC5487b enumC5487b4 = new EnumC5487b("PROPERTY_SETTER", 3);
        PROPERTY_SETTER = enumC5487b4;
        $VALUES = new EnumC5487b[]{enumC5487b, enumC5487b2, enumC5487b3, enumC5487b4};
    }

    public static EnumC5487b valueOf(String str) {
        return (EnumC5487b) Enum.valueOf(EnumC5487b.class, str);
    }

    public static EnumC5487b[] values() {
        return (EnumC5487b[]) $VALUES.clone();
    }
}
