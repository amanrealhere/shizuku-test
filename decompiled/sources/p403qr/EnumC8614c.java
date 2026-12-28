package p403qr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8614c {
    private static final /* synthetic */ EnumC8614c[] $VALUES;
    public static final EnumC8614c DEBUG;
    public static final EnumC8614c ERROR;
    public static final EnumC8614c INFO;
    public static final EnumC8614c WARNING;

    static {
        EnumC8614c enumC8614c = new EnumC8614c("DEBUG", 0);
        DEBUG = enumC8614c;
        EnumC8614c enumC8614c2 = new EnumC8614c("INFO", 1);
        INFO = enumC8614c2;
        EnumC8614c enumC8614c3 = new EnumC8614c("WARNING", 2);
        WARNING = enumC8614c3;
        EnumC8614c enumC8614c4 = new EnumC8614c("ERROR", 3);
        ERROR = enumC8614c4;
        $VALUES = new EnumC8614c[]{enumC8614c, enumC8614c2, enumC8614c3, enumC8614c4};
    }

    public static EnumC8614c valueOf(String str) {
        return (EnumC8614c) Enum.valueOf(EnumC8614c.class, str);
    }

    public static EnumC8614c[] values() {
        return (EnumC8614c[]) $VALUES.clone();
    }
}
