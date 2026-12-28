package p450t0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t0.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9644h1 {
    private static final /* synthetic */ EnumC9644h1[] $VALUES;
    public static final EnumC9644h1 Idle;
    public static final EnumC9644h1 Inactive;
    public static final EnumC9644h1 InactivePendingWork;
    public static final EnumC9644h1 PendingWork;
    public static final EnumC9644h1 ShutDown;
    public static final EnumC9644h1 ShuttingDown;

    static {
        EnumC9644h1 enumC9644h1 = new EnumC9644h1("ShutDown", 0);
        ShutDown = enumC9644h1;
        EnumC9644h1 enumC9644h2 = new EnumC9644h1("ShuttingDown", 1);
        ShuttingDown = enumC9644h2;
        EnumC9644h1 enumC9644h3 = new EnumC9644h1("Inactive", 2);
        Inactive = enumC9644h3;
        EnumC9644h1 enumC9644h4 = new EnumC9644h1("InactivePendingWork", 3);
        InactivePendingWork = enumC9644h4;
        EnumC9644h1 enumC9644h5 = new EnumC9644h1("Idle", 4);
        Idle = enumC9644h5;
        EnumC9644h1 enumC9644h6 = new EnumC9644h1("PendingWork", 5);
        PendingWork = enumC9644h6;
        $VALUES = new EnumC9644h1[]{enumC9644h1, enumC9644h2, enumC9644h3, enumC9644h4, enumC9644h5, enumC9644h6};
    }

    public static EnumC9644h1 valueOf(String str) {
        return (EnumC9644h1) Enum.valueOf(EnumC9644h1.class, str);
    }

    public static EnumC9644h1[] values() {
        return (EnumC9644h1[]) $VALUES.clone();
    }
}
