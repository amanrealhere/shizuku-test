package p610zc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: zc.y */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13121y {
    private static final /* synthetic */ EnumC13121y[] $VALUES;
    public static final EnumC13121y ALLOW;
    public static final EnumC13121y BLOCK_ALL;
    public static final EnumC13121y BLOCK_INACCESSIBLE;
    public static final EnumC13121y INDECISIVE;

    static {
        EnumC13121y enumC13121y = new EnumC13121y("ALLOW", 0);
        ALLOW = enumC13121y;
        EnumC13121y enumC13121y2 = new EnumC13121y("INDECISIVE", 1);
        INDECISIVE = enumC13121y2;
        EnumC13121y enumC13121y3 = new EnumC13121y("BLOCK_INACCESSIBLE", 2);
        BLOCK_INACCESSIBLE = enumC13121y3;
        EnumC13121y enumC13121y4 = new EnumC13121y("BLOCK_ALL", 3);
        BLOCK_ALL = enumC13121y4;
        $VALUES = new EnumC13121y[]{enumC13121y, enumC13121y2, enumC13121y3, enumC13121y4};
    }

    public static EnumC13121y valueOf(String str) {
        return (EnumC13121y) Enum.valueOf(EnumC13121y.class, str);
    }

    public static EnumC13121y[] values() {
        return (EnumC13121y[]) $VALUES.clone();
    }
}
