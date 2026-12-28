package p580yb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: yb.w */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC12795w {
    private static final /* synthetic */ EnumC12795w[] $VALUES;
    public static final EnumC12795w EXPIRED;
    public static final EnumC12795w FRESH;
    public static final EnumC12795w STALE;

    static {
        EnumC12795w enumC12795w = new EnumC12795w("FRESH", 0);
        FRESH = enumC12795w;
        EnumC12795w enumC12795w2 = new EnumC12795w("STALE", 1);
        STALE = enumC12795w2;
        EnumC12795w enumC12795w3 = new EnumC12795w("EXPIRED", 2);
        EXPIRED = enumC12795w3;
        $VALUES = new EnumC12795w[]{enumC12795w, enumC12795w2, enumC12795w3};
    }

    public static EnumC12795w valueOf(String str) {
        return (EnumC12795w) Enum.valueOf(EnumC12795w.class, str);
    }

    public static EnumC12795w[] values() {
        return (EnumC12795w[]) $VALUES.clone();
    }
}
