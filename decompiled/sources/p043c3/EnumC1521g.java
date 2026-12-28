package p043c3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c3.g */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1521g {
    private static final /* synthetic */ EnumC1521g[] $VALUES;
    public static final EnumC1521g FIXED;
    public static final EnumC1521g MATCH_CONSTRAINT;
    public static final EnumC1521g MATCH_PARENT;
    public static final EnumC1521g WRAP_CONTENT;

    static {
        EnumC1521g enumC1521g = new EnumC1521g("FIXED", 0);
        FIXED = enumC1521g;
        EnumC1521g enumC1521g2 = new EnumC1521g("WRAP_CONTENT", 1);
        WRAP_CONTENT = enumC1521g2;
        EnumC1521g enumC1521g3 = new EnumC1521g("MATCH_CONSTRAINT", 2);
        MATCH_CONSTRAINT = enumC1521g3;
        EnumC1521g enumC1521g4 = new EnumC1521g("MATCH_PARENT", 3);
        MATCH_PARENT = enumC1521g4;
        $VALUES = new EnumC1521g[]{enumC1521g, enumC1521g2, enumC1521g3, enumC1521g4};
    }

    public static EnumC1521g valueOf(String str) {
        return (EnumC1521g) Enum.valueOf(EnumC1521g.class, str);
    }

    public static EnumC1521g[] values() {
        return (EnumC1521g[]) $VALUES.clone();
    }
}
