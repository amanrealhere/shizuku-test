package p565xw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12139f {
    private static final /* synthetic */ EnumC12139f[] $VALUES;
    public static final EnumC12139f BOTH;
    public static final EnumC12139f CONFLICTS_ONLY;
    public static final EnumC12139f SUCCESS_ONLY;

    static {
        EnumC12139f enumC12139f = new EnumC12139f("CONFLICTS_ONLY", 0);
        CONFLICTS_ONLY = enumC12139f;
        EnumC12139f enumC12139f2 = new EnumC12139f("SUCCESS_ONLY", 1);
        SUCCESS_ONLY = enumC12139f2;
        EnumC12139f enumC12139f3 = new EnumC12139f("BOTH", 2);
        BOTH = enumC12139f3;
        $VALUES = new EnumC12139f[]{enumC12139f, enumC12139f2, enumC12139f3};
    }

    public static EnumC12139f valueOf(String str) {
        return (EnumC12139f) Enum.valueOf(EnumC12139f.class, str);
    }

    public static EnumC12139f[] values() {
        return (EnumC12139f[]) $VALUES.clone();
    }
}
