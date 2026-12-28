package p077ct;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ct.r */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3557r {
    private static final /* synthetic */ EnumC3557r[] $VALUES;
    public static final EnumC3557r Browser;
    public static final EnumC3557r Jvm;
    public static final EnumC3557r Native;
    public static final EnumC3557r Node;

    static {
        EnumC3557r enumC3557r = new EnumC3557r("Jvm", 0);
        Jvm = enumC3557r;
        EnumC3557r enumC3557r2 = new EnumC3557r("Native", 1);
        Native = enumC3557r2;
        EnumC3557r enumC3557r3 = new EnumC3557r("Browser", 2);
        Browser = enumC3557r3;
        EnumC3557r enumC3557r4 = new EnumC3557r("Node", 3);
        Node = enumC3557r4;
        $VALUES = new EnumC3557r[]{enumC3557r, enumC3557r2, enumC3557r3, enumC3557r4};
    }

    public static EnumC3557r valueOf(String str) {
        return (EnumC3557r) Enum.valueOf(EnumC3557r.class, str);
    }

    public static EnumC3557r[] values() {
        return (EnumC3557r[]) $VALUES.clone();
    }
}
