package p048c8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c8.f */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1582f {
    private static final /* synthetic */ EnumC1582f[] $VALUES;
    public static final EnumC1582f LINEAR;
    public static final EnumC1582f RADIAL;

    static {
        EnumC1582f enumC1582f = new EnumC1582f("LINEAR", 0);
        LINEAR = enumC1582f;
        EnumC1582f enumC1582f2 = new EnumC1582f("RADIAL", 1);
        RADIAL = enumC1582f2;
        $VALUES = new EnumC1582f[]{enumC1582f, enumC1582f2};
    }

    public static EnumC1582f valueOf(String str) {
        return (EnumC1582f) Enum.valueOf(EnumC1582f.class, str);
    }

    public static EnumC1582f[] values() {
        return (EnumC1582f[]) $VALUES.clone();
    }
}
