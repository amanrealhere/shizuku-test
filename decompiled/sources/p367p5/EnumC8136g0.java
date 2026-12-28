package p367p5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p5.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8136g0 {
    private static final /* synthetic */ EnumC8136g0[] $VALUES;
    public static final EnumC8136g0 DOWN;
    public static final EnumC8136g0 LEFT;
    public static final EnumC8136g0 RIGHT;

    /* JADX INFO: renamed from: UP */
    public static final EnumC8136g0 f34404UP;

    static {
        EnumC8136g0 enumC8136g0 = new EnumC8136g0("UP", 0);
        f34404UP = enumC8136g0;
        EnumC8136g0 enumC8136g1 = new EnumC8136g0("RIGHT", 1);
        RIGHT = enumC8136g1;
        EnumC8136g0 enumC8136g2 = new EnumC8136g0("DOWN", 2);
        DOWN = enumC8136g2;
        EnumC8136g0 enumC8136g3 = new EnumC8136g0("LEFT", 3);
        LEFT = enumC8136g3;
        $VALUES = new EnumC8136g0[]{enumC8136g0, enumC8136g1, enumC8136g2, enumC8136g3};
    }

    public static EnumC8136g0 valueOf(String str) {
        return (EnumC8136g0) Enum.valueOf(EnumC8136g0.class, str);
    }

    public static EnumC8136g0[] values() {
        return (EnumC8136g0[]) $VALUES.clone();
    }
}
