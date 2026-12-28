package p580yb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: yb.p */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC12788p {
    private static final /* synthetic */ EnumC12788p[] $VALUES;
    public static final EnumC12788p JSON;
    public static final EnumC12788p TEXT;

    static {
        EnumC12788p enumC12788p = new EnumC12788p("TEXT", 0);
        TEXT = enumC12788p;
        EnumC12788p enumC12788p2 = new EnumC12788p("JSON", 1);
        JSON = enumC12788p2;
        $VALUES = new EnumC12788p[]{enumC12788p, enumC12788p2};
    }

    public static EnumC12788p valueOf(String str) {
        return (EnumC12788p) Enum.valueOf(EnumC12788p.class, str);
    }

    public static EnumC12788p[] values() {
        return (EnumC12788p[]) $VALUES.clone();
    }
}
