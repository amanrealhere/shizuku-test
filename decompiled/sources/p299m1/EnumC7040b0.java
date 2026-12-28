package p299m1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m1.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7040b0 {
    private static final /* synthetic */ EnumC7040b0[] $VALUES;
    public static final EnumC7040b0 Clockwise;
    public static final EnumC7040b0 CounterClockwise;

    static {
        EnumC7040b0 enumC7040b0 = new EnumC7040b0("CounterClockwise", 0);
        CounterClockwise = enumC7040b0;
        EnumC7040b0 enumC7040b1 = new EnumC7040b0("Clockwise", 1);
        Clockwise = enumC7040b1;
        $VALUES = new EnumC7040b0[]{enumC7040b0, enumC7040b1};
    }

    public static EnumC7040b0 valueOf(String str) {
        return (EnumC7040b0) Enum.valueOf(EnumC7040b0.class, str);
    }

    public static EnumC7040b0[] values() {
        return (EnumC7040b0[]) $VALUES.clone();
    }
}
