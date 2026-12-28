package p003a2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a2.o */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0046o {
    private static final /* synthetic */ EnumC0046o[] $VALUES;
    public static final EnumC0046o Height;
    public static final EnumC0046o Width;

    static {
        EnumC0046o enumC0046o = new EnumC0046o("Width", 0);
        Width = enumC0046o;
        EnumC0046o enumC0046o2 = new EnumC0046o("Height", 1);
        Height = enumC0046o2;
        $VALUES = new EnumC0046o[]{enumC0046o, enumC0046o2};
    }

    public static EnumC0046o valueOf(String str) {
        return (EnumC0046o) Enum.valueOf(EnumC0046o.class, str);
    }

    public static EnumC0046o[] values() {
        return (EnumC0046o[]) $VALUES.clone();
    }
}
