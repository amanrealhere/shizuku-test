package p040c0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c0.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1274e0 {
    private static final /* synthetic */ EnumC1274e0[] $VALUES;
    public static final EnumC1274e0 Default;
    public static final EnumC1274e0 PreventUserInput;
    public static final EnumC1274e0 UserInput;

    static {
        EnumC1274e0 enumC1274e0 = new EnumC1274e0("Default", 0);
        Default = enumC1274e0;
        EnumC1274e0 enumC1274e1 = new EnumC1274e0("UserInput", 1);
        UserInput = enumC1274e1;
        EnumC1274e0 enumC1274e2 = new EnumC1274e0("PreventUserInput", 2);
        PreventUserInput = enumC1274e2;
        $VALUES = new EnumC1274e0[]{enumC1274e0, enumC1274e1, enumC1274e2};
    }

    public static EnumC1274e0 valueOf(String str) {
        return (EnumC1274e0) Enum.valueOf(EnumC1274e0.class, str);
    }

    public static EnumC1274e0[] values() {
        return (EnumC1274e0[]) $VALUES.clone();
    }
}
