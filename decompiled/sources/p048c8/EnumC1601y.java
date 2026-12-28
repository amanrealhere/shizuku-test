package p048c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c8.y */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1601y {
    private static final /* synthetic */ EnumC1601y[] $VALUES;
    public static final EnumC1601y INDIVIDUALLY;
    public static final EnumC1601y SIMULTANEOUSLY;

    static {
        EnumC1601y enumC1601y = new EnumC1601y("SIMULTANEOUSLY", 0);
        SIMULTANEOUSLY = enumC1601y;
        EnumC1601y enumC1601y2 = new EnumC1601y("INDIVIDUALLY", 1);
        INDIVIDUALLY = enumC1601y2;
        $VALUES = new EnumC1601y[]{enumC1601y, enumC1601y2};
    }

    public static EnumC1601y valueOf(String str) {
        return (EnumC1601y) Enum.valueOf(EnumC1601y.class, str);
    }

    public static EnumC1601y[] values() {
        return (EnumC1601y[]) $VALUES.clone();
    }
}
