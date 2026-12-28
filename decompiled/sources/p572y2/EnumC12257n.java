package p572y2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: y2.n */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC12257n {
    private static final /* synthetic */ EnumC12257n[] $VALUES;
    public static final EnumC12257n Inherit;
    public static final EnumC12257n SecureOff;
    public static final EnumC12257n SecureOn;

    static {
        EnumC12257n enumC12257n = new EnumC12257n("Inherit", 0);
        Inherit = enumC12257n;
        EnumC12257n enumC12257n2 = new EnumC12257n("SecureOn", 1);
        SecureOn = enumC12257n2;
        EnumC12257n enumC12257n3 = new EnumC12257n("SecureOff", 2);
        SecureOff = enumC12257n3;
        $VALUES = new EnumC12257n[]{enumC12257n, enumC12257n2, enumC12257n3};
    }

    public static EnumC12257n valueOf(String str) {
        return (EnumC12257n) Enum.valueOf(EnumC12257n.class, str);
    }

    public static EnumC12257n[] values() {
        return (EnumC12257n[]) $VALUES.clone();
    }
}
