package p498v7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v7.g */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC10699g {
    private static final /* synthetic */ EnumC10699g[] $VALUES;
    public static final EnumC10699g PLAY_OPTION;
    public static final EnumC10699g SET_ANIMATION;
    public static final EnumC10699g SET_IMAGE_ASSETS;
    public static final EnumC10699g SET_PROGRESS;
    public static final EnumC10699g SET_REPEAT_COUNT;
    public static final EnumC10699g SET_REPEAT_MODE;

    static {
        EnumC10699g enumC10699g = new EnumC10699g("SET_ANIMATION", 0);
        SET_ANIMATION = enumC10699g;
        EnumC10699g enumC10699g2 = new EnumC10699g("SET_PROGRESS", 1);
        SET_PROGRESS = enumC10699g2;
        EnumC10699g enumC10699g3 = new EnumC10699g("SET_REPEAT_MODE", 2);
        SET_REPEAT_MODE = enumC10699g3;
        EnumC10699g enumC10699g4 = new EnumC10699g("SET_REPEAT_COUNT", 3);
        SET_REPEAT_COUNT = enumC10699g4;
        EnumC10699g enumC10699g5 = new EnumC10699g("SET_IMAGE_ASSETS", 4);
        SET_IMAGE_ASSETS = enumC10699g5;
        EnumC10699g enumC10699g6 = new EnumC10699g("PLAY_OPTION", 5);
        PLAY_OPTION = enumC10699g6;
        $VALUES = new EnumC10699g[]{enumC10699g, enumC10699g2, enumC10699g3, enumC10699g4, enumC10699g5, enumC10699g6};
    }

    public static EnumC10699g valueOf(String str) {
        return (EnumC10699g) Enum.valueOf(EnumC10699g.class, str);
    }

    public static EnumC10699g[] values() {
        return (EnumC10699g[]) $VALUES.clone();
    }
}
