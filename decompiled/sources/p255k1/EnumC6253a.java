package p255k1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: k1.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6253a {
    private static final /* synthetic */ EnumC6253a[] $VALUES;
    public static final EnumC6253a Cancelled;
    public static final EnumC6253a None;
    public static final EnumC6253a RedirectCancelled;
    public static final EnumC6253a Redirected;

    static {
        EnumC6253a enumC6253a = new EnumC6253a("None", 0);
        None = enumC6253a;
        EnumC6253a enumC6253a2 = new EnumC6253a("Cancelled", 1);
        Cancelled = enumC6253a2;
        EnumC6253a enumC6253a3 = new EnumC6253a("Redirected", 2);
        Redirected = enumC6253a3;
        EnumC6253a enumC6253a4 = new EnumC6253a("RedirectCancelled", 3);
        RedirectCancelled = enumC6253a4;
        $VALUES = new EnumC6253a[]{enumC6253a, enumC6253a2, enumC6253a3, enumC6253a4};
    }

    public static EnumC6253a valueOf(String str) {
        return (EnumC6253a) Enum.valueOf(EnumC6253a.class, str);
    }

    public static EnumC6253a[] values() {
        return (EnumC6253a[]) $VALUES.clone();
    }
}
