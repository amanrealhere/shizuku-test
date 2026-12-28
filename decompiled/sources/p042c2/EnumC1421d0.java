package p042c2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c2.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1421d0 {
    private static final /* synthetic */ EnumC1421d0[] $VALUES;
    public static final EnumC1421d0 Idle;
    public static final EnumC1421d0 LayingOut;
    public static final EnumC1421d0 LookaheadLayingOut;
    public static final EnumC1421d0 LookaheadMeasuring;
    public static final EnumC1421d0 Measuring;

    static {
        EnumC1421d0 enumC1421d0 = new EnumC1421d0("Measuring", 0);
        Measuring = enumC1421d0;
        EnumC1421d0 enumC1421d1 = new EnumC1421d0("LookaheadMeasuring", 1);
        LookaheadMeasuring = enumC1421d1;
        EnumC1421d0 enumC1421d2 = new EnumC1421d0("LayingOut", 2);
        LayingOut = enumC1421d2;
        EnumC1421d0 enumC1421d3 = new EnumC1421d0("LookaheadLayingOut", 3);
        LookaheadLayingOut = enumC1421d3;
        EnumC1421d0 enumC1421d4 = new EnumC1421d0("Idle", 4);
        Idle = enumC1421d4;
        $VALUES = new EnumC1421d0[]{enumC1421d0, enumC1421d1, enumC1421d2, enumC1421d3, enumC1421d4};
    }

    public static EnumC1421d0 valueOf(String str) {
        return (EnumC1421d0) Enum.valueOf(EnumC1421d0.class, str);
    }

    public static EnumC1421d0[] values() {
        return (EnumC1421d0[]) $VALUES.clone();
    }
}
