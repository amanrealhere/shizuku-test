package p418r8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: r8.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8918c {
    private static final /* synthetic */ EnumC8918c[] $VALUES;
    public static final EnumC8918c FATAL_ERROR;

    /* JADX INFO: renamed from: OK */
    public static final EnumC8918c f37116OK;
    public static final EnumC8918c TRANSIENT_ERROR;

    static {
        EnumC8918c enumC8918c = new EnumC8918c("OK", 0);
        f37116OK = enumC8918c;
        EnumC8918c enumC8918c2 = new EnumC8918c("TRANSIENT_ERROR", 1);
        TRANSIENT_ERROR = enumC8918c2;
        EnumC8918c enumC8918c3 = new EnumC8918c("FATAL_ERROR", 2);
        FATAL_ERROR = enumC8918c3;
        $VALUES = new EnumC8918c[]{enumC8918c, enumC8918c2, enumC8918c3};
    }

    public static EnumC8918c valueOf(String str) {
        return (EnumC8918c) Enum.valueOf(EnumC8918c.class, str);
    }

    public static EnumC8918c[] values() {
        return (EnumC8918c[]) $VALUES.clone();
    }
}
