package p399qn;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qn.e */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8599e {
    private static final /* synthetic */ EnumC8599e[] $VALUES;
    public static final EnumC8599e api;
    public static final EnumC8599e odm;
    public static final EnumC8599e play;

    static {
        EnumC8599e enumC8599e = new EnumC8599e("api", 0);
        api = enumC8599e;
        EnumC8599e enumC8599e2 = new EnumC8599e("play", 1);
        play = enumC8599e2;
        EnumC8599e enumC8599e3 = new EnumC8599e("odm", 2);
        odm = enumC8599e3;
        $VALUES = new EnumC8599e[]{enumC8599e, enumC8599e2, enumC8599e3};
    }

    public static EnumC8599e valueOf(String str) {
        return (EnumC8599e) Enum.valueOf(EnumC8599e.class, str);
    }

    public static EnumC8599e[] values() {
        return (EnumC8599e[]) $VALUES.clone();
    }
}
