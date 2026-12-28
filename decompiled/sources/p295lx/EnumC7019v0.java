package p295lx;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lx.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7019v0 {
    private static final /* synthetic */ EnumC7019v0[] $VALUES;
    public static final EnumC7019v0 IN_IN_OUT_POSITION;
    public static final EnumC7019v0 NO_CONFLICT;
    public static final EnumC7019v0 OUT_IN_IN_POSITION;

    static {
        EnumC7019v0 enumC7019v0 = new EnumC7019v0("NO_CONFLICT", 0);
        NO_CONFLICT = enumC7019v0;
        EnumC7019v0 enumC7019v1 = new EnumC7019v0("IN_IN_OUT_POSITION", 1);
        IN_IN_OUT_POSITION = enumC7019v1;
        EnumC7019v0 enumC7019v2 = new EnumC7019v0("OUT_IN_IN_POSITION", 2);
        OUT_IN_IN_POSITION = enumC7019v2;
        $VALUES = new EnumC7019v0[]{enumC7019v0, enumC7019v1, enumC7019v2};
    }

    public static EnumC7019v0 valueOf(String str) {
        return (EnumC7019v0) Enum.valueOf(EnumC7019v0.class, str);
    }

    public static EnumC7019v0[] values() {
        return (EnumC7019v0[]) $VALUES.clone();
    }
}
