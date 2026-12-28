package p430rr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rr.x */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9131x {
    private static final /* synthetic */ EnumC9131x[] $VALUES;
    public static final EnumC9131x DROPPED;
    public static final EnumC9131x MISCARRIED;
    public static final EnumC9131x PROCESSED;
    public static final EnumC9131x REFUSED;

    static {
        EnumC9131x enumC9131x = new EnumC9131x("PROCESSED", 0);
        PROCESSED = enumC9131x;
        EnumC9131x enumC9131x2 = new EnumC9131x("REFUSED", 1);
        REFUSED = enumC9131x2;
        EnumC9131x enumC9131x3 = new EnumC9131x("DROPPED", 2);
        DROPPED = enumC9131x3;
        EnumC9131x enumC9131x4 = new EnumC9131x("MISCARRIED", 3);
        MISCARRIED = enumC9131x4;
        $VALUES = new EnumC9131x[]{enumC9131x, enumC9131x2, enumC9131x3, enumC9131x4};
    }

    public static EnumC9131x valueOf(String str) {
        return (EnumC9131x) Enum.valueOf(EnumC9131x.class, str);
    }

    public static EnumC9131x[] values() {
        return (EnumC9131x[]) $VALUES.clone();
    }
}
