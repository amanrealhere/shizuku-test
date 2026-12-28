package p079d0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: d0.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3670s0 {
    private static final /* synthetic */ EnumC3670s0[] $VALUES;
    public static final EnumC3670s0 Default;
    public static final EnumC3670s0 PreventUserInput;
    public static final EnumC3670s0 UserInput;

    static {
        EnumC3670s0 enumC3670s0 = new EnumC3670s0("Default", 0);
        Default = enumC3670s0;
        EnumC3670s0 enumC3670s1 = new EnumC3670s0("UserInput", 1);
        UserInput = enumC3670s1;
        EnumC3670s0 enumC3670s2 = new EnumC3670s0("PreventUserInput", 2);
        PreventUserInput = enumC3670s2;
        $VALUES = new EnumC3670s0[]{enumC3670s0, enumC3670s1, enumC3670s2};
    }

    public static EnumC3670s0 valueOf(String str) {
        return (EnumC3670s0) Enum.valueOf(EnumC3670s0.class, str);
    }

    public static EnumC3670s0[] values() {
        return (EnumC3670s0[]) $VALUES.clone();
    }
}
