package sr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sr.f */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9488f {
    private static final /* synthetic */ EnumC9488f[] $VALUES;
    public static final EnumC9488f PLAINTEXT;
    public static final EnumC9488f TLS;

    static {
        EnumC9488f enumC9488f = new EnumC9488f("TLS", 0);
        TLS = enumC9488f;
        EnumC9488f enumC9488f2 = new EnumC9488f("PLAINTEXT", 1);
        PLAINTEXT = enumC9488f2;
        $VALUES = new EnumC9488f[]{enumC9488f, enumC9488f2};
    }

    public static EnumC9488f valueOf(String str) {
        return (EnumC9488f) Enum.valueOf(EnumC9488f.class, str);
    }

    public static EnumC9488f[] values() {
        return (EnumC9488f[]) $VALUES.clone();
    }
}
