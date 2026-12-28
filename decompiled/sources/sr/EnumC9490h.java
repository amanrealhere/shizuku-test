package sr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sr.h */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9490h {
    private static final /* synthetic */ EnumC9490h[] $VALUES;
    public static final EnumC9490h PLAINTEXT;
    public static final EnumC9490h TLS;

    static {
        EnumC9490h enumC9490h = new EnumC9490h("TLS", 0);
        TLS = enumC9490h;
        EnumC9490h enumC9490h2 = new EnumC9490h("PLAINTEXT", 1);
        PLAINTEXT = enumC9490h2;
        $VALUES = new EnumC9490h[]{enumC9490h, enumC9490h2};
    }

    public static EnumC9490h valueOf(String str) {
        return (EnumC9490h) Enum.valueOf(EnumC9490h.class, str);
    }

    public static EnumC9490h[] values() {
        return (EnumC9490h[]) $VALUES.clone();
    }
}
