package p431rt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: rt.f */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9162f {
    private static final /* synthetic */ EnumC9162f[] $VALUES;
    public static final EnumC9162f RECORD_EVENTS;

    static {
        EnumC9162f enumC9162f = new EnumC9162f("RECORD_EVENTS", 0);
        RECORD_EVENTS = enumC9162f;
        $VALUES = new EnumC9162f[]{enumC9162f};
    }

    public static EnumC9162f valueOf(String str) {
        return (EnumC9162f) Enum.valueOf(EnumC9162f.class, str);
    }

    public static EnumC9162f[] values() {
        return (EnumC9162f[]) $VALUES.clone();
    }
}
