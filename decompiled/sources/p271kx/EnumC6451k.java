package p271kx;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: kx.k */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6451k {
    private static final /* synthetic */ EnumC6451k[] $VALUES;
    public static final EnumC6451k COMPUTING;
    public static final EnumC6451k NOT_COMPUTED;
    public static final EnumC6451k RECURSION_WAS_DETECTED;

    static {
        EnumC6451k enumC6451k = new EnumC6451k("NOT_COMPUTED", 0);
        NOT_COMPUTED = enumC6451k;
        EnumC6451k enumC6451k2 = new EnumC6451k("COMPUTING", 1);
        COMPUTING = enumC6451k2;
        EnumC6451k enumC6451k3 = new EnumC6451k("RECURSION_WAS_DETECTED", 2);
        RECURSION_WAS_DETECTED = enumC6451k3;
        $VALUES = new EnumC6451k[]{enumC6451k, enumC6451k2, enumC6451k3};
    }

    public static EnumC6451k valueOf(String str) {
        return (EnumC6451k) Enum.valueOf(EnumC6451k.class, str);
    }

    public static EnumC6451k[] values() {
        return (EnumC6451k[]) $VALUES.clone();
    }
}
