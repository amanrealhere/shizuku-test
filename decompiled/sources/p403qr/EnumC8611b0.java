package p403qr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qr.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8611b0 {
    private static final /* synthetic */ EnumC8611b0[] $VALUES;
    public static final EnumC8611b0 CT_ERROR;
    public static final EnumC8611b0 CT_INFO;
    public static final EnumC8611b0 CT_UNKNOWN;
    public static final EnumC8611b0 CT_WARNING;

    static {
        EnumC8611b0 enumC8611b0 = new EnumC8611b0("CT_UNKNOWN", 0);
        CT_UNKNOWN = enumC8611b0;
        EnumC8611b0 enumC8611b1 = new EnumC8611b0("CT_INFO", 1);
        CT_INFO = enumC8611b1;
        EnumC8611b0 enumC8611b2 = new EnumC8611b0("CT_WARNING", 2);
        CT_WARNING = enumC8611b2;
        EnumC8611b0 enumC8611b3 = new EnumC8611b0("CT_ERROR", 3);
        CT_ERROR = enumC8611b3;
        $VALUES = new EnumC8611b0[]{enumC8611b0, enumC8611b1, enumC8611b2, enumC8611b3};
    }

    public static EnumC8611b0 valueOf(String str) {
        return (EnumC8611b0) Enum.valueOf(EnumC8611b0.class, str);
    }

    public static EnumC8611b0[] values() {
        return (EnumC8611b0[]) $VALUES.clone();
    }
}
