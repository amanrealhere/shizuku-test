package p609zb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: zb.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC13074a {
    private static final /* synthetic */ EnumC13074a[] $VALUES;
    public static final EnumC13074a DONE;
    public static final EnumC13074a FAILED;
    public static final EnumC13074a NOT_READY;
    public static final EnumC13074a READY;

    static {
        EnumC13074a enumC13074a = new EnumC13074a("READY", 0);
        READY = enumC13074a;
        EnumC13074a enumC13074a2 = new EnumC13074a("NOT_READY", 1);
        NOT_READY = enumC13074a2;
        EnumC13074a enumC13074a3 = new EnumC13074a("DONE", 2);
        DONE = enumC13074a3;
        EnumC13074a enumC13074a4 = new EnumC13074a("FAILED", 3);
        FAILED = enumC13074a4;
        $VALUES = new EnumC13074a[]{enumC13074a, enumC13074a2, enumC13074a3, enumC13074a4};
    }

    public static EnumC13074a valueOf(String name) {
        return (EnumC13074a) Enum.valueOf(EnumC13074a.class, name);
    }

    public static EnumC13074a[] values() {
        return (EnumC13074a[]) $VALUES.clone();
    }
}
