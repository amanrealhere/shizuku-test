package p50;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p50.a */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8172a {
    private static final /* synthetic */ EnumC8172a[] $VALUES;
    public static final EnumC8172a BILINEAR;
    public static final EnumC8172a NEAREST_NEIGHBOR;

    static {
        EnumC8172a enumC8172a = new EnumC8172a("BILINEAR", 0);
        BILINEAR = enumC8172a;
        EnumC8172a enumC8172a2 = new EnumC8172a("NEAREST_NEIGHBOR", 1);
        NEAREST_NEIGHBOR = enumC8172a2;
        $VALUES = new EnumC8172a[]{enumC8172a, enumC8172a2};
    }

    public static EnumC8172a valueOf(String name) {
        return (EnumC8172a) Enum.valueOf(EnumC8172a.class, name);
    }

    public static EnumC8172a[] values() {
        return (EnumC8172a[]) $VALUES.clone();
    }
}
