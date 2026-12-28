package p004a3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a3.j */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0082j {
    private static final /* synthetic */ EnumC0082j[] $VALUES;
    public static final EnumC0082j CONSTANT;
    public static final EnumC0082j ERROR;
    public static final EnumC0082j SLACK;
    public static final EnumC0082j UNKNOWN;
    public static final EnumC0082j UNRESTRICTED;

    static {
        EnumC0082j enumC0082j = new EnumC0082j("UNRESTRICTED", 0);
        UNRESTRICTED = enumC0082j;
        EnumC0082j enumC0082j2 = new EnumC0082j("CONSTANT", 1);
        CONSTANT = enumC0082j2;
        EnumC0082j enumC0082j3 = new EnumC0082j("SLACK", 2);
        SLACK = enumC0082j3;
        EnumC0082j enumC0082j4 = new EnumC0082j("ERROR", 3);
        ERROR = enumC0082j4;
        EnumC0082j enumC0082j5 = new EnumC0082j("UNKNOWN", 4);
        UNKNOWN = enumC0082j5;
        $VALUES = new EnumC0082j[]{enumC0082j, enumC0082j2, enumC0082j3, enumC0082j4, enumC0082j5};
    }

    public static EnumC0082j valueOf(String str) {
        return (EnumC0082j) Enum.valueOf(EnumC0082j.class, str);
    }

    public static EnumC0082j[] values() {
        return (EnumC0082j[]) $VALUES.clone();
    }
}
