package androidx.core.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.core.widget.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0314f0 {
    private static final /* synthetic */ EnumC0314f0[] $VALUES;
    public static final EnumC0314f0 NESTEDSCROLLVIEW;
    public static final EnumC0314f0 RECYCLERVIEW;

    static {
        EnumC0314f0 enumC0314f0 = new EnumC0314f0("RECYCLERVIEW", 0);
        RECYCLERVIEW = enumC0314f0;
        EnumC0314f0 enumC0314f1 = new EnumC0314f0("NESTEDSCROLLVIEW", 1);
        NESTEDSCROLLVIEW = enumC0314f1;
        $VALUES = new EnumC0314f0[]{enumC0314f0, enumC0314f1};
    }

    public static EnumC0314f0 valueOf(String str) {
        return (EnumC0314f0) Enum.valueOf(EnumC0314f0.class, str);
    }

    public static EnumC0314f0[] values() {
        return (EnumC0314f0[]) $VALUES.clone();
    }
}
