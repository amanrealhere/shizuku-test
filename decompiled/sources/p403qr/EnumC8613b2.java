package p403qr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qr.b2 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8613b2 {
    private static final /* synthetic */ EnumC8613b2[] $VALUES;
    public static final EnumC8613b2 CUSTOM_MANAGERS;
    public static final EnumC8613b2 FAKE;
    public static final EnumC8613b2 MTLS;

    static {
        EnumC8613b2 enumC8613b2 = new EnumC8613b2("FAKE", 0);
        FAKE = enumC8613b2;
        EnumC8613b2 enumC8613b3 = new EnumC8613b2("MTLS", 1);
        MTLS = enumC8613b3;
        EnumC8613b2 enumC8613b4 = new EnumC8613b2("CUSTOM_MANAGERS", 2);
        CUSTOM_MANAGERS = enumC8613b4;
        $VALUES = new EnumC8613b2[]{enumC8613b2, enumC8613b3, enumC8613b4};
    }

    public static EnumC8613b2 valueOf(String str) {
        return (EnumC8613b2) Enum.valueOf(EnumC8613b2.class, str);
    }

    public static EnumC8613b2[] values() {
        return (EnumC8613b2[]) $VALUES.clone();
    }
}
