package p108e0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: e0.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4118i0 {
    private static final /* synthetic */ EnumC4118i0[] $VALUES;
    public static final EnumC4118i0 Horizontal;
    public static final EnumC4118i0 Vertical;

    static {
        EnumC4118i0 enumC4118i0 = new EnumC4118i0("Vertical", 0);
        Vertical = enumC4118i0;
        EnumC4118i0 enumC4118i1 = new EnumC4118i0("Horizontal", 1);
        Horizontal = enumC4118i1;
        $VALUES = new EnumC4118i0[]{enumC4118i0, enumC4118i1};
    }

    public static EnumC4118i0 valueOf(String str) {
        return (EnumC4118i0) Enum.valueOf(EnumC4118i0.class, str);
    }

    public static EnumC4118i0[] values() {
        return (EnumC4118i0[]) $VALUES.clone();
    }
}
