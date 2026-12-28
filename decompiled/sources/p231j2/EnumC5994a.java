package p231j2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j2.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5994a {
    private static final /* synthetic */ EnumC5994a[] $VALUES;
    public static final EnumC5994a Indeterminate;
    public static final EnumC5994a Off;

    /* JADX INFO: renamed from: On */
    public static final EnumC5994a f26855On;

    static {
        EnumC5994a enumC5994a = new EnumC5994a("On", 0);
        f26855On = enumC5994a;
        EnumC5994a enumC5994a2 = new EnumC5994a("Off", 1);
        Off = enumC5994a2;
        EnumC5994a enumC5994a3 = new EnumC5994a("Indeterminate", 2);
        Indeterminate = enumC5994a3;
        $VALUES = new EnumC5994a[]{enumC5994a, enumC5994a2, enumC5994a3};
    }

    public static EnumC5994a valueOf(String str) {
        return (EnumC5994a) Enum.valueOf(EnumC5994a.class, str);
    }

    public static EnumC5994a[] values() {
        return (EnumC5994a[]) $VALUES.clone();
    }
}
