package o00;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o00.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7719b0 {
    private static final /* synthetic */ EnumC7719b0[] $VALUES;
    public static final EnumC7719b0 C1C2C3;
    public static final EnumC7719b0 C1C3C2;

    static {
        EnumC7719b0 enumC7719b0 = new EnumC7719b0("C1C2C3", 0);
        C1C2C3 = enumC7719b0;
        EnumC7719b0 enumC7719b1 = new EnumC7719b0("C1C3C2", 1);
        C1C3C2 = enumC7719b1;
        $VALUES = new EnumC7719b0[]{enumC7719b0, enumC7719b1};
    }

    public static EnumC7719b0 valueOf(String str) {
        return (EnumC7719b0) Enum.valueOf(EnumC7719b0.class, str);
    }

    public static EnumC7719b0[] values() {
        return (EnumC7719b0[]) $VALUES.clone();
    }
}
