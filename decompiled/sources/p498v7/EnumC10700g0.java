package p498v7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v7.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10700g0 {
    private static final /* synthetic */ EnumC10700g0[] $VALUES;
    public static final EnumC10700g0 AUTOMATIC;
    public static final EnumC10700g0 HARDWARE;
    public static final EnumC10700g0 SOFTWARE;

    static {
        EnumC10700g0 enumC10700g0 = new EnumC10700g0("AUTOMATIC", 0);
        AUTOMATIC = enumC10700g0;
        EnumC10700g0 enumC10700g1 = new EnumC10700g0("HARDWARE", 1);
        HARDWARE = enumC10700g1;
        EnumC10700g0 enumC10700g2 = new EnumC10700g0("SOFTWARE", 2);
        SOFTWARE = enumC10700g2;
        $VALUES = new EnumC10700g0[]{enumC10700g0, enumC10700g1, enumC10700g2};
    }

    public static EnumC10700g0 valueOf(String str) {
        return (EnumC10700g0) Enum.valueOf(EnumC10700g0.class, str);
    }

    public static EnumC10700g0[] values() {
        return (EnumC10700g0[]) $VALUES.clone();
    }
}
