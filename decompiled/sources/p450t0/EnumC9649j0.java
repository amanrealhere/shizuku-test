package p450t0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: t0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9649j0 {
    private static final /* synthetic */ EnumC9649j0[] $VALUES;
    public static final EnumC9649j0 DEFERRED;
    public static final EnumC9649j0 IGNORED;
    public static final EnumC9649j0 IMMINENT;
    public static final EnumC9649j0 SCHEDULED;

    static {
        EnumC9649j0 enumC9649j0 = new EnumC9649j0("IGNORED", 0);
        IGNORED = enumC9649j0;
        EnumC9649j0 enumC9649j1 = new EnumC9649j0("SCHEDULED", 1);
        SCHEDULED = enumC9649j1;
        EnumC9649j0 enumC9649j2 = new EnumC9649j0("DEFERRED", 2);
        DEFERRED = enumC9649j2;
        EnumC9649j0 enumC9649j3 = new EnumC9649j0("IMMINENT", 3);
        IMMINENT = enumC9649j3;
        $VALUES = new EnumC9649j0[]{enumC9649j0, enumC9649j1, enumC9649j2, enumC9649j3};
    }

    public static EnumC9649j0 valueOf(String str) {
        return (EnumC9649j0) Enum.valueOf(EnumC9649j0.class, str);
    }

    public static EnumC9649j0[] values() {
        return (EnumC9649j0[]) $VALUES.clone();
    }
}
