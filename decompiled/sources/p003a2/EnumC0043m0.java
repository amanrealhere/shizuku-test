package p003a2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a2.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0043m0 {
    private static final /* synthetic */ EnumC0043m0[] $VALUES;
    public static final EnumC0043m0 Height;
    public static final EnumC0043m0 Width;

    static {
        EnumC0043m0 enumC0043m0 = new EnumC0043m0("Width", 0);
        Width = enumC0043m0;
        EnumC0043m0 enumC0043m1 = new EnumC0043m0("Height", 1);
        Height = enumC0043m1;
        $VALUES = new EnumC0043m0[]{enumC0043m0, enumC0043m1};
    }

    public static EnumC0043m0 valueOf(String str) {
        return (EnumC0043m0) Enum.valueOf(EnumC0043m0.class, str);
    }

    public static EnumC0043m0[] values() {
        return (EnumC0043m0[]) $VALUES.clone();
    }
}
