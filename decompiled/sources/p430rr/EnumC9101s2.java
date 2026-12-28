package p430rr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rr.s2 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9101s2 {
    private static final /* synthetic */ EnumC9101s2[] $VALUES;
    public static final EnumC9101s2 ERROR;
    public static final EnumC9101s2 NO_RESOLUTION;
    public static final EnumC9101s2 SUCCESS;

    static {
        EnumC9101s2 enumC9101s2 = new EnumC9101s2("NO_RESOLUTION", 0);
        NO_RESOLUTION = enumC9101s2;
        EnumC9101s2 enumC9101s3 = new EnumC9101s2("SUCCESS", 1);
        SUCCESS = enumC9101s3;
        EnumC9101s2 enumC9101s4 = new EnumC9101s2("ERROR", 2);
        ERROR = enumC9101s4;
        $VALUES = new EnumC9101s2[]{enumC9101s2, enumC9101s3, enumC9101s4};
    }

    public static EnumC9101s2 valueOf(String str) {
        return (EnumC9101s2) Enum.valueOf(EnumC9101s2.class, str);
    }

    public static EnumC9101s2[] values() {
        return (EnumC9101s2[]) $VALUES.clone();
    }
}
