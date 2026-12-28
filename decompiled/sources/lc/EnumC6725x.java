package lc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lc.x */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6725x {
    private static final /* synthetic */ EnumC6725x[] $VALUES;
    public static final EnumC6725x INSTANCE;
    public static final EnumC6725x NONE;
    public static final EnumC6725x TYPE;

    static {
        EnumC6725x enumC6725x = new EnumC6725x("NONE", 0);
        NONE = enumC6725x;
        EnumC6725x enumC6725x2 = new EnumC6725x("TYPE", 1);
        TYPE = enumC6725x2;
        EnumC6725x enumC6725x3 = new EnumC6725x("INSTANCE", 2);
        INSTANCE = enumC6725x3;
        $VALUES = new EnumC6725x[]{enumC6725x, enumC6725x2, enumC6725x3};
    }

    public static EnumC6725x valueOf(String str) {
        return (EnumC6725x) Enum.valueOf(EnumC6725x.class, str);
    }

    public static EnumC6725x[] values() {
        return (EnumC6725x[]) $VALUES.clone();
    }
}
