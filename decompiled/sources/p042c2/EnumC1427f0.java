package p042c2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c2.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1427f0 {
    private static final /* synthetic */ EnumC1427f0[] $VALUES;
    public static final EnumC1427f0 InLayoutBlock;
    public static final EnumC1427f0 InMeasureBlock;
    public static final EnumC1427f0 NotUsed;

    static {
        EnumC1427f0 enumC1427f0 = new EnumC1427f0("InMeasureBlock", 0);
        InMeasureBlock = enumC1427f0;
        EnumC1427f0 enumC1427f1 = new EnumC1427f0("InLayoutBlock", 1);
        InLayoutBlock = enumC1427f1;
        EnumC1427f0 enumC1427f2 = new EnumC1427f0("NotUsed", 2);
        NotUsed = enumC1427f2;
        $VALUES = new EnumC1427f0[]{enumC1427f0, enumC1427f1, enumC1427f2};
    }

    public static EnumC1427f0 valueOf(String str) {
        return (EnumC1427f0) Enum.valueOf(EnumC1427f0.class, str);
    }

    public static EnumC1427f0[] values() {
        return (EnumC1427f0[]) $VALUES.clone();
    }
}
