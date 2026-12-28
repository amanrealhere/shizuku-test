package p356ot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ot.s */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8022s {
    private static final /* synthetic */ EnumC8022s[] $VALUES;
    public static final EnumC8022s BODY;
    public static final EnumC8022s CLOSED;
    public static final EnumC8022s HEADER;

    static {
        EnumC8022s enumC8022s = new EnumC8022s("HEADER", 0);
        HEADER = enumC8022s;
        EnumC8022s enumC8022s2 = new EnumC8022s("BODY", 1);
        BODY = enumC8022s2;
        EnumC8022s enumC8022s3 = new EnumC8022s("CLOSED", 2);
        CLOSED = enumC8022s3;
        $VALUES = new EnumC8022s[]{enumC8022s, enumC8022s2, enumC8022s3};
    }

    public static EnumC8022s valueOf(String str) {
        return (EnumC8022s) Enum.valueOf(EnumC8022s.class, str);
    }

    public static EnumC8022s[] values() {
        return (EnumC8022s[]) $VALUES.clone();
    }
}
