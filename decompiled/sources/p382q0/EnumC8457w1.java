package p382q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8457w1 {
    private static final /* synthetic */ EnumC8457w1[] $VALUES;
    public static final EnumC8457w1 THUMB;
    public static final EnumC8457w1 TRACK;

    static {
        EnumC8457w1 enumC8457w1 = new EnumC8457w1("THUMB", 0);
        THUMB = enumC8457w1;
        EnumC8457w1 enumC8457w2 = new EnumC8457w1("TRACK", 1);
        TRACK = enumC8457w2;
        $VALUES = new EnumC8457w1[]{enumC8457w1, enumC8457w2};
    }

    public static EnumC8457w1 valueOf(String str) {
        return (EnumC8457w1) Enum.valueOf(EnumC8457w1.class, str);
    }

    public static EnumC8457w1[] values() {
        return (EnumC8457w1[]) $VALUES.clone();
    }
}
