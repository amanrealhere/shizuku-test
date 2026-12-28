package p517w1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w1.h */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10903h {
    private static final /* synthetic */ EnumC10903h[] $VALUES;
    public static final EnumC10903h Final;
    public static final EnumC10903h Initial;
    public static final EnumC10903h Main;

    static {
        EnumC10903h enumC10903h = new EnumC10903h("Initial", 0);
        Initial = enumC10903h;
        EnumC10903h enumC10903h2 = new EnumC10903h("Main", 1);
        Main = enumC10903h2;
        EnumC10903h enumC10903h3 = new EnumC10903h("Final", 2);
        Final = enumC10903h3;
        $VALUES = new EnumC10903h[]{enumC10903h, enumC10903h2, enumC10903h3};
    }

    public static EnumC10903h valueOf(String str) {
        return (EnumC10903h) Enum.valueOf(EnumC10903h.class, str);
    }

    public static EnumC10903h[] values() {
        return (EnumC10903h[]) $VALUES.clone();
    }
}
