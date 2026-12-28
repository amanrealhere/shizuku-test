package p319n8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: n8.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7515c {
    private static final /* synthetic */ EnumC7515c[] $VALUES;
    public static final EnumC7515c DEFAULT;
    public static final EnumC7515c HIGHEST;
    public static final EnumC7515c VERY_LOW;

    static {
        EnumC7515c enumC7515c = new EnumC7515c("DEFAULT", 0);
        DEFAULT = enumC7515c;
        EnumC7515c enumC7515c2 = new EnumC7515c("VERY_LOW", 1);
        VERY_LOW = enumC7515c2;
        EnumC7515c enumC7515c3 = new EnumC7515c("HIGHEST", 2);
        HIGHEST = enumC7515c3;
        $VALUES = new EnumC7515c[]{enumC7515c, enumC7515c2, enumC7515c3};
    }

    public static EnumC7515c valueOf(String str) {
        return (EnumC7515c) Enum.valueOf(EnumC7515c.class, str);
    }

    public static EnumC7515c[] values() {
        return (EnumC7515c[]) $VALUES.clone();
    }
}
