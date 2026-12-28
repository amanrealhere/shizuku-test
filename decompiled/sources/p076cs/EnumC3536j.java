package p076cs;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cs.j */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3536j {
    private static final /* synthetic */ EnumC3536j[] $VALUES;
    public static final EnumC3536j HTTP;
    public static final EnumC3536j SOCKS;
    public static final EnumC3536j UNKNOWN;

    static {
        EnumC3536j enumC3536j = new EnumC3536j("SOCKS", 0);
        SOCKS = enumC3536j;
        EnumC3536j enumC3536j2 = new EnumC3536j("HTTP", 1);
        HTTP = enumC3536j2;
        EnumC3536j enumC3536j3 = new EnumC3536j("UNKNOWN", 2);
        UNKNOWN = enumC3536j3;
        $VALUES = new EnumC3536j[]{enumC3536j, enumC3536j2, enumC3536j3};
    }

    public static EnumC3536j valueOf(String str) {
        return (EnumC3536j) Enum.valueOf(EnumC3536j.class, str);
    }

    public static EnumC3536j[] values() {
        return (EnumC3536j[]) $VALUES.clone();
    }
}
