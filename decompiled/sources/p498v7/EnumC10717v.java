package p498v7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v7.v */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10717v {
    private static final /* synthetic */ EnumC10717v[] $VALUES;
    public static final EnumC10717v NONE;
    public static final EnumC10717v PLAY;
    public static final EnumC10717v RESUME;

    static {
        EnumC10717v enumC10717v = new EnumC10717v("NONE", 0);
        NONE = enumC10717v;
        EnumC10717v enumC10717v2 = new EnumC10717v("PLAY", 1);
        PLAY = enumC10717v2;
        EnumC10717v enumC10717v3 = new EnumC10717v("RESUME", 2);
        RESUME = enumC10717v3;
        $VALUES = new EnumC10717v[]{enumC10717v, enumC10717v2, enumC10717v3};
    }

    public static EnumC10717v valueOf(String str) {
        return (EnumC10717v) Enum.valueOf(EnumC10717v.class, str);
    }

    public static EnumC10717v[] values() {
        return (EnumC10717v[]) $VALUES.clone();
    }
}
