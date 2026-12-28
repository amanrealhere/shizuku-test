package ws;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ws.d */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11469d {
    private static final /* synthetic */ EnumC11469d[] $VALUES;
    public static final EnumC11469d CBC;
    public static final EnumC11469d GCM;

    static {
        EnumC11469d enumC11469d = new EnumC11469d("GCM", 0);
        GCM = enumC11469d;
        EnumC11469d enumC11469d2 = new EnumC11469d("CBC", 1);
        CBC = enumC11469d2;
        $VALUES = new EnumC11469d[]{enumC11469d, enumC11469d2};
    }

    public static EnumC11469d valueOf(String str) {
        return (EnumC11469d) Enum.valueOf(EnumC11469d.class, str);
    }

    public static EnumC11469d[] values() {
        return (EnumC11469d[]) $VALUES.clone();
    }
}
