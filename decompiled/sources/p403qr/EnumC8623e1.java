package p403qr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qr.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8623e1 {
    private static final /* synthetic */ EnumC8623e1[] $VALUES;
    public static final EnumC8623e1 BIDI_STREAMING;
    public static final EnumC8623e1 CLIENT_STREAMING;
    public static final EnumC8623e1 SERVER_STREAMING;
    public static final EnumC8623e1 UNARY;
    public static final EnumC8623e1 UNKNOWN;

    static {
        EnumC8623e1 enumC8623e1 = new EnumC8623e1("UNARY", 0);
        UNARY = enumC8623e1;
        EnumC8623e1 enumC8623e2 = new EnumC8623e1("CLIENT_STREAMING", 1);
        CLIENT_STREAMING = enumC8623e2;
        EnumC8623e1 enumC8623e3 = new EnumC8623e1("SERVER_STREAMING", 2);
        SERVER_STREAMING = enumC8623e3;
        EnumC8623e1 enumC8623e4 = new EnumC8623e1("BIDI_STREAMING", 3);
        BIDI_STREAMING = enumC8623e4;
        EnumC8623e1 enumC8623e5 = new EnumC8623e1("UNKNOWN", 4);
        UNKNOWN = enumC8623e5;
        $VALUES = new EnumC8623e1[]{enumC8623e1, enumC8623e2, enumC8623e3, enumC8623e4, enumC8623e5};
    }

    public static EnumC8623e1 valueOf(String str) {
        return (EnumC8623e1) Enum.valueOf(EnumC8623e1.class, str);
    }

    public static EnumC8623e1[] values() {
        return (EnumC8623e1[]) $VALUES.clone();
    }
}
