package p565xw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xw.g */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12140g {
    private static final /* synthetic */ EnumC12140g[] $VALUES;
    public static final EnumC12140g INCOMPATIBLE;
    public static final EnumC12140g OVERRIDABLE;
    public static final EnumC12140g UNKNOWN;

    static {
        EnumC12140g enumC12140g = new EnumC12140g("OVERRIDABLE", 0);
        OVERRIDABLE = enumC12140g;
        EnumC12140g enumC12140g2 = new EnumC12140g("INCOMPATIBLE", 1);
        INCOMPATIBLE = enumC12140g2;
        EnumC12140g enumC12140g3 = new EnumC12140g("UNKNOWN", 2);
        UNKNOWN = enumC12140g3;
        $VALUES = new EnumC12140g[]{enumC12140g, enumC12140g2, enumC12140g3};
    }

    public static EnumC12140g valueOf(String str) {
        return (EnumC12140g) Enum.valueOf(EnumC12140g.class, str);
    }

    public static EnumC12140g[] values() {
        return (EnumC12140g[]) $VALUES.clone();
    }
}
