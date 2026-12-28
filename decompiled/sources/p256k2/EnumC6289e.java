package p256k2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: k2.e */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6289e {
    private static final /* synthetic */ EnumC6289e[] $VALUES;
    public static final EnumC6289e Clickable;
    public static final EnumC6289e Link;
    public static final EnumC6289e Paragraph;
    public static final EnumC6289e Span;
    public static final EnumC6289e String;
    public static final EnumC6289e Url;
    public static final EnumC6289e VerbatimTts;

    static {
        EnumC6289e enumC6289e = new EnumC6289e("Paragraph", 0);
        Paragraph = enumC6289e;
        EnumC6289e enumC6289e2 = new EnumC6289e("Span", 1);
        Span = enumC6289e2;
        EnumC6289e enumC6289e3 = new EnumC6289e("VerbatimTts", 2);
        VerbatimTts = enumC6289e3;
        EnumC6289e enumC6289e4 = new EnumC6289e("Url", 3);
        Url = enumC6289e4;
        EnumC6289e enumC6289e5 = new EnumC6289e("Link", 4);
        Link = enumC6289e5;
        EnumC6289e enumC6289e6 = new EnumC6289e("Clickable", 5);
        Clickable = enumC6289e6;
        EnumC6289e enumC6289e7 = new EnumC6289e("String", 6);
        String = enumC6289e7;
        $VALUES = new EnumC6289e[]{enumC6289e, enumC6289e2, enumC6289e3, enumC6289e4, enumC6289e5, enumC6289e6, enumC6289e7};
    }

    public static EnumC6289e valueOf(String str) {
        return (EnumC6289e) Enum.valueOf(EnumC6289e.class, str);
    }

    public static EnumC6289e[] values() {
        return (EnumC6289e[]) $VALUES.clone();
    }
}
