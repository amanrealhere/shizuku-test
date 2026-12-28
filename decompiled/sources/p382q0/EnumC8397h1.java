package p382q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8397h1 {
    private static final /* synthetic */ EnumC8397h1[] $VALUES;
    public static final EnumC8397h1 BottomBar;
    public static final EnumC8397h1 Fab;
    public static final EnumC8397h1 MainContent;
    public static final EnumC8397h1 Snackbar;
    public static final EnumC8397h1 TopBar;

    static {
        EnumC8397h1 enumC8397h1 = new EnumC8397h1("TopBar", 0);
        TopBar = enumC8397h1;
        EnumC8397h1 enumC8397h2 = new EnumC8397h1("MainContent", 1);
        MainContent = enumC8397h2;
        EnumC8397h1 enumC8397h3 = new EnumC8397h1("Snackbar", 2);
        Snackbar = enumC8397h3;
        EnumC8397h1 enumC8397h4 = new EnumC8397h1("Fab", 3);
        Fab = enumC8397h4;
        EnumC8397h1 enumC8397h5 = new EnumC8397h1("BottomBar", 4);
        BottomBar = enumC8397h5;
        $VALUES = new EnumC8397h1[]{enumC8397h1, enumC8397h2, enumC8397h3, enumC8397h4, enumC8397h5};
    }

    public static EnumC8397h1 valueOf(String str) {
        return (EnumC8397h1) Enum.valueOf(EnumC8397h1.class, str);
    }

    public static EnumC8397h1[] values() {
        return (EnumC8397h1[]) $VALUES.clone();
    }
}
