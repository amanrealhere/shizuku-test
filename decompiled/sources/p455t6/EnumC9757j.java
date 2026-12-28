package p455t6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t6.j */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9757j {
    private static final /* synthetic */ EnumC9757j[] $VALUES;
    public static final EnumC9757j LOG;
    public static final EnumC9757j QUIET;
    public static final EnumC9757j STRICT;

    static {
        EnumC9757j enumC9757j = new EnumC9757j("STRICT", 0);
        STRICT = enumC9757j;
        EnumC9757j enumC9757j2 = new EnumC9757j("LOG", 1);
        LOG = enumC9757j2;
        EnumC9757j enumC9757j3 = new EnumC9757j("QUIET", 2);
        QUIET = enumC9757j3;
        $VALUES = new EnumC9757j[]{enumC9757j, enumC9757j2, enumC9757j3};
    }

    public static EnumC9757j valueOf(String str) {
        return (EnumC9757j) Enum.valueOf(EnumC9757j.class, str);
    }

    public static EnumC9757j[] values() {
        return (EnumC9757j[]) $VALUES.clone();
    }
}
