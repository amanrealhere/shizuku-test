package p042c2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c2.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1449m1 {
    private static final /* synthetic */ EnumC1449m1[] $VALUES;
    public static final EnumC1449m1 Height;
    public static final EnumC1449m1 Width;

    static {
        EnumC1449m1 enumC1449m1 = new EnumC1449m1("Width", 0);
        Width = enumC1449m1;
        EnumC1449m1 enumC1449m2 = new EnumC1449m1("Height", 1);
        Height = enumC1449m2;
        $VALUES = new EnumC1449m1[]{enumC1449m1, enumC1449m2};
    }

    public static EnumC1449m1 valueOf(String str) {
        return (EnumC1449m1) Enum.valueOf(EnumC1449m1.class, str);
    }

    public static EnumC1449m1[] values() {
        return (EnumC1449m1[]) $VALUES.clone();
    }
}
