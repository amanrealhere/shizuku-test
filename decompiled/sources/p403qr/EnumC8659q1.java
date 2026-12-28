package p403qr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qr.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8659q1 {
    private static final /* synthetic */ EnumC8659q1[] $VALUES;
    public static final EnumC8659q1 INTEGRITY;
    public static final EnumC8659q1 NONE;
    public static final EnumC8659q1 PRIVACY_AND_INTEGRITY;

    static {
        EnumC8659q1 enumC8659q1 = new EnumC8659q1("NONE", 0);
        NONE = enumC8659q1;
        EnumC8659q1 enumC8659q2 = new EnumC8659q1("INTEGRITY", 1);
        INTEGRITY = enumC8659q2;
        EnumC8659q1 enumC8659q3 = new EnumC8659q1("PRIVACY_AND_INTEGRITY", 2);
        PRIVACY_AND_INTEGRITY = enumC8659q3;
        $VALUES = new EnumC8659q1[]{enumC8659q1, enumC8659q2, enumC8659q3};
    }

    public static EnumC8659q1 valueOf(String str) {
        return (EnumC8659q1) Enum.valueOf(EnumC8659q1.class, str);
    }

    public static EnumC8659q1[] values() {
        return (EnumC8659q1[]) $VALUES.clone();
    }
}
