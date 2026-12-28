package p499v8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v8.e */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10726e {
    private static final /* synthetic */ EnumC10726e[] $VALUES;
    public static final EnumC10726e DEVICE_CHARGING;
    public static final EnumC10726e DEVICE_IDLE;
    public static final EnumC10726e NETWORK_UNMETERED;

    static {
        EnumC10726e enumC10726e = new EnumC10726e("NETWORK_UNMETERED", 0);
        NETWORK_UNMETERED = enumC10726e;
        EnumC10726e enumC10726e2 = new EnumC10726e("DEVICE_IDLE", 1);
        DEVICE_IDLE = enumC10726e2;
        EnumC10726e enumC10726e3 = new EnumC10726e("DEVICE_CHARGING", 2);
        DEVICE_CHARGING = enumC10726e3;
        $VALUES = new EnumC10726e[]{enumC10726e, enumC10726e2, enumC10726e3};
    }

    public static EnumC10726e valueOf(String str) {
        return (EnumC10726e) Enum.valueOf(EnumC10726e.class, str);
    }

    public static EnumC10726e[] values() {
        return (EnumC10726e[]) $VALUES.clone();
    }
}
