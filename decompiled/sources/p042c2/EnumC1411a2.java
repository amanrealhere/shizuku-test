package p042c2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c2.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1411a2 {
    private static final /* synthetic */ EnumC1411a2[] $VALUES;
    public static final EnumC1411a2 CancelTraversal;
    public static final EnumC1411a2 ContinueTraversal;
    public static final EnumC1411a2 SkipSubtreeAndContinueTraversal;

    static {
        EnumC1411a2 enumC1411a2 = new EnumC1411a2("ContinueTraversal", 0);
        ContinueTraversal = enumC1411a2;
        EnumC1411a2 enumC1411a3 = new EnumC1411a2("SkipSubtreeAndContinueTraversal", 1);
        SkipSubtreeAndContinueTraversal = enumC1411a3;
        EnumC1411a2 enumC1411a4 = new EnumC1411a2("CancelTraversal", 2);
        CancelTraversal = enumC1411a4;
        $VALUES = new EnumC1411a2[]{enumC1411a2, enumC1411a3, enumC1411a4};
    }

    public static EnumC1411a2 valueOf(String str) {
        return (EnumC1411a2) Enum.valueOf(EnumC1411a2.class, str);
    }

    public static EnumC1411a2[] values() {
        return (EnumC1411a2[]) $VALUES.clone();
    }
}
