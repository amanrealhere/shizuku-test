package y40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: y40.f */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12274f {
    private static final /* synthetic */ EnumC12274f[] $VALUES;
    public static final EnumC12274f CIRCUMZENITHAL;
    public static final EnumC12274f CLASSIC;
    public static final EnumC12274f COMPRESSED;

    static {
        EnumC12274f enumC12274f = new EnumC12274f("CLASSIC", 0);
        CLASSIC = enumC12274f;
        EnumC12274f enumC12274f2 = new EnumC12274f("CIRCUMZENITHAL", 1);
        CIRCUMZENITHAL = enumC12274f2;
        EnumC12274f enumC12274f3 = new EnumC12274f("COMPRESSED", 2);
        COMPRESSED = enumC12274f3;
        $VALUES = new EnumC12274f[]{enumC12274f, enumC12274f2, enumC12274f3};
    }

    public static EnumC12274f valueOf(String str) {
        return (EnumC12274f) Enum.valueOf(EnumC12274f.class, str);
    }

    public static EnumC12274f[] values() {
        return (EnumC12274f[]) $VALUES.clone();
    }
}
